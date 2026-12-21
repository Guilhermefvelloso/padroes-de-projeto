# Padrões de Projeto em Java

Exemplos práticos de padrões de projeto, cada um aplicado a um cenário e acompanhado de testes com JUnit e diagramas UML.

## Criacionais

| Padrão | Cenário |
|---|---|
| [Singleton](./singleton) | Configuração única do sistema (idioma e tema) |
| [Factory Method](./factorymethod) | Criação de serviços: inscrição, rematrícula, transferência e cancelamento |
| [Abstract Factory](./abstractfactory) | Boletim e certificado para cursos técnicos e superiores |

## Estruturais

| Padrão | Cenário |
|---|---|
| [Bridge](./bridge) | Pedidos comuns e expressos com diferentes formas de pagamento |
| [Composite](./Composite) | Gerenciador de arquivos e pastas |
| [Decorator](./decorator) | Plano básico com recursos adicionais |
| [Facade](./facade) | Aprovação de pedido consultando estoque, pagamento e entrega |
| [Flyweight](./flyweight) | Departamentos compartilhados entre funcionários |

## Comportamentais

| Padrão | Cenário |
|---|---|
| [Chain of Responsibility](./ChainofResponsability) | Solicitações encaminhadas entre níveis de atendimento |
| [Iterator](./iterator) | Relatório dos livros de uma biblioteca |
| [Mediator](./mediator) | Central de atendimento entre clientes e suporte |
| [Observer](./Observer) | Canal que notifica os assinantes |
| [State](./state) | Ciclo de vida de um pedido |
| [Strategy](./strategy) | Cálculo de diferentes tipos de frete |
| [Template Method](./templatemethod) | Verificação de qualidade de produtos |
| [Visitor](./visitor) | Operações sobre carros, motos e caminhões |

## Combinando padrões

[unificarpadroes](./unificarpadroes) reúne Factory Method, Abstract Factory e Singleton em um único projeto.

## Como rodar os testes

Cada pasta é um projeto Maven independente (Java 21):

```bash
cd strategy
mvn test
```
