package MdAllama.Iqbal.entity;

import MdAllama.Iqbal.enums.StanzaStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stanza")
@Getter @Setter @NoArgsConstructor
public class Stanza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "poem_id", nullable = false)
    private Poem poem;

    @Column(nullable = false)
    private Integer number;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String urdu;

    @Column(name = "roman_urdu", nullable = false, columnDefinition = "TEXT")
    private String romanUrdu;

    @Column(columnDefinition = "TEXT")
    private String translation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StanzaStatus status = StanzaStatus.DRAFT;
}