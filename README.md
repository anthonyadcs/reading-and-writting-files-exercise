# 📄 Exercício de Leitura e Escrita de Arquivos CSV (Java)

> ⚠️ **Importante:**  
> Esta é **a minha resolução** do exercício do curso de Java do **Nélio Alves**.  
> Ela pode **não refletir exatamente** a solução apresentada pelo professor, pois foi mantida como **registro do meu aprendizado e da forma como cheguei ao resultado proposto**.

---

## 📌 Sobre o exercício

Este projeto tem como objetivo praticar a **manipulação de arquivos em Java**, por meio da leitura de um arquivo CSV contendo dados de produtos e da geração de um novo arquivo com informações processadas.

O foco principal do exercício é compreender o **fluxo completo de leitura, processamento e escrita de dados em arquivos**.

---

## 🧠 Conceitos trabalhados

- Leitura de arquivos com `BufferedReader`
- Escrita de arquivos com `BufferedWriter`
- Manipulação de arquivos CSV
- Processamento de dados linha a linha
- Conversão de tipos (`String` → `double` / `int`)
- Uso de `try-with-resources`
- Coleções (`List`, `ArrayList`)

---

## ⚙️ Funcionamento da aplicação

A aplicação executa os seguintes passos:

1. Lê um arquivo CSV de entrada contendo:
    - Nome do produto
    - Preço unitário
    - Quantidade
2. Processa cada linha do arquivo:
    - Calcula o valor total (`preço × quantidade`)
    - Formata o valor com duas casas decimais
3. Gera um novo arquivo CSV de saída contendo:
    - Nome do produto
    - Valor total calculado
