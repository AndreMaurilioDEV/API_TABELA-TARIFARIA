package ras.AguaTarifaAPI.dtos.requests;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor

public class CategoriaRequestDto {
    @NotNull(message = "Categoria é obrigatória")
    public CategoriaEnum categoria;

    @NotEmpty(message = "Lista de faixas não pode ser vazia")
    @Valid
    public List<FaixaConsumoRequestDto> faixas;
}
