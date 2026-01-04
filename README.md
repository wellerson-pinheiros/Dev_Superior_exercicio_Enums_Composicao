# 📦 Order Management System (Java)

Este projeto é um exercício prático em Java com foco em Programação Orientada a Objetos (POO), utilizando conceitos como classes, enumerações, composição, encapsulamento e API de datas do Java 8+ (java.time).

# 🧠 Conceitos aplicados

✔ Classes e objetos

✔ Enum (OrderStatus)

✔ Composição entre classes

✔ Encapsulamento (getters/setters)

✔ Sobrescrita do método toString()

✔ Uso de StringBuilder

✔ API moderna de datas (LocalDate, LocalDateTime)

✔ DateTimeFormatter para entrada e saída de dados
 
# 🏗 Estrutura do projeto

![Order Summary](https://ik.imagekit.io/50n5k5wmb/struct%20project.PNG)

# 🚀 Objetivo do exercício

O objetivo deste exercício é fixar os <strong>conceitos fundamentais de POO em Java</strong>, além de aplicar boas práticas como:

Separação de responsabilidades

Uso correto de enums

Manipulação correta de datas

Modelagem orientada ao domínio

# 🕒 Datas e formatação

O projeto utiliza a API java.time, introduzida no Java 8.

LocalDate → data (ex: nascimento do cliente)

LocalDateTime → data e hora (momento do pedido)

A formatação é feita com DateTimeFormatter apenas na entrada e na saída, mantendo os atributos como objetos de data.

# 📄 Exemplo de saída

```text
ORDER SUMMARY:
Order moment: 20/04/2018 11:25:09
Order status: PROCESSING
Client: Alex Green (15/03/1985) - alex@gmail.com
Order items:
TV, $1000.00, Quantity: 1, Subtotal: $1000.00
Mouse, $40.00, Quantity: 2, Subtotal: $80.00
Total price: $1080.00
```
# 🎯 Conclusão

Este exercício foi fundamental para consolidar os principais conceitos da Programação Orientada a Objetos em Java, como modelagem de classes, uso de enums, composição entre objetos e encapsulamento.

Além disso, possibilitou a aplicação correta da API moderna de datas (java.time), reforçando a separação entre dados do domínio e formatação para entrada e saída, bem como a construção de uma saída organizada utilizando StringBuilder e toString().

O projeto representa uma base sólida para o desenvolvimento de aplicações Java mais robustas e bem estruturadas, seguindo boas práticas e princípios de design orientado a objetos.
