package MdAllama.Iqbal.service.impl;

import MdAllama.Iqbal.dto.*;
import MdAllama.Iqbal.entity.Stanza;
import MdAllama.Iqbal.enums.Language;
import MdAllama.Iqbal.enums.StanzaStatus;
import MdAllama.Iqbal.exception.NotFoundException;
import MdAllama.Iqbal.repository.*;
import MdAllama.Iqbal.service.StanzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StanzaServiceImpl implements StanzaService {

    private final PoemRepository poemRepository;
    private final StanzaRepository stanzaRepository;
    private final ExplanationRepository explanationRepository;
    private final VocabularyRepository vocabularyRepository;
    private final StanzaLinkRepository linkRepository;

    @Override
    public List<StanzaSummaryDto> getStanzas(String poemSlug) {
        poemRepository.findBySlug(poemSlug)
                .orElseThrow(() -> new NotFoundException("Poem not found: " + poemSlug));
        return stanzaRepository.findByPoemSlugAndStatusOrderByNumber(poemSlug, StanzaStatus.PUBLISHED)
                .stream()
                .map(s -> new StanzaSummaryDto(s.getId(), s.getNumber(), s.getUrdu(), s.getRomanUrdu(), s.getTranslation()))
                .toList();
    }

    @Override
    public StanzaDetailDto getStanza(Long id) {
        Stanza s = stanzaRepository.findByIdAndStatus(id, StanzaStatus.PUBLISHED)
                .orElseThrow(() -> new NotFoundException("Stanza not found: " + id));

        Map<Language, String> explanation = new EnumMap<>(Language.class);
        explanationRepository.findByStanzaId(id).forEach(e -> explanation.put(e.getLanguage(), e.getText()));

        List<VocabularyDto> vocabulary = vocabularyRepository.findByStanzaId(id).stream()
                .map(v -> new VocabularyDto(v.getWord(), v.getMeaning()))
                .toList();

        return new StanzaDetailDto(s.getId(), s.getNumber(), s.getUrdu(), s.getRomanUrdu(),
                s.getTranslation(), explanation, vocabulary);
    }

    @Override
    public List<LinkDto> getLinks() {
        return linkRepository.findAllWithStanzas().stream()
                .map(l -> new LinkDto(l.getShikwaStanza().getNumber(), l.getJawabStanza().getNumber(), l.getType()))
                .toList();
    }
}