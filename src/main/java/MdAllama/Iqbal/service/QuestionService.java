package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.AnswerDto;
import MdAllama.Iqbal.dto.CreateAnswerRequest;
import MdAllama.Iqbal.dto.CreateQuestionRequest;
import MdAllama.Iqbal.dto.QuestionDto;

import java.util.List;

public interface QuestionService {
    List<QuestionDto> getQuestions(Long stanzaId);
    QuestionDto createQuestion(Long stanzaId, CreateQuestionRequest request, String adminName);
    void reportQuestion(Long questionId);
    AnswerDto createAnswer(Long questionId, CreateAnswerRequest request, String adminName);
    void reportAnswer(Long answerId);
}