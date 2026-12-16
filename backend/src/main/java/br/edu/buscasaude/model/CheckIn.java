package br.edu.buscasaude.model;

import java.time.LocalDateTime;

public class CheckIn
{
    private Long id;
    private String protocolo;
    private Long hospitalId;
    private String nomePaciente;
    private String email;
    private String telefone;
    private Integer tempoEsperaEstimado;
    private String status;
    private LocalDateTime dataHora;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProtocolo() { return protocolo; }
    public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public String getNomePaciente() { return nomePaciente; }
    public void setNomePaciente(String n) { this.nomePaciente = n; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public Integer getTempoEsperaEstimado() { return tempoEsperaEstimado; }
    public void setTempoEsperaEstimado(Integer t) { this.tempoEsperaEstimado = t; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
