package MdAllama.Iqbal.service;

import MdAllama.Iqbal.dto.LinkDto;
import MdAllama.Iqbal.dto.StanzaDetailDto;
import MdAllama.Iqbal.dto.StanzaSummaryDto;

import java.util.List;

public interface StanzaService {
    List<StanzaSummaryDto> getStanzas(String poemSlug);
    StanzaDetailDto getStanza(Long id);
    List<LinkDto> getLinks();
}