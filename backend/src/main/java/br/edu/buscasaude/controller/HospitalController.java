package br.edu.buscasaude.controller;

import br.edu.buscasaude.dto.hospital.HospitalRequestDTO;
import br.edu.buscasaude.dto.hospital.HospitalResponseDTO;
import br.edu.buscasaude.model.Hospital;
import br.edu.buscasaude.service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitais")
public class HospitalController
{
    private final HospitalService service;

    public HospitalController(HospitalService service)
    {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<HospitalResponseDTO>> listar()
    {
        List<HospitalResponseDTO> hospitais = service.listar()
                .stream()
                .map(this::converterParaResponse)
                .toList();
        return ResponseEntity.ok(hospitais);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HospitalResponseDTO> consultar(@PathVariable Long id)
    {
        Hospital hospital = service.consultar(id);
        if (hospital == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(converterParaResponse(hospital));
    }

    @PostMapping
    public ResponseEntity<HospitalResponseDTO> cadastrar(
            @Valid @RequestBody HospitalRequestDTO request)
    {
        Hospital cadastrado = service.cadastrar(converterParaModel(request));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(converterParaResponse(cadastrado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HospitalResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody HospitalRequestDTO request)
    {
        Hospital atualizado = service.atualizar(id, converterParaModel(request));
        if (atualizado == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(converterParaResponse(atualizado));
    }

    private Hospital converterParaModel(HospitalRequestDTO dto)
    {
        Hospital hospital = new Hospital();
        hospital.setNome(dto.getNome().trim());
        hospital.setTipo(dto.getTipo().trim());
        hospital.setEndereco(dto.getEndereco().trim());
        hospital.setTelefone(dto.getTelefone() == null ? "" : dto.getTelefone().trim());
        hospital.setTempoEsperaMinutos(dto.getTempoEsperaMinutos());
        return hospital;
    }

    private HospitalResponseDTO converterParaResponse(Hospital hospital)
    {
        HospitalResponseDTO dto = new HospitalResponseDTO();
        dto.setId(hospital.getId());
        dto.setNome(hospital.getNome());
        dto.setTipo(hospital.getTipo());
        dto.setEndereco(hospital.getEndereco());
        dto.setTelefone(hospital.getTelefone());
        dto.setTempoEsperaMinutos(hospital.getTempoEsperaMinutos());
        int t = hospital.getTempoEsperaMinutos();
        dto.setNivelEspera(t <= 30 ? "CURTO" : t <= 60 ? "MODERADO" : "LONGO");
        return dto; // ativo e ultimaAtualizacao NÃO são expostos
    }
}
