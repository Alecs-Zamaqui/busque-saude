package br.edu.buscasaude.controller;

import br.edu.buscasaude.dto.checkin.CheckInRequestDTO;
import br.edu.buscasaude.dto.checkin.CheckInResponseDTO;
import br.edu.buscasaude.model.CheckIn;
import br.edu.buscasaude.model.Hospital;
import br.edu.buscasaude.service.CheckInService;
import br.edu.buscasaude.service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkins")
public class CheckInController
{
    private final CheckInService service;
    private final HospitalService hospitalService;

    public CheckInController(CheckInService service, HospitalService hospitalService)
    {
        this.service = service;
        this.hospitalService = hospitalService;
    }

    @PostMapping
    public ResponseEntity<CheckInResponseDTO> cadastrar(
            @Valid @RequestBody CheckInRequestDTO request)
    {
        CheckIn cadastrado = service.cadastrar(converterParaModel(request));
        if (cadastrado == null)
        {
            return ResponseEntity.notFound().build(); // hospital inexistente ou inativo
        }
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(converterParaResponse(cadastrado));
    }

    @GetMapping("/{protocolo}")
    public ResponseEntity<CheckInResponseDTO> consultar(@PathVariable String protocolo)
    {
        CheckIn checkIn = service.consultarPorProtocolo(protocolo);
        if (checkIn == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(converterParaResponse(checkIn));
    }

    private CheckIn converterParaModel(CheckInRequestDTO dto)
    {
        CheckIn checkIn = new CheckIn();
        checkIn.setHospitalId(dto.getHospitalId());
        checkIn.setNomePaciente(dto.getNome().trim());
        checkIn.setEmail(dto.getEmail());
        checkIn.setTelefone(dto.getTelefone());
        return checkIn;
    }

    private CheckInResponseDTO converterParaResponse(CheckIn checkIn)
    {
        Hospital hospital = hospitalService.consultar(checkIn.getHospitalId());
        CheckInResponseDTO dto = new CheckInResponseDTO();
        dto.setProtocolo(checkIn.getProtocolo());
        dto.setHospitalId(checkIn.getHospitalId());
        dto.setHospitalNome(hospital != null ? hospital.getNome() : null);
        dto.setNomePaciente(checkIn.getNomePaciente());
        dto.setTempoEsperaEstimado(checkIn.getTempoEsperaEstimado());
        dto.setStatus(checkIn.getStatus());
        dto.setDataHora(checkIn.getDataHora());
        return dto; // e-mail e telefone do paciente NÃO voltam na resposta
    }
}
