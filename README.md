# subscription-api-spring-oop

API REST de gestão de assinaturas construída com Spring Boot.  
Projeto de estudo, parte de uma progressão deliberada rumo ao mercado backend Java.

---

## Por que esse projeto existe

Esse projeto não foi feito para impressionar. Foi feito para consolidar.

Estou em transição de carreira para desenvolvimento backend Java, estudando de forma autodidata e progressiva. Cada projeto tem um objetivo específico, esse foi me aprofundar em conceitos que ainda estavam frágeis depois do projeto anterior: `Optional`, `throw`, injeção de dependência, e como juntar tudo isso num sistema com regras de negócio reais.

Queria também entender OOP além da teoria. Não decorar herança e polimorfismo, aplicar de verdade, num sistema onde cada plano calcula o preço do seu jeito e o sistema não precisa saber qual é qual.

---

## O que foi mais difícil

Criar métodos que juntam várias classes ao mesmo tempo.

No `SubscriptionService`, o método `subscribe` precisa buscar o usuário, verificar se existe, buscar o plano, verificar se o usuário já tem assinatura, criar a assinatura, salvar e vincular ao usuário — tudo em sequência, com tratamento de erro em cada passo.

Esse tipo de lógica encadeada ainda é meu calcanhar de Aquiles. Acabo esquecendo o que cada parte faz e preciso reler o código para me situar. Estou trabalhando nisso com repetição.

---

## O que ainda está frágil — sendo honesto

- Criar métodos com lógica encadeada no Service
- Saber quando usar `Optional` e quando retornar o tipo direto
- Extrair valor do `Optional` com `.get()` depois de verificar
- Lógica de delegação — às vezes ainda quero reescrever no Service o que o Repository já faz

Estou documentando isso porque faz parte do processo. Cada projeto seguinte vai repetir esses padrões até virarem reflexo.

---

## Decisões de engenharia

**Por que classe abstrata e não interface pura para `Plan`?**  
Os planos compartilham atributos reais — `name`, `basePrice`, `durationInDays`. Uma interface não carrega estado. A classe abstrata permite compartilhar esses atributos entre todos os planos enquanto força cada filho a implementar `getPrice()` do seu jeito.

**Por que `SubscriptionService` injeta `UserService` e `PlanService` e não os Repositories diretamente?**  
Cada Service é dono das regras da sua entidade. O `SubscriptionService` não precisa saber como buscar um usuário — ele delega para quem sabe. Ir direto no Repository quebraria o SRP e jogaria fora as validações que cada Service já faz.

---

## O que aprendi na prática sobre herança e polimorfismo

Herança é tudo que você recebe da classe mãe sem precisar reescrever. `BasicPlan`, `ProPlan` e `EnterprisePlan` herdam `name`, `id` e `durationInDays` do `Plan` — nenhum filho precisa declarar isso.

Polimorfismo é quando você pega algo herdado e define do seu jeito. Cada plano implementa `getPrice()` diferente — o `BasicPlan` retorna o preço base, o `ProPlan` aplica 10% de desconto, o `EnterprisePlan` aplica 20%. O sistema chama `getPrice()` sem saber qual plano é — e cada um responde do seu jeito.

Na prática isso significa que a lista de planos é `List<Plan>` — e funciona para os três filhos sem nenhum `if`.

---

## Arquitetura

```
com.murilo.subscription_api
├── model
│   ├── Priceable.java          (interface — contrato de preço)
│   ├── Plan.java               (classe abstrata — base dos planos)
│   ├── BasicPlan.java          (R$29,99 — sem desconto)
│   ├── ProPlan.java            (R$59,99 — 10% de desconto)
│   ├── EnterprisePlan.java     (R$99,99 — 20% de desconto)
│   ├── User.java
│   └── Subscription.java
├── repository
│   ├── UserRepository.java
│   ├── PlanRepository.java     (planos pré-carregados no construtor)
│   └── SubscriptionRepository.java
├── service
│   ├── UserService.java        (valida idade mínima de 18 anos)
│   ├── PlanService.java
│   └── SubscriptionService.java (regra principal — assinar e cancelar)
└── controller
    ├── UserController.java
    ├── PlanController.java
    └── SubscriptionController.java
```

---

## Regras de negócio

- Usuário precisa ter 18 anos ou mais para se cadastrar
- Usuário não pode assinar um plano se já tiver assinatura ativa
- A data de expiração é calculada automaticamente com base na duração do plano
- Após cancelar, o usuário pode assinar novamente

---

## Endpoints

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | `/plans` | Lista todos os planos disponíveis |
| GET | `/plans/{id}` | Busca plano por ID |
| POST | `/users` | Cria um novo usuário |
| GET | `/users` | Lista todos os usuários |
| GET | `/users/{id}` | Busca usuário por ID |
| DELETE | `/users/{id}` | Remove usuário |
| POST | `/subscription/{userId}/{planId}` | Assina um plano |
| DELETE | `/subscription/{userId}` | Cancela assinatura |

---

## Exemplo de uso

**Assinar um plano:**
```
POST /subscription/{userId}/{planId}
```

**Resposta:**
```json
{
    "id": "df2d4d86-67d9-46b0-859b-5c64d3e11c9e",
    "plan": {
        "name": "ProPlan",
        "basePrice": 59.99,
        "price": 53.99,
        "durationInDays": 60
    },
    "startDate": "2026-03-29",
    "endDate": "2026-05-28"
}
```

---

## Stack

- Java 21
- Spring Boot 4.0.5
- Spring Web
- Spring Boot DevTools
- Maven
- Dados em memória — PostgreSQL entra nos próximos projetos

---

## O que vem a seguir

Os próximos projetos vão integrar tudo que construí até aqui com banco de dados real — PostgreSQL e Spring Data JPA. Depois disso, segurança: autenticação JWT e autorização por roles.

Objetivo de longo prazo: backend Java com perfil de mercado brasileiro: Java, Spring Boot e AWS.

---

## Sobre o estudo

Estudo de forma autodidata e progressiva, cada projeto repete e evolui o anterior, adicionando uma camada nova em cima do que já foi consolidado. O objetivo não é avançar rápido, é entender de verdade antes de seguir.

Este projeto foi estruturado com apoio de IA como suporte ao processo de aprendizado e organização, sempre baseado nas minhas próprias decisões, implementações e compreensão dos conceitos aplicados.

---

## Autor

Murilo Vinicius Alves Melo  
GitHub: github.com/murilo-melodev  
LinkedIn: linkedin.com/in/murilovinicius-devmelo