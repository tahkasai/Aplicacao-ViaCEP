# Aplicação Consulta CEP ViaCEP

Esta aplicação Java realiza consultas de endereços utilizando a API pública do ViaCEP. O objetivo é permitir que o usuário informe um CEP e obtenha os dados completos do endereço correspondente, como rua, bairro, cidade e estado.

## Funcionalidades
- Consulta de endereço a partir de um CEP informado pelo usuário
- Exibição dos dados completos do endereço
- Estrutura modular com separação em camadas (Client, Model, Record, Service)

## Estrutura do Projeto

```
src/
	Main.java                # Classe principal para execução da aplicação
	Client/ClientCep.java    # Responsável pela comunicação com a API ViaCEP
	Model/Endereco.java      # Modelo de dados para o endereço
	Model/ListarEndereco.java# Utilitário para listar endereços
	Record/RecordCep.java    # Record para mapear resposta do ViaCEP
	Service/ServiceCep.java  # Lógica de serviço para consulta de CEP
Docs/ConsultaCEP.json      # Exemplo de resposta da API
```

## Como funciona
1. O usuário informa um CEP.
2. A aplicação faz uma requisição à API ViaCEP.
3. Os dados retornados são convertidos em objetos Java e exibidos ao usuário.

## Como executar
1. Compile o projeto:
	 - Navegue até a pasta `src` e compile os arquivos `.java`.
2. Execute a classe `Main`.

## Dependências
- Java 11 ou superior
- Biblioteca Gson para manipulação de JSON

## Exemplo de uso

```
Informe o CEP: 01001-000
Logradouro: Praça da Sé
Bairro: Sé
Cidade: São Paulo
Estado: SP
```


