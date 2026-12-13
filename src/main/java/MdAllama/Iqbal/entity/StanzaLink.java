package MdAllama.Iqbal.entity;

import MdAllama.Iqbal.enums.LinkType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stanza_link")
@Getter @Setter @NoArgsConstructor
public class StanzaLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "shikwa_stanza_id", nullable = false)
    private Stanza shikwaStanza;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jawab_stanza_id", nullable = false)
    private Stanza jawabStanza;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LinkType type;
}