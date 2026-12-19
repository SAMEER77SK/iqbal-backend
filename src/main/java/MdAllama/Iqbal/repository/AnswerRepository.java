package MdAllama.Iqbal.repository;

import MdAllama.Iqbal.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByQuestionIdIn(Collection<Long> questionIds);

    @Modifying
    @Query("delete from Answer a where a.question.id = :questionId")
    void deleteByQuestionId(@Param("questionId") Long questionId);
}