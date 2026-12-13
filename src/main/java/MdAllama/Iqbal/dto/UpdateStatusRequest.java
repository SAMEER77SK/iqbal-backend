package MdAllama.Iqbal.dto;

import MdAllama.Iqbal.enums.QuestionStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull QuestionStatus status) {}