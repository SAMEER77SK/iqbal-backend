package MdAllama.Iqbal.dto;

import MdAllama.Iqbal.enums.Language;
import MdAllama.Iqbal.enums.StanzaStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Map;

public record UpdateStanzaRequest(
        @NotBlank String urdu,
        @NotBlank String romanUrdu,
        String translation,
        @NotNull StanzaStatus status,
        Map<Language, String> explanation,
        List<@Valid VocabularyDto> vocabulary) {}