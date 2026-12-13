package MdAllama.Iqbal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VocabularyDto(@NotBlank @Size(max = 100) String word,
                            @NotBlank @Size(max = 500) String meaning) {}