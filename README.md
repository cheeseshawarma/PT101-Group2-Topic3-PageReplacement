# PT 101 Final Project — Topic 3: Page Replacement Simulator

A Java Swing desktop application built by *Group 2* that simulates and compares *FIFO (First-In, First-Out)*, *LRU (Least Recently Used)*, and *Optimal* page replacement algorithms with step-by-step frame traces and hit/fault analytics.

---

## Group 2 Members & Task Distribution
* *De Torres, Zedrick M.* — Presentation slides (5–10 min demo), oral defense prep, and Google Spreadsheet contribution tracking.
* *Marquez, Hailey M.* — Manual trace verification, 3 test cases, and UI screenshots (TESTING.md and screenshots/).
* *Tabujara, Glenn B.* — User guide, compilation instructions, references, and disclosures (README.md).
* *Umali, Valerie A.* — Source code inline comments, header citations, and edge-case testing, and bug fix in Models.java (input validation for comma-only reference strings).
* *Garcia, Christine T.* — Full-system development, system architecture, input validation (Models.java), FIFO/LRU/Optimal algorithm implementation (FifoLru.java, Optimal.java), Java Swing GUI (MainApp.java), documentation, and test verification (README.md, TESTING.md).

---

## How to Compile and Run

### Prerequisites
* *Java Development Kit (JDK) 8 or higher* installed and added to your system PATH.

### Option A: Using Terminal / Command Prompt
1. Clone or download this repository and open a terminal inside the project folder.
2. Compile all Java source files:
   
   javac *.java
   
3. Launch the application:
   
   java MainApp
   

### Option B: Using an IDE (IntelliJ IDEA, Eclipse, NetBeans, or VS Code)
1. Open the project folder in your IDE.
2. Locate MainApp.java and run its main(String[] args) method.

---

## Input Guide & Validation Rules
1. *Page-Reference String:* Enter non-negative integers separated by spaces or commas (e.g., 7 0 1 2 0 3 0 4 2 3 0 3 2 or 7, 0, 1, 2, 0).
2. *Number of Frames:* Enter or select an integer from *1 to 15*.
3. *Quick Presets:* Click *Sample 1*, *Sample 2*, or *Sample 3* in the top toolbar to automatically load standard textbook reference strings.
4. *Error Handling:* Empty inputs, negative numbers, non-numeric characters, or out-of-range frame counts will display a clear error prompt without crashing the application.

---

## Output & UI Guide
* **Algorithm Tabs (FIFO, LRU, Optimal):**
  * *KPI Cards:* Displays total *Page Faults*, total *Page Hits*, *Fault Rate (%)*, and *Hit Rate (%)*.
  * *Step-by-Step Trace Table:* Shows each page reference step (Step 1 to Step N), the exact contents of every frame (Frame 1 to Frame K, with - indicating an empty slot), and whether the step resulted in a *FAULT* (red) or *HIT* (green).
  * *Final Frame State:* Displays the exact pages remaining in memory at the end of the simulation.
* *Comparison Tab:* Displays a side-by-side summary table comparing all three algorithms on the same input and highlights the *Best Algorithm (Fewest Faults)*.

---

## References
* Silberschatz, A., Galvin, P. B., & Gagne, G. (2018). Operating System Concepts (10th ed.). Wiley. (Chapter 10: Virtual Memory — Page Replacement Algorithms).
* Oracle Java Platform Standard Edition Documentation (javax.swing and java.awt).

---

## Mandatory Disclosures
* *External Tools / AI Assistance:* AI tools (Google Gemini) were used to assist with parts of the code implementation, review rubric compliance, verify manual test case outputs, and structure documentation. All code, algorithm logic, and outputs were thoroughly reviewed, tested, and verified by Group 2.
