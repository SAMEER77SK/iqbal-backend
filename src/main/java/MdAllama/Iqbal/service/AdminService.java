package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.AdminQuestionDto;
import MdAllama.Iqbal.dto.StanzaDetailDto;
import MdAllama.Iqbal.dto.UpdateStanzaRequest;

import java.util.List;

public interface AdminService {
    List<AdminQuestionDto> getQuestions(boolean reportedOnly);
    void deleteQuestion(Long questionId);
    void deleteAnswer(Long answerId);
    StanzaDetailDto updateStanza(Long stanzaId, UpdateStanzaRequest request);
}