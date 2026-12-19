package MdAllama.Iqbal.dto;

import java.time.LocalDateTime;

public record AnswerDto(Long id, Long parentAnswerId, String readerName, String text,
                        boolean admin, LocalDateTime createdAt) {}