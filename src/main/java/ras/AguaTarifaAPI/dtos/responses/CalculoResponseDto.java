package ras.AguaTarifaAPI.dtos.responses;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

import java.math.BigDecimal;
import java.util.List;

@Setter @Getter @NoArgsConstructor
@JsonPropertyOrder({"categoria", "consumoTotal", "valorTotal", "detalhamento"})
public class CalculoResponseDto {

    private CategoriaEnum categoria;
    private Integer consumoTotal;
    private BigDecimal valorTotal;
    private List<DetalhamentoResponseDto> detalhamento;
}