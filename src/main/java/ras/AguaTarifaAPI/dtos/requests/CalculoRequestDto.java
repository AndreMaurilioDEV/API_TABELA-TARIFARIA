package ras.AguaTarifaAPI.dtos.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

@Getter @Setter @NoArgsConstructor
public class CalculoRequestDto {

    @NotNull(message = "Categoria é obrigatória")
    private CategoriaEnum categoria;

    @NotNull(message = "Consumo é obrigatório")
    @Min(value = 0, message = "Consumo não pode ser negativo")
    private Integer consumo;

}