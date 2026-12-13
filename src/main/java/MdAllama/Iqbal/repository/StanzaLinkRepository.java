package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.StanzaLink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StanzaLinkRepository extends JpaRepository<StanzaLink, Long> {
    @Query("select l from StanzaLink l join fetch l.shikwaStanza join fetch l.jawabStanza")
    List<StanzaLink> findAllWithStanzas();
}