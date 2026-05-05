# arquitetura-hexagonal

Este projeto é um exemplo de aplicação Java utilizando a arquitetura hexagonal (Ports & Adapters), também conhecida como Clean Architecture.

## O que é arquitetura hexagonal?
A arquitetura hexagonal tem como objetivo separar as regras de negócio (domínio) das dependências externas (banco de dados, web, frameworks, etc), promovendo baixo acoplamento e alta testabilidade. Ela organiza o sistema em camadas:

- **Domínio:** Regras de negócio puras, sem dependências externas.
- **Portas (Ports):** Interfaces que definem contratos de entrada (use cases) e saída (repositórios, gateways).
- **Aplicação (Application):** Implementação dos casos de uso, orquestrando o domínio e as portas.
- **Adaptadores (Adapters):** Implementações concretas das portas, como controllers REST, persistência, etc.

## Estrutura do Projeto

```
src/
  main/
    java/
      com/pattern/hexagonal/
        domain/           # Entidades e regras de negócio (ex: Pessoa.java)
        port/
          in/            # Portas de entrada (ex: PessoaUseCase.java)
          out/           # Portas de saída (ex: PessoaRepository.java)
        application/      # Serviços de aplicação (ex: PessoaService.java)
        adapters/
          controller/    # Controllers REST e DTOs (ex: PessoaController.java, PessoaRequestDTO.java)
          persistence/   # Implementação de persistência (ex: PessoaEntity.java, PessoaRepositoryImpl.java)
    resources/
      application.yml    # Configuração do banco H2
```

## Exemplo de fluxo CRUD (Pessoa)

1. **Entrada:**
   - O usuário faz uma requisição HTTP para o endpoint `/pessoas`.
   - O `PessoaController` recebe a requisição e converte o JSON em um DTO.
2. **Porta de entrada:**
   - O controller chama o serviço de aplicação via a interface `PessoaUseCase`.
3. **Aplicação:**
   - O `PessoaService` executa a lógica de negócio, converte DTOs em entidades de domínio e chama a porta de saída (`PessoaRepository`).
4. **Porta de saída e adaptador:**
   - O `PessoaRepositoryImpl` implementa a interface de persistência, usando o JPA para salvar/buscar dados no banco H2.
5. **Resposta:**
   - O resultado é convertido em DTO de resposta e devolvido ao usuário pelo controller.

## Benefícios
- **Isolamento:** O domínio não depende de frameworks, banco ou detalhes de infraestrutura.
- **Testabilidade:** Fácil testar regras de negócio sem precisar de banco ou servidor web.
- **Facilidade de manutenção:** Trocar banco, framework ou interface de usuário sem afetar o núcleo do sistema.

## Como rodar
1. Certifique-se de ter Java 17+ e Maven instalados.
2. Execute:
   ```
   mvn spring-boot:run
   ```
3. Acesse o H2 console em `/h2-console` (usuário: sa, sem senha).
4. Teste os endpoints REST para `/pessoas` (CRUD).

## Endpoints principais
- `POST /pessoas` — Cadastrar pessoa
- `GET /pessoas` — Listar pessoas
- `GET /pessoas/{id}` — Buscar pessoa por id
- `PUT /pessoas/{id}` — Atualizar pessoa
- `DELETE /pessoas/{id}` — Remover pessoa

## Observação
O projeto também possui um exemplo de Hello World em `/hello` para fins didáticos.
