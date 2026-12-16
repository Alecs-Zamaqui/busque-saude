package br.edu.buscasaude.service;

import br.edu.buscasaude.model.CheckIn;
import br.edu.buscasaude.model.Hospital;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CheckInService
{
    private final Map<String, CheckIn> checkIns = new ConcurrentHashMap<>();
    private final AtomicLong sequencia = new AtomicLong(0);
    private final HospitalService hospitalService; // Injeção de Dependência (Semana 02)

    public CheckInService(HospitalService hospitalService)
    {
        this.hospitalService = hospitalService;
    }

    /**
     * Regras de negócio (ficam no Service, não no DTO):
     * - o hospital precisa existir e estar ativo;
     * - o protocolo gerado precisa ser único.
     * Retorna null se o hospital não existir.
     */
    public CheckIn cadastrar(CheckIn checkIn)
    {
        Hospital hospital = hospitalService.consultar(checkIn.getHospitalId());
        if (hospital == null)
        {
            return null;
        }
        checkIn.setId(sequencia.incrementAndGet());
        checkIn.setProtocolo(gerarProtocoloUnico());
        checkIn.setTempoEsperaEstimado(hospital.getTempoEsperaMinutos());
        checkIn.setStatus("CHECKED_IN");
        checkIn.setDataHora(LocalDateTime.now());
        checkIns.put(checkIn.getProtocolo(), checkIn);
        return checkIn;
    }

    public CheckIn consultarPorProtocolo(String protocolo)
    {
        return checkIns.get(protocolo.toUpperCase());
    }

    private String gerarProtocoloUnico()
    {
        String protocolo;
        do
        {
            String tempo = Long.toString(System.currentTimeMillis(), 36).toUpperCase();
            String aleatorio = Long.toString(ThreadLocalRandom.current().nextLong(36 * 36 * 36 * 36), 36).toUpperCase();
            protocolo = "BS" + tempo + aleatorio;
        }
        while (checkIns.containsKey(protocolo));
        return protocolo;
    }
}
