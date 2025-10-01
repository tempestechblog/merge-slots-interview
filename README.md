# 🗓️ Calendar Scheduler in Kotlin

This project implements a **simple calendar scheduling system** in **Kotlin**.  
It processes a list of visits, groups them by **agent** and **date**, and merges overlapping or continuous time slots into consolidated calendar items — while still keeping track of the original visits.

This code was originally proposed as part of a **technical interview challenge**:

> **Challenge:**  
> Given a list of visits, the application should group them by agents and dates, and merge events that share or overlap the same slot.
>
> **Example**:  
> If we have the events `[1,2]`, `[1,3]`, `[3,4]`, and `[6,7]`, the result should be a single event `[1,4]` and another `[6,7]`, storing the original visits inside.

---

## 📌 Features

- Representation of **visits** (`Visit`) containing:
    - Unique identifier (`id`)
    - Agent responsible (`agentId`)
    - Visit date (`date`)
    - Time slot (`VisitTime`)
- Conversion of visits into a **temporary calendar structure** (`TempCalendarItem`) with fixed slots (`MAX_SLOT`).
- Grouping of visits by **agent and date** (`CalendarKey`).
- **Merging algorithm** that consolidates overlapping or adjacent visits into continuous time ranges.
- Output of a **final structured calendar** (`Calendar`) for each agent per date.
- Prints results to the console in a human-readable format.

---

## 🗂 Data Structures

- **Visit** → Represents a single scheduled visit.
- **VisitTime** → Defines the start and end slots for a visit.
- **TempCalendarItem** → Intermediate structure storing visits per time slot.
- **Calendar** → Final merged calendar for an agent on a given date.
- **CalendarItem** → Consolidated time slot containing merged visits.
- **CalendarKey** → Key for grouping visits (`agentId + date`).

---

## 🔄 Workflow

1. **Generate Visits**:  
   A sample list of visits is created with overlapping and non-overlapping slots (`generateVisits`).

2. **Transform to Temporary Calendar**:
    - Visits are converted into a temporary slot-based structure (`visits2TempCalendar`).
    - Each slot can contain multiple visits.

3. **Merge Overlapping Slots**:
    - Slots are merged if visits overlap or are contiguous (`mergeCalendar` + `findEndIndex`).
    - Original visits are preserved inside the merged slot.

4. **Build Final Calendar**:
    - A consolidated calendar (`Calendar`) is created for each agent and date.
    - Each `CalendarItem` represents a merged time slot with the associated visits.

5. **Print Results**:
    - The final structure is printed to the console.

---

## ▶️ Example Output

```text
Calendar for agent1 on 2025-09-30
  1-5: [001, 002]
  6-8: [003]
Calendar for agent2 on 2025-09-30
  1-4: [004]
Calendar for agent1 on 2025-10-01
  1-3: [005]
```

---

## 🛠️ How to Run

### 1. Using Kotlin CLI
Make sure you have **Kotlin** installed, then run:

```bash
kotlinc Main.kt -include-runtime -d calendar.jar
java -jar calendar.jar
```

### 2. Using IntelliJ IDEA
1. Create a new Kotlin project.
2. Add the code into a file named Main.kt.
3. Run the main method directly from the IDE (green play button).