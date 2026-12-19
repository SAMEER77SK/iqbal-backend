package MdAllama.Iqbal.dto;

import java.time.LocalDateTime;
import java.util.List;

public record QuestionDto(Long id, String readerName, String text, LocalDateTime createdAt,
                          List<AnswerDto> answers) {}