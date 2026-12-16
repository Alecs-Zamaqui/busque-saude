package br.edu.buscasaude.service;

import br.edu.buscasaude.model.Hospital;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class HospitalService
{
    private final Map<Long, Hospital> hospitais = new ConcurrentHashMap<>();
    private final AtomicLong sequencia = new AtomicLong(0);

    public HospitalService()
    {
        // Tempos de espera SIMULADOS (demonstração)
        semear("Hospital e Pronto-Socorro Municipal de Cuiabá", "Público (SUS)", "Rua Orivaldo M. de Souza, Ribeirão do Lipa - Cuiabá, MT", "", 120);
        semear("Hospital Santa Rosa", "Privado", "Rua Adel Maluf, 119 - Jardim Mariana, Cuiabá, MT", "(65) 3618-8000", 15);
        semear("Hospital Geral Universitário", "Privado", "Rua Treze de Junho, 2101 - Centro, Cuiabá, MT", "", 25);
        semear("Hospital São Mateus", "Privado", "Av. Aclimação, 335 - Bosque da Saúde, Cuiabá, MT", "(65) 3051-2222", 40);
        semear("Hospital Unimed Cuiabá", "Privado (Unimed)", "Rua Barão de Melgaço, 2057 - Centro Sul, Cuiabá, MT", "(65) 3319-3500", 55);
    }

    private void semear(String nome, String tipo, String endereco, String telefone, int espera)
    {
        Hospital h = new Hospital();
        h.setNome(nome);
        h.setTipo(tipo);
        h.setEndereco(endereco);
        h.setTelefone(telefone);
        h.setTempoEsperaMinutos(espera);
        cadastrar(h);
    }

    /** Requisito crítico: ordenar pelo MENOR tempo de espera. */
    public List<Hospital> listar()
    {
        return hospitais.values().stream()
                .filter(Hospital::getAtivo)
                .sorted(Comparator.comparing(Hospital::getTempoEsperaMinutos))
                .toList();
    }

    public Hospital consultar(Long id)
    {
        Hospital h = hospitais.get(id);
        return (h != null && h.getAtivo()) ? h : null;
    }

    public Hospital cadastrar(Hospital hospital)
    {
        hospital.setId(sequencia.incrementAndGet());
        hospital.setAtivo(true);
        hospital.setUltimaAtualizacao(LocalDateTime.now());
        hospitais.put(hospital.getId(), hospital);
        return hospital;
    }

    public Hospital atualizar(Long id, Hospital dados)
    {
        Hospital existente = consultar(id);
        if (existente == null)
        {
            return null;
        }
        existente.setNome(dados.getNome());
        existente.setTipo(dados.getTipo());
        existente.setEndereco(dados.getEndereco());
        existente.setTelefone(dados.getTelefone());
        existente.setTempoEsperaMinutos(dados.getTempoEsperaMinutos());
        existente.setUltimaAtualizacao(LocalDateTime.now());
        return existente;
    }
}
