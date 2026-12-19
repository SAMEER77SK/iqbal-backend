package MdAllama.Iqbal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAnswerRequest(
        @Size(max = 50) String readerName,
        @NotBlank @Size(max = 1000) String text,
        Long parentAnswerId) {}