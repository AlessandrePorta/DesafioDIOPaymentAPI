# API de Pagamentos Simulados

Projeto do desafio **Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework**, da DIO. A API registra pagamentos simulados em reais e permite consultá-los por ID. Os dados ficam em um banco H2 em memória durante a execução.

## Padrões aplicados

| Padrão | Aplicação no projeto |
| --- | --- |
| **Strategy** | `PaymentStrategy` define o contrato de simulação. Pix, cartão de crédito e boleto têm implementações próprias. O Spring injeta as estratégias disponíveis na fachada. |
| **Facade** | `PaymentFacade` fornece as operações de criação e consulta ao controller. Ela seleciona a estratégia pelo método e coordena a persistência com Spring Data JPA. |

Para incluir um método, adicione seu valor em `PaymentMethod` e implemente `PaymentStrategy` em um componente Spring. A fachada verifica na inicialização se cada método tem uma estratégia.

## Como rodar

Requer JDK 21 disponível no terminal. O Maven Wrapper baixa a versão de Maven definida pelo projeto quando necessário.

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS, use `./mvnw spring-boot:run`. Para executar os testes, use `test` no lugar de `spring-boot:run`.

## Exemplos

```powershell
$body = @{ amount = 49.90; method = "PIX" } | ConvertTo-Json
$payment = Invoke-RestMethod -Method Post -Uri http://localhost:8080/payments -ContentType application/json -Body $body
$payment
Invoke-RestMethod -Uri "http://localhost:8080/payments/$($payment.id)"
```

| Operação | Resultado |
| --- | --- |
| `POST /payments` | `201 Created` com os dados do pagamento e o endereço da consulta no cabeçalho `Location` |
| `GET /payments/{id}` | `200 OK` para um pagamento registrado ou `404 Not Found` para um UUID desconhecido |

Na criação, `amount` deve ser de pelo menos 0,01, com até 12 dígitos inteiros e duas casas decimais. Valores inválidos, campos ausentes e métodos desconhecidos retornam `400 Bad Request`.

| Método | Status inicial | Informação retornada |
| --- | --- | --- |
| `PIX` | `PENDING` | Referência fictícia de Pix |
| `CREDIT_CARD` | `APPROVED` | Referência de autorização simulada |
| `BOLETO` | `PENDING` | Referência fictícia de boleto |

As referências servem para demonstrar o fluxo. A API não recebe dados de cartão nem se conecta a provedores de pagamento.
