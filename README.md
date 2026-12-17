<div align="center">
  <img src="assets/hero-blueprint.svg" alt="ProgramingTask Technical Blueprint: Multi-semester Java coursework archive at Politeknik Negeri Malang" width="1200" height="380" />
</div>

Coursework repository for **Mohammad Wisnu** (`264107020193`, Class **TI-1I / No. 20**), **D-IV Teknik Informatika, Politeknik Negeri Malang**. Every lab jobsheet, standalone Java SE source file, and terminal output capture is organized by semester and standardized `weekNN` package directories. Visual standards and palette choices are documented in [`DESIGN.md`](DESIGN.md).

---

## Active Semester Inventory

Only directories currently present in the repository are indexed below. Subsequent semesters will be added as new top-level folders when those terms begin.

| Semester | Directory | Coursework Scope | Modules | Source & Captures | Status | Entry |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: |
| **01** | [`Semester1/`](Semester1/) | **Dasar Pemrograman** (Java SE) | `14` weeks (`week01` to `week16`) | `98` `.java` · `75` `.png` | `Complete` | [Open Semester 1](Semester1/README.md) |
| **02** | [`Semester2/`](Semester2/) | Upcoming Semester 2 Jobsheets | Pending | `0` `.java` · `0` `.png` | `Scheduled` | [Open Semester 2](Semester2/README.md) |

---

## Semester 1 Progression (`week01` to `week16`)

<div align="center">
  <img src="assets/semester1-flow.svg" alt="Semester 1 Curriculum Signal Flow across 5 stages and 14 weekly modules" width="1200" height="320" />
</div>

Semester 1 spans 14 active lab directories across five progressive stages (midterm evaluation weeks 8 and 11 had no separate code directories).

<details>
<summary>Inspect all 14 Semester 1 modules (98 Java files, 75 terminal captures)</summary>

| Week | Stage | Core Topics | `.java` | `.png` | Report |
| :---: | :--- | :--- | :---: | :---: | :---: |
| `week01` | Foundations | `System.out`, console printing, Robot Arm tray-swap trace | `3` | `0` | [Week 01](Semester1/week01/README.md) |
| `week02` | Foundations | Primitive types, `Scanner` I/O, arithmetic models | `6` | `0` | [Week 02](Semester1/week02/README.md) |
| `week03` | Foundations | Type casting, increment/decrement, bitwise XOR, calculators | `7` | `0` | [Week 03](Semester1/week03/README.md) |
| `week04` | Foundations | Sequential practice & quiz drills | `3` | `0` | [Week 04](Semester1/week04/README.md) |
| `week05` | Control Flow | `if`, `if-else`, `else-if`, `switch-case`, ternary operator | `7` | `9` | [Week 05](Semester1/week05/README.md) |
| `week06` | Control Flow | Compound boolean logic (`&&`, `||`, `!`) & nested conditions | `5` | `5` | [Week 06](Semester1/week06/README.md) |
| `week07` | Control Flow | Case studies: tiered coffee POS & PKM award eligibility | `2` | `7` | [Week 07](Semester1/week07/README.md) |
| `week09` | Iteration | `for`, `while`, `do-while`, `break`/`continue`, SIAKAD loop | `7` | `7` | [Week 09](Semester1/week09/README.md) |
| `week10` | Iteration | Nested loops, geometric patterns, multiplication matrix | `9` | `9` | [Week 10](Semester1/week10/README.md) |
| `week12` | Arrays | 1D arrays, linear search, sorting, campus cafe billing | `14` | `15` | [Week 12](Semester1/week12/README.md) |
| `week13` | Arrays | 2D matrices, jagged arrays, cinema seating & SIAKAD grid | `11` | `8` | [Week 13](Semester1/week13/README.md) |
| `week14` | Modularization | Static methods, parameters, return values, varargs | `13` | `6` | [Week 14](Semester1/week14/README.md) |
| `week15` | Modularization | Mixed synthesis combining 1D/2D arrays and static methods | `3` | `4` | [Week 15](Semester1/week15/README.md) |
| `week16` | Modularization | Recursive functions, base cases, stack unwinding | `8` | `5` | [Week 16](Semester1/week16/README.md) |

