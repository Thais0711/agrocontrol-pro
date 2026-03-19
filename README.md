# AgroControl Pro

Sistema profissional de gestão agrícola desenvolvido em Java com interface gráfica Swing, dashboard moderno, gráficos e indicadores de rentabilidade por hectare.

## Visão geral

O AgroControl Pro foi criado para ajudar no controle de produções agrícolas, permitindo acompanhar safra, cultura, área plantada, produção, custos, receita, lucro, margem e indicadores por hectare de forma visual e organizada.

## Funcionalidades

- Cadastro de produções agrícolas
- Edição e remoção de registros
- Controle por safra
- Busca por cultura ou safra
- Dashboard com indicadores em tempo real
- Gráfico de produção por cultura
- Gráfico de lucro por cultura
- Cálculo automático de:
  - receita total
  - lucro total
  - margem média
  - produtividade por hectare
  - custo por hectare
  - lucro por hectare
- Salvamento em arquivo `.txt`
- Carregamento automático dos dados ao abrir o sistema

## Tecnologias utilizadas

- Java
- Java Swing
- Programação Orientada a Objetos
- Manipulação de arquivos com `FileReader` e `FileWriter`
- Dashboard desktop com gráficos customizados

## Estrutura do projeto

```text
sistema-agricola-java/
├── Producao.java
├── SistemaAgricola.java
├── PainelAgricola.java
├── MainAgricola.java
└── producoes.txt