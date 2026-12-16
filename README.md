# Busque Saúde

Sistema de busca de hospitais de Cuiabá-MT por menor tempo de espera, com check-in online e protocolo de atendimento.
Projeto Integrador, ADS, Programação Web II (Semana 04: DTOs e Validação de Dados).

## Estrutura

```
busque-saude/
├── frontend/index.html   # Interface (HTML/JS), abre direto no navegador
└── backend/              # API REST em Java 17 + Spring Boot 3
    └── src/main/java/br/edu/buscasaude
        ├── controller/   # HospitalController, CheckInController (@Valid, conversão DTO <-> Model)
        ├── service/      # HospitalService, CheckInService (regras de negócio)
        ├── dto/
        │   ├── hospital/ # HospitalRequestDTO, HospitalResponseDTO
        │   └── checkin/  # CheckInRequestDTO, CheckInResponseDTO
        └── model/        # Hospital, CheckIn
```

A camada Repository ainda não existe. Ela entra na Semana 05 com Spring Data JPA. Por enquanto os dados ficam em memória nos Services e são perdidos ao reiniciar a API.

## Como executar

Requisitos: JDK 17+ e Maven.

```bash
cd backend
mvn spring-boot:run
```

- API: http://localhost:8080/api/hospitais
- Swagger UI: http://localhost:8080/swagger-ui.html

## Endpoints

| Método | Rota | Descrição | Status |
|---|---|---|---|
| GET | /api/hospitais | Lista hospitais ordenados pelo menor tempo de espera | 200 |
| GET | /api/hospitais/{id} | Consulta um hospital | 200 / 404 |
| POST | /api/hospitais | Cadastra hospital | 201 / 400 |
| PUT | /api/hospitais/{id} | Atualiza hospital | 200 / 400 / 404 |
| POST | /api/checkins | Realiza check-in e gera protocolo | 201 / 400 / 404 |
| GET | /api/checkins/{protocolo} | Consulta check-in pelo protocolo | 200 / 404 |

## DTOs e validações (Semana 04)

| DTO | Campo | Validação |
|---|---|---|
| CheckInRequestDTO | hospitalId | @NotNull, @Positive |
| | nome | @NotBlank, @Size(3 a 100) |
| | email | @Email (opcional) |
| | telefone | @Size(max 20) (opcional) |
| HospitalRequestDTO | nome | @NotBlank, @Size(3 a 255) |
| | tipo, endereco | @NotBlank |
| | tempoEsperaMinutos | @NotNull, @Min(0), @Max(600) |

- **Validação estrutural** (formato e presença) fica nos DTOs, ativada com `@Valid` nos Controllers.
- **Regra de negócio** (hospital precisa existir e estar ativo; protocolo único) fica no Service.
- Campos internos (`ativo`, `ultimaAtualizacao`) existem no Model mas **não** aparecem nos DTOs.
- Dados de contato do paciente (e-mail e telefone) não voltam no `CheckInResponseDTO`.

## Testes manuais (Swagger ou curl)

Check-in válido, retorna 201:
```bash
curl -i -X POST localhost:8080/api/checkins -H "Content-Type: application/json" \
  -d '{"hospitalId":2,"nome":"Ana Souza","email":"ana@email.com"}'
```

Nome vazio, retorna 400:
```bash
curl -i -X POST localhost:8080/api/checkins -H "Content-Type: application/json" \
  -d '{"hospitalId":2,"nome":"","email":"ana@email.com"}'
```

E-mail inválido, retorna 400:
```bash
curl -i -X POST localhost:8080/api/checkins -H "Content-Type: application/json" \
  -d '{"hospitalId":2,"nome":"Ana","email":"ana"}'
```

Hospital inexistente, retorna 404:
```bash
curl -i -X POST localhost:8080/api/checkins -H "Content-Type: application/json" \
  -d '{"hospitalId":99,"nome":"Ana Souza"}'
```

## Observações

- Os tempos de espera são **simulados** para demonstração.
- Endereços e telefones dos hospitais foram pesquisados na web e devem ser conferidos antes do uso real.

## Evolução do projeto

Semana 01 HTTP + MVC → 02 IoC + DI → 03 API REST + Swagger → **04 DTO + Validation** → 05 Spring Data JPA + banco.
