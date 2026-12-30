# Cadastro de Pets e Vacinas em Java

Aplicacao de terminal em Java para cadastrar pets, registrar vacinas e acompanhar quais doses estao vencidas ou vencendo nos proximos 30 dias.

Projeto de estudo criado por Ivan Fernandes, estudante de Analise e Desenvolvimento de Sistemas na Uninter e formando em Medicina Veterinaria pelo Unipe. A ideia foi unir programacao orientada a objetos com um problema real da rotina veterinaria: nao perder o prazo de reforco vacinal.

## Funcionalidades

- Cadastrar pet com nome, especie, raca, idade e tutor.
- Cadastrar vacinas com data de aplicacao e data da proxima dose.
- Listar todos os pets cadastrados.
- Buscar pet pelo nome ou por parte do nome.
- Listar vacinas vencidas ou vencendo em ate 30 dias.
- Carregar pets de exemplo para testar rapidamente.
- Validar numeros, datas no formato `dd/MM/yyyy` e proxima dose anterior a aplicacao.

## Conceitos praticados

- Programacao orientada a objetos: classes `Pet`, `Vacina` e `Main`.
- Encapsulamento com atributos privados e metodos de acesso.
- Colecoes com `ArrayList` e `List`.
- Datas com `LocalDate`, `DateTimeFormatter` e `ChronoUnit`.
- Estruturas de repeticao e decisao, incluindo `switch` moderno do Java.
- Tratamento de erros de entrada do usuario.

## Como executar

Requer Java 17 ou superior.

```bash
javac src/*.java
java -cp src Main
```

No menu, escolha a opcao `6` para carregar os pets de exemplo e depois a opcao `5` para ver o alerta de vacinas vencidas ou vencendo.

## Exemplo de uso

```text
Cadastro de Pets e Vacinas
1 - Cadastrar pet
2 - Cadastrar vacina de um pet
3 - Listar pets
4 - Buscar pet pelo nome
5 - Vacinas vencidas ou vencendo em 30 dias
6 - Carregar pets de exemplo
0 - Sair
Escolha uma opcao: 6
Pets de exemplo carregados: Thor e Mel.
```

## Proximos passos

- Salvar os dados em arquivo ou banco de dados.
- Criar testes automatizados para as regras de vencimento.
- Evoluir para uma API com Spring Boot e uma interface web.
- Enviar lembretes de vacina para o tutor.
