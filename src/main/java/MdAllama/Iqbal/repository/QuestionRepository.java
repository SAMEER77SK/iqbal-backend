package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Question;
import MdAllama.Iqbal.enums.QuestionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByStanzaIdAndStatusOrderByCreatedAtDesc(Long stanzaId, QuestionStatus status);
    List<Question> findAllByOrderByCreatedAtDesc();
    List<Question> findByReportCountGreaterThanOrderByReportCountDesc(int count);
}