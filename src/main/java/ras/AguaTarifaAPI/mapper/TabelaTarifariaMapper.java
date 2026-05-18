package ras.AguaTarifaAPI.mapper;

import ras.AguaTarifaAPI.dtos.responses.CategoriaResponseDto;
import ras.AguaTarifaAPI.dtos.responses.FaixaConsumoResponseDto;
import ras.AguaTarifaAPI.dtos.responses.TabelaTarifariaResponseDto;
import ras.AguaTarifaAPI.entity.CategoriaTarifa;
import ras.AguaTarifaAPI.entity.FaixaConsumo;
import ras.AguaTarifaAPI.entity.TabelaTarifaria;

import java.util.List;

public class TabelaTarifariaMapper {

    public static TabelaTarifariaResponseDto toResponse(TabelaTarifaria tabela) {
        TabelaTarifariaResponseDto dto = new TabelaTarifariaResponseDto();
        dto.setId(tabela.getId());
        dto.setNome(tabela.getNome());
        dto.setDescricao(tabela.getDescricao());
        dto.setAtiva(tabela.getAtiva());
        dto.setVigencia(tabela.getVigencia());
        dto.setCategorias(toCategoriasResponse(tabela.getCategorias()));
        return dto;
    }

    private static List<CategoriaResponseDto> toCategoriasResponse(List<CategoriaTarifa> categorias) {
        return categorias.stream()
                .map(categoria -> {
                    CategoriaResponseDto dto = new CategoriaResponseDto();
                    dto.setCategoria(categoria.getCategoria());
                    dto.setFaixas(toFaixasResponse(categoria.getFaixas()));
                    return dto;
                })
                .toList();
    }

    private static List<FaixaConsumoResponseDto> toFaixasResponse(List<FaixaConsumo> faixas) {
        return faixas.stream()
                .map(faixa -> {
                    FaixaConsumoResponseDto dto = new FaixaConsumoResponseDto();
                    dto.setInicio(faixa.getInicio());
                    dto.setFim(faixa.getFim());
                    dto.setValorUnitario(faixa.getValorUnitario());
                    return dto;
                })
                .toList();
    }
}