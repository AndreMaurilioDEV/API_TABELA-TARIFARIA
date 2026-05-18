package ras.AguaTarifaAPI.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FaixaConsumoResponseDto {
    public Integer inicio;
    public Integer fim;
    public BigDecimal valorUnitario;
}