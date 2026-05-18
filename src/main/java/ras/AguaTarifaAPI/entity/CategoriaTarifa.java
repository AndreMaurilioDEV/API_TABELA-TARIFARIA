package ras.AguaTarifaAPI.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categoria_tarifa")
@Setter
@Getter
@NoArgsConstructor
public class CategoriaTarifa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tabela_tarifaria_id", nullable = false)
    private TabelaTarifaria tabelaTarifaria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private CategoriaEnum categoria;

    @OneToMany(mappedBy = "categoriaTarifa", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<FaixaConsumo> faixas = new ArrayList<>();

    public CategoriaTarifa(TabelaTarifaria tabelaTarifaria, CategoriaEnum categoria) {
        this.tabelaTarifaria = tabelaTarifaria;
        this.categoria = categoria;
    }
}
