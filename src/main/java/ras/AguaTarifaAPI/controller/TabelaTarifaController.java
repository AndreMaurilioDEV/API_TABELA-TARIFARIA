package ras.AguaTarifaAPI.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ras.AguaTarifaAPI.dtos.requests.TabelaTarifariaRequestDto;
import ras.AguaTarifaAPI.dtos.responses.TabelaTarifariaResponseDto;
import ras.AguaTarifaAPI.service.TabelaTarifaService;

import java.util.List;

@RestController
@RequestMapping("/api/tabelas-tarifarias")
@RequiredArgsConstructor
public class TabelaTarifaController {

    private final TabelaTarifaService tabelaTarifaService;


    @PostMapping
    public ResponseEntity<TabelaTarifariaResponseDto> criarTabelaTarifa(@RequestBody @Valid TabelaTarifariaRequestDto tabelaRequest) {
        TabelaTarifariaResponseDto response = tabelaTarifaService.criarTabelaTarifaria(tabelaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TabelaTarifariaResponseDto>> listarTabelasTarifarias() {
        return ResponseEntity.ok(tabelaTarifaService.listar());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirTabelaTarifaria(@PathVariable Long id) {
        tabelaTarifaService.excluirTabelaTarifaria(id);
        return ResponseEntity.noContent().build();
    }


}