</details>

---

## Featured Lab Executions

Representative terminal captures recorded directly from `Semester1/` programs. Full module galleries live in [`Semester1/README.md`](Semester1/README.md).

<table>
  <tr>
    <td width="42%" align="center">
      <img src="Semester1/week14/images/T3a.png" alt="Terminal output from LaundrySummaryDynamic20.java showing revenue summary" width="320" height="360" />
    </td>
    <td width="58%" valign="top">
      <h3>Featured Case: Static Method Decomposition (Week 14)</h3>
      <p>
        Source: <a href="Semester1/week14/LaundrySummaryDynamic20.java"><code>LaundrySummaryDynamic20.java</code></a>
      </p>
      <p>
        Splits input parsing, service-tier pricing calculation, and formatted console reporting into separate static methods inside <code>package week14;</code> rather than keeping business logic inside <code>main</code>.
      </p>
      <ul>
        <li><strong>Run locally:</strong> <code>javac -d out week14/*.java &amp;&amp; java -cp out week14.LaundrySummaryDynamic20</code></li>
        <li><strong>Stage weight:</strong> Part of 24 modularization files across Weeks 14 to 16.</li>
      </ul>
    </td>
  </tr>
</table>

<table align="center">
  <tr>
    <td align="center" width="33%">
      <img src="Semester1/week10/images/Assignment2.png" alt="Nested loop multiplication matrix output" width="287" height="177" />
      <br />
      <strong>Week 10: Nested Iteration</strong><br />
      <a href="Semester1/week10/Assignment2.java"><code>Assignment2.java</code></a>
    </td>
    <td align="center" width="33%">
      <img src="Semester1/week12/images/T2.png" alt="Campus cafe menu search and billing terminal output" width="260" height="332" />
      <br />
      <strong>Week 12: 1D Array Search</strong><br />
      <a href="Semester1/week12/Assignment2.java"><code>Assignment2.java</code></a>
    </td>
    <td align="center" width="34%">
      <img src="Semester1/week13/images/P4M.png" alt="SIAKAD 2D score matrix averages" width="300" height="263" />
      <br />
      <strong>Week 13: 2D Score Matrix</strong><br />
      <a href="Semester1/week13/SIAKAD20Modif1.java"><code>SIAKAD20Modif1.java</code></a>
    </td>
  </tr>
</table>

---

## Local Build & Verification

Every Java file in `Semester1/` declares `package weekNN;`. Verified on **2026-12-17** with `javac 26.0.2.1` compiling all **98 `.java` files** to `98` `.class` targets with exit code `0`.

```bash
git clone https://github.com/zenivish/ProgramingTask.git
cd ProgramingTask/Semester1

# Compile and run a single week module (example: Week 16 recursion)
javac -d out week16/*.java
java -cp out week16.Assignment2
```

To compile all 98 Semester 1 programs on **Bash / Git Bash**:

```bash
javac -d out week01/*.java week02/*.java week03/*.java week04/*.java week05/*.java week06/*.java week07/*.java week09/*.java week10/*.java week12/*.java week13/*.java week14/*.java week15/*.java week16/*.java
```

To compile all 98 Semester 1 programs on **Windows PowerShell**:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

---

## Repository Map

```text
ProgramingTask/
├── README.md                  # Multi-semester engineering overview
├── DESIGN.md                  # Blueprint visual specification & rule rationales
├── .gitignore                 # Ignores compiled bytecode (*.class, out/) and IDE state
├── assets/                    # Adaptive light/dark animated SVG schematics
│   ├── hero-blueprint.svg     # Title block & repository signal topology
│   ├── semester1-flow.svg     # 5-stage proportional Semester 1 progression
│   └── colophon-blueprint.svg # Authorization stamp & calibration trace
├── anti-slop/                 # Mode 2 audit log and follow-up verification
├── Semester1/                 # Dasar Pemrograman (14 weeks, 98 .java, 75 .png)
└── Semester2/                 # Scheduled container for Semester 2 coursework
```

<div align="center">
  <img src="assets/colophon-blueprint.svg" alt="ProgramingTask Colophon: Mohammad Wisnu, Politeknik Negeri Malang" width="1200" height="108" />
</div>
