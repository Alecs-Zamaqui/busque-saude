package br.edu.buscasaude.dto.checkin;

import java.time.LocalDateTime;

public class CheckInResponseDTO
{
    private String protocolo;
    private Long hospitalId;
    private String hospitalNome;
    private String nomePaciente;
    private Integer tempoEsperaEstimado;
    private String status;
    private LocalDateTime dataHora;

    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public String getHospitalNome() { return hospitalNome; }
    public void setHospitalNome(String hospitalNome) { this.hospitalNome = hospitalNome; }
    public String getNomePaciente() { return nomePaciente; }
    public void setNomePaciente(String n) { this.nomePaciente = n; }
    public Integer getTempoEsperaEstimado() { return tempoEsperaEstimado; }
    public void setTempoEsperaEstimado(Integer t) { this.tempoEsperaEstimado = t; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
