package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.enums.QuestionStatus;

import java.util.List;

public interface AdminService {
    List<AdminQuestionDto> getQuestions(boolean reportedOnly);
    AnswerDto answerQuestion(Long questionId, AnswerRequest request);
    void updateQuestionStatus(Long questionId, QuestionStatus status);
    StanzaDetailDto updateStanza(Long stanzaId, UpdateStanzaRequest request);
}