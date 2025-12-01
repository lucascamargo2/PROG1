# Quiosque de Autoatendimento

Projeto final desenvolvido para a disciplina de Programação I da Universidade Feevale (2025), utilizando Java, Programação Orientada a Objetos, UML e JavaFX.

O sistema simula um quiosque digital utilizado em restaurantes e lanchonetes para que clientes possam visualizar produtos, montar pedidos, realizar o pagamento e acompanhar o status do atendimento. O estabelecimento pode registrar pedidos, atribuir números identificadores e atualizar o status do preparo.

---

## Funcionalidades

### Funcionalidades para o cliente

* Visualização dos itens disponíveis no cardápio.
* Adição e remoção de itens no pedido.
* Exibição do carrinho com resumo e valores.
* Confirmação do pagamento.
* Exibição do número do pedido e do resumo final.

### Funcionalidades para o estabelecimento

* Registro automático de atendimentos.
* Atribuição de números únicos para cada pedido.
* Listagem de todos os atendimentos realizados.
* Alteração do status de cada atendimento: Recebido, Em preparo, Pronto, Entregue.

---

## Arquitetura do Sistema

O projeto segue uma organização inspirada no padrão MVC, com separação clara entre Model, View e Controller.

### Model

Contém as classes responsáveis pelos dados e pela lógica de negócio:

* Item (classe abstrata)
* Lanche
* Bebida
* Pedido
* ItemPedido
* Atendimento
* Estabelecimento
* Sessao
* Interface Atualizavel

### View

Contém as telas desenvolvidas com JavaFX:

* TelaInicial.fxml
* TelaItens.fxml
* TelaCarrinho.fxml
* TelaPagamento.fxml
* TelaAtendimentos.fxml
* TelaAlterarStatus.fxml

### Controller

Controladores responsáveis por integrar a camada de visualização com o modelo:

* TelaInicialController
* TelaItensController
* TelaCarrinhoController
* TelaPagamentoController
* TelaAtendimentosController
* TelaAlterarStatusController

---

## Tecnologias Utilizadas

* Java 21
* JavaFX 21
* Maven
* SceneBuilder (opcional)
* UML – Diagrama de Classes

---

## Execução do Projeto

### Pré-requisitos

* Java 21 instalado e configurado
* Maven instalado

### Como executar

No terminal, dentro da pasta do projeto:

```
mvn clean install
mvn javafx:run
```

Ou execute a classe `App.java` pelo ambiente de desenvolvimento.

---

## Fluxo de Teste

1. Abrir o aplicativo.
2. Selecionar a opção "Fazer Pedido".
3. Adicionar e remover itens conforme desejado.
4. Acessar o carrinho para visualizar o resumo do pedido.
5. Finalizar o pagamento e visualizar o número do pedido.
6. Na tela inicial, acessar "Ver Atendimentos".
7. Selecionar um atendimento e alterar seu status.

---

## Estrutura de Pastas

```
src/
 └── main/
     ├── java/br/feevale/
     │     ├── model/
     │     ├── view/
     │     └── App.java
     ├── resources/br/feevale/view/
     │     ├── telas .fxml
     │     └── estilo.css
     └── pom.xml
```

---

## Diagrama UML

O diagrama de classes UML que representa toda a estrutura do sistema acompanha o relatório entregue em PDF e descreve:

* Herança entre Item → Lanche/Bebida
* Interface Atualizavel
* Composição entre Pedido → ItemPedido
* Composição entre Atendimento → Pedido
* Estabelecimento com lista de atendimentos
* Controladores e telas

---

## Limitações e Trabalhos Futuros

* O sistema não possui persistência; os dados são apagados ao encerrar o aplicativo.
* O cardápio é fixo e não pode ser configurado pelo estabelecimento.
* Não há autenticação de funcionários.
* O pagamento é simbólico, sem integração com métodos reais.
* O sistema funciona exclusivamente de forma local e sem atualização automática.

Possíveis melhorias:

* Implementar persistência em arquivo ou banco de dados.
* Criar painel administrativo para configuração do cardápio.
* Integrar métodos reais de pagamento.
* Adicionar atualizações automáticas de status.
* Suporte a múltiplos quiosques conectados ao mesmo servidor.

---

## Autores

Pedro Machado Zanette
Lucas Camargo de Souza
