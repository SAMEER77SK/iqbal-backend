package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Vocabulary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VocabularyRepository extends JpaRepository<Vocabulary, Long> {
    List<Vocabulary> findByStanzaId(Long stanzaId);

    @Modifying
    @Query("delete from Vocabulary v where v.stanza.id = :stanzaId")
    void deleteByStanzaId(@Param("stanzaId") Long stanzaId);
}