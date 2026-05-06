# Data Structures in Java: MyList & MyLinkedList

Este repositório contém uma implementação educacional de uma **Lista Encadeada (Linked List)** em Java, demonstrando o uso de interfaces, generics e manipulação de nós.

## 📋 Estrutura do Projeto

O projeto está organizado no pacote `dev.Jeferson.datastructures.list` e é composto por dois arquivos principais:

* **`MyList<T>`**: Uma interface genérica que define o contrato para qualquer tipo de lista.
* **`MyLinkedList<T>`**: Uma implementação concreta de uma lista encadeada simples (*Singly Linked List*).

---

## 🛠️ Detalhes dos Componentes

### 1. Interface `MyList<T>`
Define as operações essenciais de uma lista. Ela é genérica, permitindo armazenar qualquer tipo de objeto.

* **Inserção:** `addFirst`, `addLast`, `insertAt`, `addSorted`.
* **Remoção:** `removeFirst`, `removeLast`, `removeAt`, `remove`, `clear`.
* **Busca/Acesso:** `find`, `get`, `set`.
* **Informação:** `size`.

### 2. Classe `MyLinkedList<T>`
Implementa a interface `MyList`. Internamente, utiliza uma estrutura de **Nós (Node)** para gerenciar os dados.

**Atributos principais:**
* `head`: Referência para o primeiro elemento.
* `tail`: Referência para o último elemento (otimiza inserções no fim).
* `size`: Contador interno para manter a complexidade de $O(1)$ na consulta de tamanho.

---

## 🚀 Como Utilizar

Para utilizar esta implementação em seu projeto, você deve instanciar a classe `MyLinkedList` referenciando a interface:

```java
import dev.Jeferson.datastructures.list.MyList;
import dev.Jeferson.datastructures.list.MyLinkedList;

public class Main {
    public static void main(String[] args) {
        // Instanciando a lista
        MyList<String> nomes = new MyLinkedList<>();
        
        // Exemplo de uso
        System.out.println("Tamanho atual: " + nomes.size());
    }
}
