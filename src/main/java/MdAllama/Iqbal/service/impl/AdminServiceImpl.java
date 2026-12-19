package MdAllama.Iqbal.service.impl;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.entity.*;
import MdAllama.Iqbal.enums.Language;
import MdAllama.Iqbal.exception.NotFoundException;
import MdAllama.Iqbal.repository.*;
import MdAllama.Iqbal.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private static final Comparator<Answer> ANSWER_ORDER =
            Comparator.comparing((Answer a) -> !a.isAdmin()).thenComparing(Answer::getCreatedAt);

    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final StanzaRepository stanzaRepository;
    private final ExplanationRepository explanationRepository;
    private final VocabularyRepository vocabularyRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AdminQuestionDto> getQuestions(boolean reportedOnly) {
        List<Question> questions = questionRepository.findAllByOrderByCreatedAtDesc();
        if (questions.isEmpty()) return List.of();

        Map<Long, List<AdminAnswerDto>> answers = answerRepository
                .findByQuestionIdIn(questions.stream().map(Question::getId).toList())
                .stream()
                .sorted(ANSWER_ORDER)
                .collect(Collectors.groupingBy(a -> a.getQuestion().getId(),
                        Collectors.mapping(a -> new AdminAnswerDto(a.getId(), a.getParentAnswerId(),
                                        a.getReaderName(), a.getText(), a.isAdmin(), a.getReportCount(), a.getCreatedAt()),
                                Collectors.toList())));

        return questions.stream()
                .map(q -> new AdminQuestionDto(q.getId(), q.getStanza().getPoem().getName(),
                        q.getStanza().getNumber(), q.getReaderName(), q.getText(), q.getReportCount(),
                        q.getCreatedAt(), answers.getOrDefault(q.getId(), List.of())))
                .filter(d -> !reportedOnly || d.reportCount() > 0
                        || d.answers().stream().anyMatch(a -> a.reportCount() > 0))
                .toList();
    }

    @Override
    @Transactional
    public void deleteQuestion(Long questionId) {
        if (!questionRepository.existsById(questionId)) {
            throw new NotFoundException("Question not found: " + questionId);
        }
        answerRepository.deleteByQuestionId(questionId);   // pehle saare answers
        questionRepository.deleteById(questionId);
    }

    @Override
    @Transactional
    public void deleteAnswer(Long answerId) {
        if (!answerRepository.existsById(answerId)) {
            throw new NotFoundException("Answer not found: " + answerId);
        }
        answerRepository.deleteById(answerId);   // sirf yahi answer, neeche wale bache rahenge
    }

    @Override
    @Transactional
    public StanzaDetailDto updateStanza(Long stanzaId, UpdateStanzaRequest request) {
        Stanza stanza = stanzaRepository.findById(stanzaId)
                .orElseThrow(() -> new NotFoundException("Stanza not found: " + stanzaId));

        stanza.setUrdu(request.urdu());
        stanza.setRomanUrdu(request.romanUrdu());
        stanza.setTranslation(request.translation());
        stanza.setStatus(request.status());

        explanationRepository.deleteByStanzaId(stanzaId);
        Map<Language, String> explanation = new EnumMap<>(Language.class);
        if (request.explanation() != null) {
            request.explanation().forEach((lang, text) -> {
                if (text != null && !text.isBlank()) {
                    Explanation e = new Explanation();
                    e.setStanza(stanza);
                    e.setLanguage(lang);
                    e.setText(text.trim());
                    explanationRepository.save(e);
                    explanation.put(lang, e.getText());
                }
            });
        }

        vocabularyRepository.deleteByStanzaId(stanzaId);
        List<VocabularyDto> vocabulary = request.vocabulary() == null ? List.of() : request.vocabulary();
        vocabulary.forEach(v -> {
            Vocabulary entity = new Vocabulary();
            entity.setStanza(stanza);
            entity.setWord(v.word());
            entity.setMeaning(v.meaning());
            vocabularyRepository.save(entity);
        });

        return new StanzaDetailDto(stanza.getId(), stanza.getNumber(), stanza.getUrdu(), stanza.getRomanUrdu(),
                stanza.getTranslation(), explanation, vocabulary);
    }
}