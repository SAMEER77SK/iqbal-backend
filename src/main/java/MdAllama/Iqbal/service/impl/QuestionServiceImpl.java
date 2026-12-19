package MdAllama.Iqbal.service.impl;

import MdAllama.Iqbal.dto.AnswerDto;
import MdAllama.Iqbal.dto.CreateAnswerRequest;
import MdAllama.Iqbal.dto.CreateQuestionRequest;
import MdAllama.Iqbal.dto.QuestionDto;
import MdAllama.Iqbal.entity.Answer;
import MdAllama.Iqbal.entity.Question;
import MdAllama.Iqbal.entity.Stanza;
import MdAllama.Iqbal.enums.QuestionStatus;
import MdAllama.Iqbal.enums.StanzaStatus;
import MdAllama.Iqbal.exception.NotFoundException;
import MdAllama.Iqbal.repository.AnswerRepository;
import MdAllama.Iqbal.repository.QuestionRepository;
import MdAllama.Iqbal.repository.StanzaRepository;
import MdAllama.Iqbal.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    // Admin ke answers pehle, phir purane se naye
    private static final Comparator<Answer> ANSWER_ORDER =
            Comparator.comparing((Answer a) -> !a.isAdmin()).thenComparing(Answer::getCreatedAt);

    private final StanzaRepository stanzaRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestions(Long stanzaId) {
        List<Question> questions =
                questionRepository.findByStanzaIdAndStatusOrderByCreatedAtDesc(stanzaId, QuestionStatus.VISIBLE);
        if (questions.isEmpty()) return List.of();

        Map<Long, List<AnswerDto>> answers = answerRepository
                .findByQuestionIdIn(questions.stream().map(Question::getId).toList())
                .stream()
                .sorted(ANSWER_ORDER)
                .collect(Collectors.groupingBy(a -> a.getQuestion().getId(),
                        Collectors.mapping(this::toDto, Collectors.toList())));

        return questions.stream()
                .map(q -> new QuestionDto(q.getId(), q.getReaderName(), q.getText(), q.getCreatedAt(),
                        answers.getOrDefault(q.getId(), List.of())))
                .toList();
    }

    @Override
    @Transactional
    public QuestionDto createQuestion(Long stanzaId, CreateQuestionRequest request, String adminName) {
        Stanza stanza = stanzaRepository.findByIdAndStatus(stanzaId, StanzaStatus.PUBLISHED)
                .orElseThrow(() -> new NotFoundException("Stanza not found: " + stanzaId));

        Question q = new Question();
        q.setStanza(stanza);
        q.setReaderName(resolveName(request.readerName(), adminName));
        q.setText(request.text().trim());
        Question saved = questionRepository.save(q);
        return new QuestionDto(saved.getId(), saved.getReaderName(), saved.getText(), saved.getCreatedAt(), List.of());
    }

    @Override
    @Transactional
    public void reportQuestion(Long questionId) {
        Question q = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found: " + questionId));
        q.setReportCount(q.getReportCount() + 1);
    }

    @Override
    @Transactional
    public AnswerDto createAnswer(Long questionId, CreateAnswerRequest request, String adminName) {
        Question question = questionRepository.findById(questionId)
                .filter(q -> q.getStatus() == QuestionStatus.VISIBLE)
                .orElseThrow(() -> new NotFoundException("Question not found: " + questionId));

        // Answer ka answer ho to parent isi sawal ka hona chahiye
        if (request.parentAnswerId() != null) {
            Answer parent = answerRepository.findById(request.parentAnswerId())
                    .orElseThrow(() -> new NotFoundException("Answer not found: " + request.parentAnswerId()));
            if (!parent.getQuestion().getId().equals(questionId)) {
                throw new IllegalArgumentException("Ye answer is sawal ka nahi hai");
            }
        }

        Answer a = new Answer();
        a.setQuestion(question);
        a.setParentAnswerId(request.parentAnswerId());
        a.setReaderName(resolveName(request.readerName(), adminName));
        a.setText(request.text().trim());
        a.setAdmin(adminName != null);   // Sirf sahi token wala hi admin
        return toDto(answerRepository.save(a));
    }

    @Override
    @Transactional
    public void reportAnswer(Long answerId) {
        Answer a = answerRepository.findById(answerId)
                .orElseThrow(() -> new NotFoundException("Answer not found: " + answerId));
        a.setReportCount(a.getReportCount() + 1);
    }

    private String resolveName(String readerName, String adminName) {
        if (adminName != null) return adminName;
        if (readerName == null || readerName.isBlank()) {
            throw new IllegalArgumentException("Naam likhna zaroori hai");
        }
        return readerName.trim();
    }

    private AnswerDto toDto(Answer a) {
        return new AnswerDto(a.getId(), a.getParentAnswerId(), a.getReaderName(), a.getText(),
                a.isAdmin(), a.getCreatedAt());
    }
}