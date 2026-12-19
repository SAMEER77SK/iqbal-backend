package MdAllama.Iqbal.dto;

import java.time.LocalDateTime;
import java.util.List;

public record AdminQuestionDto(Long id, String poem, Integer stanzaNumber, String readerName, String text,
                               Integer reportCount, LocalDateTime createdAt, List<AdminAnswerDto> answers) {}