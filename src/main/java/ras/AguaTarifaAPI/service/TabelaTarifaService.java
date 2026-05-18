package ras.AguaTarifaAPI.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ras.AguaTarifaAPI.dtos.requests.CategoriaRequestDto;
import ras.AguaTarifaAPI.dtos.requests.FaixaConsumoRequestDto;
import ras.AguaTarifaAPI.dtos.requests.TabelaTarifariaRequestDto;
import ras.AguaTarifaAPI.dtos.responses.TabelaTarifariaResponseDto;
import ras.AguaTarifaAPI.entity.CategoriaTarifa;
import ras.AguaTarifaAPI.entity.FaixaConsumo;
import ras.AguaTarifaAPI.entity.TabelaTarifaria;
import ras.AguaTarifaAPI.mapper.TabelaTarifariaMapper;
import ras.AguaTarifaAPI.repository.TabelaTarifariaRepository;
import ras.AguaTarifaAPI.service.exceptions.NotFoundException;
import ras.AguaTarifaAPI.service.exceptions.RegraDeNegocioException;

import java.util.Comparator;
import java.util.List;

@Service
public class TabelaTarifaService {
    private final TabelaTarifariaRepository  tabelaTarifariaRepository;

    @Autowired
    public TabelaTarifaService(TabelaTarifariaRepository tabelaTarifariaRepository) {
        this.tabelaTarifariaRepository = tabelaTarifariaRepository;
    }

    public List<TabelaTarifariaResponseDto> listar() {
        return tabelaTarifariaRepository.findAll().stream()
                .map(TabelaTarifariaMapper::toResponse)
                .toList();
    }

    @Transactional
    public Void excluirTabelaTarifaria(Long id) {
        TabelaTarifaria tabela = tabelaTarifariaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tabela tarifária não encontrada"));

        tabelaTarifariaRepository.deleteById(tabela.getId());
        return null;
    }

    @Transactional
    public TabelaTarifariaResponseDto criarTabelaTarifaria(TabelaTarifariaRequestDto request) {

        TabelaTarifaria tabelaTarifaria = new TabelaTarifaria();
        tabelaTarifaria.setNome(request.getNome());
        tabelaTarifaria.setDescricao(request.getDescricao());
        tabelaTarifaria.setVigencia(request.getVigencia());
        tabelaTarifaria.setAtiva(true);

        for (CategoriaRequestDto categoriaDto : request.getCategorias()) {
            validarFaixa(categoriaDto.getFaixas());

            CategoriaTarifa categoriaTarifa = new CategoriaTarifa();
            categoriaTarifa.setTabelaTarifaria(tabelaTarifaria);
            categoriaTarifa.setCategoria(categoriaDto.getCategoria());

            for (FaixaConsumoRequestDto faixaDto : categoriaDto.getFaixas()) {
                FaixaConsumo faixaConsumo = new FaixaConsumo();
                faixaConsumo.setInicio(faixaDto.getInicio());
                faixaConsumo.setFim(faixaDto.getFim());
                faixaConsumo.setValorUnitario(faixaDto.getValorUnitario());
                faixaConsumo.setCategoriaTarifa(categoriaTarifa);
                categoriaTarifa.getFaixas().add(faixaConsumo);
            }

            tabelaTarifaria.getCategorias().add(categoriaTarifa);
        }

        TabelaTarifaria tabelaSalva = tabelaTarifariaRepository.save(tabelaTarifaria);
        return TabelaTarifariaMapper.toResponse(tabelaSalva);
    }

    private void validarFaixa(List<FaixaConsumoRequestDto> faixas) {

        if (faixas == null || faixas.isEmpty()) {
            throw new RegraDeNegocioException(
                    "A categoria deve possuir faixas"
            );
        }

        faixas.sort(Comparator.comparing(FaixaConsumoRequestDto::getInicio));

        for (int i = 0; i < faixas.size() - 1; i++) {

            FaixaConsumoRequestDto atual = faixas.get(i);
            FaixaConsumoRequestDto proxima = faixas.get(i + 1);

            validarOrdemValida(atual);
            validarNaoSobreposicao(atual, proxima);
        }

        validarOrdemValida(faixas.getLast());

        validarCoberturaCompleta(faixas);
        validarCoberturaSuficiente(faixas);

    }

    private void validarOrdemValida(FaixaConsumoRequestDto faixa) {

        if (faixa.getInicio() >= faixa.getFim()) {

            throw new RegraDeNegocioException(
                    "O início da faixa deve ser menor que o fim"
            );
        }
    }

    private void validarNaoSobreposicao(
            FaixaConsumoRequestDto atual,
            FaixaConsumoRequestDto proxima
    ) {

        if (proxima.getInicio() <= atual.getFim()) {

            throw new RegraDeNegocioException(
                    "Existem faixas sobrepostas"
            );
        }
    }


    private void validarCoberturaCompleta(
            List<FaixaConsumoRequestDto> faixas
    ) {

        FaixaConsumoRequestDto primeira = faixas.getFirst();

        if (primeira.getInicio() != 0) {

            throw new RegraDeNegocioException(
                    "A primeira faixa deve iniciar em 0"
            );
        }
    }

    private void validarCoberturaSuficiente(
            List<FaixaConsumoRequestDto> faixas
    ) {

        for (int i = 0; i < faixas.size() - 1; i++) {

            FaixaConsumoRequestDto atual = faixas.get(i);

            FaixaConsumoRequestDto proxima = faixas.get(i + 1);

            if (proxima.getInicio() != atual.getFim() + 1) {

                throw new RegraDeNegocioException(
                        "Existem intervalos sem cobertura"
                );
            }
        }
    }


}
