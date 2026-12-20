# Circle Game (Java)

A Java implementation of the **Circle Game** simulation built using a custom **Circular Doubly Linked List** data structure, enabling **$O(1)$** constant-time element deletion.

## Features

- **Circular Doubly Linked List:** Custom bidirectional node structure linking the tail directly back to the head.
- **Constant-Time Deletion:** Removes a referenced node from the circle in $O(1)$ time by updating adjacent pointers.
- **Elimination Simulation:** Traverses the circle seamlessly in either direction to simulate step-by-step elimination until a winner remains.

## Time Complexity

| Operation | Time Complexity |
| :--- | :--- |
| Node Insertion | $O(1)$ |
| Node Deletion (with reference) | $O(1)$ |
| Traversal (per step) | $O(1)$ |

## Built With

- **Java** (JDK)
- **Apache NetBeans IDE**

## How to Run

1. Clone this repository: `git clone https://github.com/HavvanurAltuntas/circle-game-java.git`
2. Open **Apache NetBeans IDE**.
3. Go to **File > Open Project...** and select the cloned `circle-game-java` folder.
4. Run the main class inside the `src` folder to start the simulation.
