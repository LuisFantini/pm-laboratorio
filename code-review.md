# Comentários de Code Review

## Customer.java
1. **SRP violado:** A classe mistura dados do cliente com lógica de leitura/escrita de arquivo.  
   ➤ Sugestão: mover essas operações para um `CustomerRepository`.  
2. **Fechamento de recursos:** Use `try-with-resources` em vez de fechar o `BufferedWriter` manualmente.  
3. **Acoplamento de entrada e persistência:** O método `readCustomerAndSaveInFile()` mistura leitura de dados e gravação.  
   ➤ Separe essas responsabilidades.  
4. **Falta de validação:** Campos como CPF e e-mail não são validados.  
   ➤ Adicione verificações no construtor ou em um método `validate()`.  
5. **Formatação do `toString`:** Use `String.join()` ou `String.format()` para gerar a string em vez de concatenar com `+`.

---

## Equipment.java
6. **SRP violado:** A classe trata tanto dos dados quanto da persistência em arquivo.  
   ➤ Crie uma classe separada (`EquipmentRepository`) para lidar com I/O.  
7. **Fechamento manual:** Substitua o `br.close()` por `try-with-resources` para evitar vazamento de recursos.  
8. **Scanner mal gerenciado:** O método `readEquipmentAndSaveInFile()` chama `scanner.nextLine()` antes de cada leitura, o que pode causar problemas de buffer.  
9. **Validação ausente:** Falta validação para valores negativos em `rentUnitValue` e campos vazios.  
10. **Formatação manual:** O `toString()` usa concatenação simples.  
    ➤ Prefira `String.join(";", ...)` para mais legibilidade e manutenção.

---

## Main.java
11. **Responsabilidade excessiva:** A classe `Main` concentra lógica de negócio, persistência e interface com o usuário.  
    ➤ Sugestão: dividir em camadas (ex: `Service`, `Repository`, `View`).  
12. **Uso repetido de Scanner:** Cada método cria e manipula `Scanner` manualmente.  
    ➤ Considere centralizar a leitura em uma classe utilitária.  
13. **Tratamento de datas:** O uso direto de `Calendar` e `String.split()` é frágil.  
    ➤ Prefira `LocalDate` e `DateTimeFormatter` (Java 8+) para parsing mais seguro.  
14. **Ausência de tratamento de erros:** Nenhum método captura exceções de I/O ou parsing.  
    ➤ Adicione `try/catch` e mensagens claras ao usuário.  
15. **Método grande (`main`):** O método `main` está muito extenso e faz várias tarefas.  
    ➤ Extraia métodos como `processMenuOption()` para melhorar legibilidade e manutenção.

---

## Rental.java
16. **SRP violado:** A classe `Rental` mistura lógica de negócio e persistência em arquivo.  
    ➤ Sugestão: mover `writeRentalInFile()` e `readRentalAndSaveInFile()` para um `RentalRepository`.  
17. **Manipulação de datas:** O uso de `Calendar` é obsoleto.  
    ➤ Prefira `LocalDate` e `DateTimeFormatter` (Java 8+) para simplificar cálculos e formatação.  
18. **Cálculo de dias:** O método `getTotalValue()` soma `+2` dias sem explicação.  
    ➤ Isso pode gerar erros lógicos — revise a fórmula.  
19. **Tratamento de entrada:** A leitura com `Scanner` dentro da classe acopla UI e modelo.  
    ➤ Delegue isso a uma camada de interface.  
20. **Formatação no `toString()`:** O método monta a data manualmente.  
    ➤ Use `DateFormat` ou `LocalDate.format()` para manter consistência e evitar erros de mês (pois `Calendar` é zero-based).
