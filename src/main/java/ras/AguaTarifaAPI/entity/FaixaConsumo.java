package ras.AguaTarifaAPI.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "faixa_consumo")
@Setter
@Getter
@NoArgsConstructor
public class FaixaConsumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_tarifaria_id", nullable = false)
    private CategoriaTarifa categoriaTarifa;

    @Column(nullable = false)
    private Integer inicio;

    @Column(nullable = false)
    private Integer fim;

    @Column(name = "valor_unitario", nullable = false, precision = 10, scale = 4)
    private BigDecimal valorUnitario;

    public FaixaConsumo(CategoriaTarifa categoriaTarifa, Integer inicio, Integer fim, BigDecimal valorUnitario) {
        this.categoriaTarifa = categoriaTarifa;
        this.inicio = inicio;
        this.fim = fim;
        this.valorUnitario = valorUnitario;
    }


}
