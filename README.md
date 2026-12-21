<h1 align="center">Padrões de Projeto em Java</h1>

<p align="center">Padrões aplicados a cenários práticos, com testes automatizados e diagramas UML</p>

<div align="center">

![Java 21](https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white) ![JUnit 5](https://img.shields.io/badge/JUnit_5-25A162?style=for-the-badge&logo=junit5&logoColor=white)

</div>

## 🏗️ Criacionais

| Padrão | Cenário | Diagrama |
|---|---|---|
| **[Singleton](./singleton)** | Configuração única do sistema (idioma e tema) | [Ver UML](./singleton/Captura%20de%20tela%202026-09-09%20190342.png) |
| **[Factory Method](./factorymethod)** | Criação de serviços: inscrição, rematrícula, transferência e cancelamento | [Ver UML](./factorymethod/image.png) |
| **[Abstract Factory](./abstractfactory)** | Boletim e certificado para cursos técnicos e superiores | [Ver UML](./abstractfactory/abstractfactory.png) |

## 🧩 Estruturais

| Padrão | Cenário | Diagrama |
|---|---|---|
| **[Bridge](./bridge)** | Pedidos comuns e expressos com diferentes formas de pagamento | [Ver UML](./bridge/bridge.png) |
| **[Composite](./Composite)** | Gerenciador de arquivos e pastas | [Ver UML](./Composite/DiagramaUMLdoComposite.png) |
| **[Decorator](./decorator)** | Plano básico com recursos adicionais | [Ver UML](./decorator/decorator.png) |
| **[Facade](./facade)** | Aprovação de pedido consultando estoque, pagamento e entrega | [Ver UML](./facade/DiagramaUMLdoFacade.png) |
| **[Flyweight](./flyweight)** | Departamentos compartilhados entre funcionários | [Ver UML](./flyweight/DiagramaUMLFlyweight.png) |

## 🔄 Comportamentais

| Padrão | Cenário | Diagrama |
|---|---|---|
| **[Chain of Responsibility](./ChainofResponsability)** | Solicitações encaminhadas entre níveis de atendimento | [Ver UML](./ChainofResponsability/DiagramaUMLdoPadr%C3%A3oChainofResponsibility.png) |
| **[Iterator](./iterator)** | Relatório dos livros de uma biblioteca | [Ver UML](./iterator/Diagrama%20UML%20do%20Padr%C3%A3o%20Iterator.png) |
| **[Mediator](./mediator)** | Central de atendimento entre clientes e suporte | [Ver UML](./mediator/Diagrama%20UML%20Mediador%20para%20Suporte.png) |
| **[Observer](./Observer)** | Canal que notifica os assinantes | [Ver UML](./Observer/Observer.png) |
| **[State](./state)** | Ciclo de vida de um pedido | [Ver UML](./state/padraostate.png) |
| **[Strategy](./strategy)** | Cálculo de diferentes tipos de frete | [Ver UML](./strategy/Diagrama%20UML%20do%20Padr%C3%A3o%20Strategy%20para%20Fretes.png) |
| **[Template Method](./templatemethod)** | Verificação de qualidade de produtos | [Ver UML](./templatemethod/Diagrama%20UML%20do%20M%C3%A9todo%20Template%20para%20Produtos.png) |
| **[Visitor](./visitor)** | Operações sobre carros, motos e caminhões | [Ver UML](./visitor/DiagramaUMLdoVisitor.png) |

## 🔗 Combinando padrões

[**unificarpadroes**](./unificarpadroes) reúne Factory Method, Abstract Factory e Singleton em um único projeto.

## ▶️ Como rodar os testes

Cada pasta é um projeto Maven independente:

```bash
cd strategy
mvn test
```
