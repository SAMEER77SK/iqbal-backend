package MdAllama.Iqbal.service.impl;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.entity.*;
import MdAllama.Iqbal.enums.Language;
import MdAllama.Iqbal.enums.QuestionStatus;
import MdAllama.Iqbal.exception.NotFoundException;
import MdAllama.Iqbal.repository.*;
import MdAllama.Iqbal.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;
    private final StanzaRepository stanzaRepository;
    private final ExplanationRepository explanationRepository;
    private final VocabularyRepository vocabularyRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AdminQuestionDto> getQuestions(boolean reportedOnly) {
        List<Question> questions = reportedOnly
                ? questionRepository.findByReportCountGreaterThanOrderByReportCountDesc(0)
                : questionRepository.findAllByOrderByCreatedAtDesc();
        if (questions.isEmpty()) return List.of();

        Map<Long, Answer> answers = answerRepository
                .findByQuestionIdIn(questions.stream().map(Question::getId).toList())
                .stream()
                .collect(Collectors.toMap(a -> a.getQuestion().getId(), Function.identity()));

        return questions.stream().map(q -> {
            Answer a = answers.get(q.getId());
            AnswerDto answer = (a == null) ? null : new AnswerDto(a.getText(), a.getCreatedAt());
            return new AdminQuestionDto(q.getId(), q.getStanza().getPoem().getName(), q.getStanza().getNumber(),
                    q.getReaderName(), q.getText(), q.getStatus(), q.getReportCount(), q.getCreatedAt(), answer);
        }).toList();
    }

    @Override
    @Transactional
    public AnswerDto answerQuestion(Long questionId, AnswerRequest request) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found: " + questionId));

        // Jawab pehle se hai to edit, warna naya
        Answer answer = answerRepository.findByQuestionId(questionId).orElseGet(() -> {
            Answer a = new Answer();
            a.setQuestion(question);
            return a;
        });
        answer.setText(request.text().trim());
        Answer saved = answerRepository.save(answer);
        return new AnswerDto(saved.getText(), saved.getCreatedAt());
    }

    @Override
    @Transactional
    public void updateQuestionStatus(Long questionId, QuestionStatus status) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found: " + questionId));
        question.setStatus(status);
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

        // Explanation: purani hatao, nayi daalo (khaali text skip)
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

        // Vocabulary: purani list hatao, nayi daalo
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