# Sistema de Palindromos

Este projeto é um sistema simples em Java para verificar se um texto é um palíndromo, desenvolvido com foco em aprendizado de Clean Architecture, separação de responsabilidades e boas práticas de código.

---

## Objetivo

O objetivo deste projeto é praticar:

- Java puro
- Programação orientada a objetos (POO)
- Clean Architecture (em camadas)
- Separação de responsabilidades (SRP)
- Injeção de dependência manual
- Organização de código escalável

---

## Tecnologias

- Java

---

## Conceitos aplicados

- Clean Architecture (adaptada para projeto simples)
- Separação de camadas
- Injeção de dependência manual
- Single Responsibility Principle (SRP)

---

## Arquitetura do Projeto

### Domain
Contém as regras de negócio puras da aplicação.

- `PalindromeValidator` verifica se o texto é um palíndromo
- `TextNormalizer` normaliza o texto (remove espaços e caracteres especiais)

### Application
Responsável por orquestrar a regra de negócio (caso de uso).

- `CheckPalindromeUseCase` coordena normalização e validação

### Presentation
Responsável pela interação com o usuário via terminal.

- `Menu` entrada e saída de dados (CLI)

### Infrastructure
Responsável pela inicialização e montagem do sistema.

- `App` composição das dependências (composition root)

### Main
Ponto de entrada da aplicação

---

## Funcionalidades

- Verificação de palíndromos
- Normalização automática de textos
- Suporte a frases com espaços

---

## Como executar o projeto

1. Clone o repositório:

git clone https://github.com/devluquinhas/palindromo-java.git

2. Abra o projeto no IntelliJ IDEA

3. Execute a classe Main.java

---

## Exemplo de uso

Insira uma palavra/frase para verificar:
a mala nada na lama

Resultado:
A palavra/frase 'a mala nada na lama' é um palíndromo!

---

## Aprendizados com o projeto

Este projeto reforça como separar corretamente:

- regras de negócio (Domain)
- fluxo da aplicação (Application)
- interface com o usuário (Presentation)
- inicialização do sistema (Infrastructure)

---

## Observação

Todo o projeto foi construído com Java puro, com foco em entender profundamente como arquiteturas modernas são organizadas por baixo dos panos.