package MdAllama.Iqbal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "answer")
@Getter @Setter @NoArgsConstructor
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    // Kis answer ka answer hai. null = seedha sawal ka answer
    @Column(name = "parent_answer_id")
    private Long parentAnswerId;

    @Column(name = "reader_name", nullable = false, length = 50)
    private String readerName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(name = "is_admin", nullable = false)
    private boolean admin;

    @Column(name = "report_count", nullable = false)
    private Integer reportCount = 0;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}