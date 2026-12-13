package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByQuestionIdIn(Collection<Long> questionIds);
    Optional<Answer> findByQuestionId(Long questionId);
}