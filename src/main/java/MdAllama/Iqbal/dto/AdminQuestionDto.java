package MdAllama.Iqbal.dto;

import MdAllama.Iqbal.enums.QuestionStatus;

import java.time.LocalDateTime;

public record AdminQuestionDto(Long id, String poem, Integer stanzaNumber, String readerName, String text,
                               QuestionStatus status, Integer reportCount, LocalDateTime createdAt,
                               AnswerDto answer) {}