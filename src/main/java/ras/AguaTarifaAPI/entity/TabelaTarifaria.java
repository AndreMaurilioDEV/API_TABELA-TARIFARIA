package ras.AguaTarifaAPI.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "tabela_tarifaria")
@Getter
@Setter
@NoArgsConstructor
public class TabelaTarifaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String descricao;

    @Column(nullable = false)
    @ColumnDefault("true")
    private Boolean ativa = true;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm = LocalDateTime.now();

    private LocalDate vigencia;

    @OneToMany(mappedBy = "tabelaTarifaria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CategoriaTarifa> categorias = new ArrayList<>();

    public TabelaTarifaria(String nome, String descricao, LocalDate vigencia) {
        this.nome = nome;
        this.descricao = descricao;
        this.vigencia = vigencia;
    }
}
