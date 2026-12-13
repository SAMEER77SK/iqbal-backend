package MdAllama.Iqbal.dto;

import MdAllama.Iqbal.enums.Language;
import java.util.List;
import java.util.Map;

public record StanzaDetailDto(Long id, Integer number, String urdu, String romanUrdu, String translation,
                              Map<Language, String> explanation, List<VocabularyDto> vocabulary) {}