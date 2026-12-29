# Budgeting

Aplicação de gestão de gastos financeiros com API REST e integração de voz com IA, desenvolvida ao longo do Bootcamp Itau 2026. Permite cadastrar transações, consultar gastos por categoria e enviar solicitações por áudio.

## Tecnologias

- Java 25 e Maven
- Spring Boot, Spring Web e Spring Data JPA
- Spring AI com OpenAI
- MySQL e Docker Compose
- Jakarta Bean Validation e Lombok
- JUnit e Mockito

## Como executar

Instale o JDK 25 e mantenha o Docker com Docker Compose em execução. Abra o PowerShell na pasta raiz do projeto e execute:

cd budgeting
$env:SPRING_AI_OPENAI_APIKEY = "SUA_CHAVE"
.\mvnw.cmd spring-boot:run

O Spring Boot pode iniciar o MySQL usando compose.yml. A API fica disponível por padrão em http://localhost:8080. A chave da OpenAI é necessária para a configuração da integração com IA.

**Atenção aos dados locais.** A configuração atual usa spring.jpa.hibernate.ddl-auto=create e recria as tabelas ao iniciar. Revise essa configuração antes de usar um banco com dados importantes.

## Melhoria implementada

A validação ocorre antes de salvar uma transação.

- O domínio exige descrição preenchida, valor positivo e categoria informada.
- A API usa Bean Validation com @NotBlank, @Positive, @NotNull e @Valid.
- As regras do domínio também se aplicam às chamadas do Spring AI.
- O tratamento de erros retorna HTTP 400 para entradas inválidas.
- Os testes unitários verificam a gravação válida e a rejeição de entradas inválidas antes de chamar o repositório.

O campo amount usa centavos. Por exemplo, 1590 representa R$ 15,90.

## Testar com Postman

Com a aplicação em execução, abra o Postman.

### 1. Cadastrar uma transação

1. Crie uma requisição POST para http://localhost:8080/transactions.
2. Em Body, selecione raw e JSON.
3. Cole o conteúdo abaixo e clique em Send.

json
{
  "description": "Compra no mercado",
  "category": "GROCERIES",
  "amount": 1590
}
~~~

O resultado esperado é HTTP 201 Created. Em Scripts > Post-response, adicione o teste e envie novamente se desejar criar outra transação.

javascript
pm.test("Transação criada", function () {
    pm.response.to.have.status(201);
    pm.expect(pm.response.json().id).to.be.a("string");
});
~~~

### 2. Consultar por categoria

Crie uma requisição GET para http://localhost:8080/transactions/GROCERIES e clique em Send. O resultado esperado é HTTP 200 e uma lista com a transação cadastrada.

As categorias disponíveis são GROCERIES, PHARMA e AUTO.

javascript
pm.test("Consulta retornou uma lista", function () {
    pm.response.to.have.status(200);
    pm.expect(pm.response.json()).to.be.an("array");
});


### 3. Validar entradas inválidas

Crie uma requisição POST para http://localhost:8080/transactions e selecione Body > raw > JSON. Envie

json
{
  "description": "Teste",
  "category": "AUTO",
  "amount": 0
}


O resultado esperado é HTTP 400. Adicione em Scripts > Post-response

javascript
pm.test("Entrada inválida rejeitada", function () {
    pm.response.to.have.status(400);
});


Repita com valor negativo, descrição vazia ou categoria nula, usando valores válidos nos demais campos. Consulte GET /transactions/AUTO antes e depois para confirmar que não houve gravação.

### 4. Testar áudio

Com a integração OpenAI configurada, crie uma requisição POST para http://localhost:8080/transactions/ai. Em Body > form-data, adicione a chave file, selecione o tipo File e escolha um áudio. Use Send and Download para salvar a resposta MP3. A integração externa pode gerar custos.

## Testes automatizados

Na pasta budgeting, execute no Powershell


.\mvnw.cmd test


Os sete cenários de PersistTransactionUseCaseTest passaram em execução isolada. Na verificação anterior, a compilação completa dos testes falhou em OpenAiChatModelIT por uma referência a OpenAiApi ausente na versão utilizada do Spring AI.

### 5. Considerações finais

Ao longo do desenvolvimento deste projeto, foi possível explorar diversas funcionalidades do Spring no ecossistema Java. Conceitos como Design Patterns, Domain-Driven Design (DDD) e baixo acoplamento foram abordados, contribuindo para uma melhor organização e manutenção do código.

O projeto representa um desafio para iniciantes, proporcionando uma visão prática de como aplicações modernas integram inteligência artificial às suas funcionalidades. Além disso, permitiu aplicar conhecimentos de validação de dados, persistência e desenvolvimento de APIs REST.
