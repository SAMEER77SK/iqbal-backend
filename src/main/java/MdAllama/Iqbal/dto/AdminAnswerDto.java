package MdAllama.Iqbal.dto;

import java.time.LocalDateTime;

public record AdminAnswerDto(Long id, Long parentAnswerId, String readerName, String text,
                             boolean admin, Integer reportCount, LocalDateTime createdAt) {}