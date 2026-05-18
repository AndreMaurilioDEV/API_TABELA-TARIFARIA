package ras.AguaTarifaAPI.dtos.responses;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({"faixa", "m3Cobrados", "valorUnitario", "subtotal"})
public class DetalhamentoResponseDto {

    private FaixaDto faixa;
    private Integer m3Cobrados;
    private BigDecimal valorUnitario;
    private BigDecimal subtotal;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FaixaDto {
        private Integer inicio;
        private Integer fim;
    }
}