package MdAllama.Iqbal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateQuestionRequest(
        @Size(max = 50) String readerName,
        @NotBlank @Size(max = 500) String text) {}