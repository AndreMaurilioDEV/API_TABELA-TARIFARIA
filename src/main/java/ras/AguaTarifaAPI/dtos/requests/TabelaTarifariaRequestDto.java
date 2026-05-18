package ras.AguaTarifaAPI.dtos.requests;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class TabelaTarifariaRequestDto {
    @NotBlank(message = "Nome é obrigatório")
    public String nome;

    public String descricao;

    public LocalDate vigencia;

    @NotEmpty(message = "Categorias não podem ser vazias")
    @Valid
    public List<CategoriaRequestDto> categorias;
}