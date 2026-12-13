package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Stanza;
import MdAllama.Iqbal.enums.StanzaStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StanzaRepository extends JpaRepository<Stanza, Long> {
    List<Stanza> findByPoemSlugAndStatusOrderByNumber(String slug, StanzaStatus status);
    Optional<Stanza> findByIdAndStatus(Long id, StanzaStatus status);
}