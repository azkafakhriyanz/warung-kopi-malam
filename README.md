<div align="center">

# ☕ Warung Kopi Malam
### *Interactive Barista & Data Structures Simulation Game*

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java_Swing-2563EB?style=for-the-badge)
![NetBeans](https://img.shields.io/badge/IDE-Apache_NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![Course](https://img.shields.io/badge/Course-Algorithms_%26_Data_Structures-0F172A?style=for-the-badge)

*A desktop simulation game built with Java Swing where every gameplay mechanic—from customer queues and drink layering to recipe lookup and supplier routing—is powered by fundamental Data Structures and Algorithms.*

</div>

---

## 📖 Overview

**Warung Kopi Malam** (*Midnight Coffee Stall*) puts the player in the role of a late-night barista tasked with serving five unique customers per shift. Rather than treating data structures as isolated exercises, this project weaves linear and non-linear structures into cohesive, real-time game mechanics with a clean, minimalist white-and-blue interface.

Developed as the **Final Semester Project (UAS)** for the **Algorithms and Data Structures** course at **Politeknik Negeri Madiun**.

---

## 👨‍💻 Development Team

| No. | Name | Student ID (NIM) | Class |
| :-: | :--- | :---: | :-: |
| 1 | **Kevin Ardyan Syah** | `263307046` | 1B |
| 2 | **Rifqi Azka Fakhriyan** | `263307054` | 1B |

* **Study Program:** D3 Information Technology — Department of Engineering, Politeknik Negeri Madiun (2026)
* **Lecturer:** Tri Lestariningsih, S.Kom., M.Kom.

---

## 🧠 Data Structures & Algorithms Implemented

| Data Structure / Algorithm | Class / Implementation | Role in Gameplay |
| :--- | :--- | :--- |
| **Single Linked List** | `MenuSingleList` (`KopiData.java`) | Stores and traverses the specialty drink menu and pricing list sequentially from `head` to `tail`. |
| **Double Linked List** | `UlasanDoubleList` (`KopiData.java`) | Powers bidirectional (`prev` / `next`) customer review navigation in the bottom footer bar. |
| **Queue & Priority Queue** | `LinkedList<Pelanggan>` (`WarungKopiGame.java`) | Manages FIFO customer order flow while prioritizing `[VIP]` customers to the front via `addFirst()`. |
| **Stack (LIFO)** | `Stack<String>` (`WarungKopiGame.java`) | Simulates drink layering inside the cup (`push` up to 4 layers, `pop` to discard the top ingredient). |
| **Hash Table** | `MemberHashTable` (`KopiData.java`) | Validates customer membership codes using modulo hashing and linear probing for bonus points. |
| **Binary Search Tree (BST)** | `ResepBST` (`KopiTreeGraph.java`) | Organizes drink recipes by caffeine percentage; supports **Inorder** (sorted) and **Postorder** (recursive count) traversals. |
| **Weighted Graph** | `KopiTreeGraph` (`KopiTreeGraph.java`) | Models connected ingredient suppliers and travel point costs for restocking inventory. |
| **Recursion** | `insertRec`, `inOrderRec`, `scanWilayahDFS` | Drives BST node insertion, tree traversals, and **Depth-First Search (DFS)** supplier route scanning. |
| **Sorting Algorithms** | `KopiData.sortBahan` & `sortSkorDesc` | **Bubble Sort** orders ingredient racks by volume (`ml`); **Selection Sort** ranks high scores on the leaderboard. |
| **Searching Algorithms** | `KopiData.linearSearch` & `binarySearch` | **Linear Search** looks up ingredients by name; **Binary Search** locates ingredients by exact volume (`ml`). |

---

## ✨ Key Gameplay Features

* **Unique Shift RNG:** Shuffles customer names, roles, and order sequences at the start of every shift without duplicates.
* **Real-Time Inventory Management:** Pouring ingredients deducts from available stock; depleted items require restocking via the Graph-based supplier map.
* **Strategic Hint Quota:** Players can consult the BST Recipe Book up to **2 times per shift** before the hint button locks.
* **Customer Patience System:** Each customer tolerates up to **3 mistakes** before leaving the stall and penalizing shop reputation.
* **Persistent Session Leaderboard:** Tracks completed shift scores and ranks them in descending order using Selection Sort.

---

## 📂 Project Structure

    warung-kopi-malam/
    └── src/
        └── warungkopimalam/
            ├── KopiData.java        # Single & Double Linked Lists, Hash Table, Bubble/Selection Sort, Linear/Binary Search
            ├── KopiTreeGraph.java   # Binary Search Tree (Inorder/Postorder) & Weighted Graph (Recursive DFS)
            ├── KopiUIHelper.java    # Minimalist Java Swing theme, card borders, and dialog styling
            └── WarungKopiGame.java  # Main JFrame window, game loop, VIP Queue, Stack cup visualizer, & event handlers

---

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK) 17** or higher
* **Apache NetBeans** (or any Java IDE such as IntelliJ IDEA / Eclipse)

### Running the Application
1. Clone this repository (replace `<your-username>` with your GitHub username):

       git clone https://github.com/<your-username>/warung-kopi-malam.git

2. Open the project folder in **Apache NetBeans**, or compile and run via terminal:

       javac -d build/classes src/warungkopimalam/*.java
       java -cp build/classes warungkopimalam.WarungKopiGame

3. Run `WarungKopiGame.java` (`Shift + F6` in NetBeans) to launch the game.

---

<div align="center">
<sub>Built with ☕ and Java Swing — Politeknik Negeri Madiun, 2026</sub>
</div>
