package ras.AguaTarifaAPI.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ras.AguaTarifaAPI.dtos.requests.CalculoRequestDto;
import ras.AguaTarifaAPI.dtos.responses.CalculoResponseDto;
import ras.AguaTarifaAPI.dtos.responses.DetalhamentoResponseDto;
import ras.AguaTarifaAPI.entity.CategoriaTarifa;
import ras.AguaTarifaAPI.entity.FaixaConsumo;
import ras.AguaTarifaAPI.entity.TabelaTarifaria;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;
import ras.AguaTarifaAPI.repository.CategoriaTarifaRepository;
import ras.AguaTarifaAPI.repository.FaixaConsumoRepository;
import ras.AguaTarifaAPI.repository.TabelaTarifariaRepository;
import ras.AguaTarifaAPI.service.exceptions.RegraDeNegocioException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class CalculoService {

    private final FaixaConsumoRepository faixaConsumoRepository;
    private final TabelaTarifariaRepository tarifaRepository;
    private final CategoriaTarifaRepository categoriaTarifaRepository;

    @Autowired
    public CalculoService(FaixaConsumoRepository faixaConsumoRepository, TabelaTarifariaRepository tarifaRepository, CategoriaTarifaRepository categoriaTarifaRepository) {
        this.faixaConsumoRepository = faixaConsumoRepository;
        this.tarifaRepository = tarifaRepository;
        this.categoriaTarifaRepository = categoriaTarifaRepository;
    }

        public CalculoResponseDto calcularValorConsumo(CalculoRequestDto request) {
            TabelaTarifaria tabela =
                    tarifaRepository.findByAtivaTrue()
                            .orElseThrow(() -> new RegraDeNegocioException(
                                            "Nenhuma tabela ativa encontrada"));

            BigDecimal valorTotal = BigDecimal.ZERO;

           CategoriaTarifa categoriaTarifa = categoriaTarifaRepository.findByTabelaIdAndCategoria(tabela.getId(), request.getCategoria() )
                   .orElseThrow(() -> new RegraDeNegocioException("Categoria tarifária não encontrada para a tabela e categoria especificadas"));

            List<DetalhamentoResponseDto> detalhes =
                    new ArrayList<>();

            int consumoRestante = request.getConsumo();

            for (FaixaConsumo faixa : categoriaTarifa.getFaixas()) {

                int tamanhoFaixa =
                        faixa.getFim() - faixa.getInicio();

                int m3Cobrados =
                        Math.min(consumoRestante, tamanhoFaixa);

                if (m3Cobrados <= 0) {
                    break;
                }

                BigDecimal subtotal = faixa.getValorUnitario().multiply(BigDecimal.valueOf(m3Cobrados)).setScale(2, RoundingMode.HALF_UP);

                valorTotal = valorTotal.add(subtotal).setScale(2, RoundingMode.HALF_UP);


                DetalhamentoResponseDto detalhe = new DetalhamentoResponseDto();
                detalhe.setFaixa(new DetalhamentoResponseDto.FaixaDto(faixa.getInicio(), faixa.getFim()));
                detalhe.setM3Cobrados(m3Cobrados);
                detalhe.setValorUnitario(faixa.getValorUnitario().setScale(2, RoundingMode.HALF_UP));
                detalhe.setSubtotal(subtotal);

                detalhes.add(detalhe);

                consumoRestante -= m3Cobrados;
            }

             CalculoResponseDto calculoResponseDto = new CalculoResponseDto();
                calculoResponseDto.setCategoria(CategoriaEnum.valueOf(request.getCategoria().name()));
                calculoResponseDto.setConsumoTotal(request.getConsumo());
                calculoResponseDto.setValorTotal(valorTotal);
                calculoResponseDto.setDetalhamento(detalhes);

            return calculoResponseDto;
        }
}
