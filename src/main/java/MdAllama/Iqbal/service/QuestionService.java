package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.CreateQuestionRequest;
import MdAllama.Iqbal.dto.QuestionDto;

import java.util.List;

public interface QuestionService {
    List<QuestionDto> getQuestions(Long stanzaId);
    QuestionDto createQuestion(Long stanzaId, CreateQuestionRequest request);
    void reportQuestion(Long questionId);
}