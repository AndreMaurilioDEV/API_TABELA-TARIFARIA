package ras.AguaTarifaAPI.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoriaResponseDto {
    public CategoriaEnum categoria;
    public List<FaixaConsumoResponseDto> faixas;
}
