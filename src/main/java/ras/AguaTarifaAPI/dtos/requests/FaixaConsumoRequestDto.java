package ras.AguaTarifaAPI.dtos.requests;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor

public class FaixaConsumoRequestDto {
    @NotNull(message = "Início da faixa é obrigatório")
    @Min(value = 0, message = "Início deve ser >= 0")
    public Integer inicio;

    @NotNull(message = "Fim da faixa é obrigatório")
    @Min(value = 1, message = "Fim deve ser >= 1")
    public Integer fim;

    @NotNull(message = "Valor unitário é obrigatório")
    @DecimalMin(value = "0.0001", message = "Valor unitário deve ser positivo")
    public BigDecimal valorUnitario;
}