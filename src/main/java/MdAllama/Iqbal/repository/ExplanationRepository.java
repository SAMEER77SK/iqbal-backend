package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Explanation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExplanationRepository extends JpaRepository<Explanation, Long> {
    List<Explanation> findByStanzaId(Long stanzaId);

    // Seedha DELETE query, taaki naye insert se pehle purane hat jayein
    @Modifying
    @Query("delete from Explanation e where e.stanza.id = :stanzaId")
    void deleteByStanzaId(@Param("stanzaId") Long stanzaId);
}