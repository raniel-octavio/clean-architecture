Clean Architecture

Projeto de microsserviços em Java, estruturado com base nos princípios de Clean Architecture, propostos por Robert C. Martin (Uncle Bob). O objetivo é manter as regras de negócio isoladas de frameworks, banco de dados e detalhes de infraestrutura, permitindo que cada camada evolua de forma independente.

📐 Inspiração: Clean Architecture (Robert C. Martin)

Clean Architecture é um conjunto de princípios de organização de software apresentado por Robert C. Martin no livro Clean Architecture: A Craftsman's Guide to Software Structure and Design (2017). A ideia central é a Regra da Dependência:

Dependências de código-fonte devem apontar apenas para dentro, em direção às políticas de mais alto nível.

Na prática, isso significa organizar o sistema em camadas concêntricas, onde as camadas mais internas (regras de negócio) não sabem nada sobre as camadas externas (frameworks, banco de dados, APIs). Uncle Bob descreve isso classicamente em quatro anéis:

Camada (Uncle Bob)	Responsabilidade
Entities	Regras de negócio mais gerais e estáveis do sistema
Use Cases	Regras de negócio específicas da aplicação, orquestram as entidades
Interface Adapters	Convertem dados entre o formato dos use cases e o formato externo (controllers, gateways, presenters)
Frameworks & Drivers	Detalhes: banco de dados, web framework, UI — tudo que pode ser trocado sem afetar o núcleo

O benefício principal é a independência: é possível trocar o banco de dados, o framework web ou a forma de exposição da API sem tocar nas regras de negócio, além de facilitar testes (as regras de negócio podem ser testadas sem subir servidor, banco ou qualquer infraestrutura).

🏗️ Como esse projeto aplica o conceito

O projeto é dividido em microsserviços independentes, cada um seguindo a mesma lógica de camadas internamente:

Clean Architecture/
├── apiGateway/          → Ponto de entrada único, roteia requisições para os serviços internos
│   └── src/main/java/com/cleanarchitecture/gateway/
│       ├── resource/    → Endpoints REST expostos (equivalente a "controller")
│       ├── config/      → REST clients e configurações de comunicação com outros serviços
│       └── dto/         → Objetos de transferência de dados entre o gateway e o mundo externo
│
├── cliente/             → Microsserviço de domínio, dono das regras de negócio de "Cliente"
│   └── src/main/java/com/cleanarchitecture/cliente/
│       ├── controller/  → Adaptador de entrada (Interface Adapter) — expõe endpoints REST
│       ├── usecase/     → Regras de negócio da aplicação (Use Cases)
│       ├── model/       → Entidades de domínio (Entities)
│       └── repository/  → Adaptador de saída (Interface Adapter) — acesso a dados
│
└── docker-compose.yml   → Orquestra os dois serviços localmente

Regra de dependência aplicada:

controller  →  usecase  →  model
                  ↑
             repository

controller  →  usecase  →  model
                  ↑
             repositor
