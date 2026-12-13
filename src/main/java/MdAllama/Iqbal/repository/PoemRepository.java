package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Poem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PoemRepository extends JpaRepository<Poem, Long> {
    Optional<Poem> findBySlug(String slug);
}