package ras.AguaTarifaAPI.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ras.AguaTarifaAPI.dtos.requests.CalculoRequestDto;
import ras.AguaTarifaAPI.dtos.responses.CalculoResponseDto;
import ras.AguaTarifaAPI.service.CalculoService;

@RestController
@RequestMapping("/api/calculos")
@RequiredArgsConstructor
public class CalculoController {

    private final CalculoService calculoService;

    @PostMapping
    public ResponseEntity<CalculoResponseDto> calcularTarifa(@RequestBody @Valid CalculoRequestDto request) {
        CalculoResponseDto response = calculoService.calcularValorConsumo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
