package MdAllama.Iqbal.service.impl;

import MdAllama.Iqbal.dto.AnswerDto;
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

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {

    private final StanzaRepository stanzaRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDto> getQuestions(Long stanzaId) {
        List<Question> questions =
                questionRepository.findByStanzaIdAndStatusOrderByCreatedAtDesc(stanzaId, QuestionStatus.VISIBLE);
        if (questions.isEmpty()) return List.of();

        // Saare jawab ek hi query mein
        Map<Long, Answer> answers = answerRepository
                .findByQuestionIdIn(questions.stream().map(Question::getId).toList())
                .stream()
                .collect(Collectors.toMap(a -> a.getQuestion().getId(), Function.identity()));

        return questions.stream().map(q -> toDto(q, answers.get(q.getId()))).toList();
    }

    @Override
    @Transactional
    public QuestionDto createQuestion(Long stanzaId, CreateQuestionRequest request) {
        Stanza stanza = stanzaRepository.findByIdAndStatus(stanzaId, StanzaStatus.PUBLISHED)
                .orElseThrow(() -> new NotFoundException("Stanza not found: " + stanzaId));

        Question q = new Question();
        q.setStanza(stanza);
        q.setReaderName(request.readerName().trim());
        q.setText(request.text().trim());
        return toDto(questionRepository.save(q), null);
    }

    @Override
    @Transactional
    public void reportQuestion(Long questionId) {
        Question q = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found: " + questionId));
        q.setReportCount(q.getReportCount() + 1);
    }

    private QuestionDto toDto(Question q, Answer a) {
        AnswerDto answer = (a == null) ? null : new AnswerDto(a.getText(), a.getCreatedAt());
        return new QuestionDto(q.getId(), q.getReaderName(), q.getText(), q.getCreatedAt(), answer);
    }
}