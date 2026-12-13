package MdAllama.Iqbal.dto;

import java.time.LocalDateTime;

public record QuestionDto(Long id, String readerName, String text, LocalDateTime createdAt, AnswerDto answer) {}