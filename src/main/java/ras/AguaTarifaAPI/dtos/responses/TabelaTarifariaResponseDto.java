package ras.AguaTarifaAPI.dtos.responses;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({"id", "nome", "descricao", "ativa", "vigencia", "categorias"})
public class TabelaTarifariaResponseDto {
    public Long id;
    public String nome;
    public String descricao;
    public Boolean ativa;
    public LocalDate vigencia;
    public List<CategoriaResponseDto> categorias;
}