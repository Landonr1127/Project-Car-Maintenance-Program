# Project-Car-Maintenance-Program

This program will store data about your specific project car so you can easily access data like torque specs, fluid capacities, maintenance times, and custom user sections.

## The Problem

The problem I want to solve (as a car enthusiast) is keeping track of a project car instead of storing things in a bunch of random notes in my phones notes app.

## How It Works

<img width="847" height="1042" alt="Project Car Program drawio" src="https://github.com/user-attachments/assets/23358f92-cdde-46d3-933e-7dc378115432" />

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing (`javax.swing`), AWT (`java.awt`), Java I/O (`java.io`), Java Utilities (`java.util.ArrayList`)
- **External Tools:** Git, GitHub, Notepad
- **Data Storage:** Local CSV file (`car_data.csv`)

## Setup

### Prerequisites
- **Java Development Kit (JDK 11 or newer):** Required to compile and run the Java Swing application (`javac` and `java` must be available in your terminal).
- **Git:** Required to clone the repository from GitHub.

### Installation and Running
1. Clone the repository and open the project folder
   ```bash
   git clone https://github.com/Landonr1127/Project-Car-Maintenance-Program
   cd Project-Car-Maintenance-Program
   ```

2. Compile the Java File:
```bash
javac -d bin src/Main.java
```

3. Run the program:
```bash
java -cp bin Main
```

### Example Run (Input & Output)
1. Run the program and click **Add New Data** on the Main Menu.
2. **Input:**
   - **Choose Section:** `Torque Specs`
   - **Item Name:** `Oil Drain Plug`
   - **Spec / Value:** `30 ft-lbs`
   - **Notes (Optional):** `Replace Crush Washer`
3. Click **Add Data to CSV** to save the entry to `car_data.csv`.
4. Click **Back to Main Menu** -> **View Previous Data**, choose `Torque Specs`, and click **Pull Data**.
5. **Output:**
   ```text
   === Torque Specs ===

   - Oil Drain Plug: 30 ft-lbs (Replace crush washer)
   ```

## Roadmap

<img width="670" height="703" alt="Screenshot 2026-10-31 185441" src="https://github.com/user-attachments/assets/52fe89b8-d7c1-4974-806e-c1e5c1e87716" />

- [x] Set up GitHub repository, folder structure, and Git workflow
- [x] Design system flowchart for Main Menu, View Data, and Add Data paths
- [x] Build CSV file reading and writing logic (`car_data.csv`)
- [x] Build Java Swing GUI with `CardLayout` navigation and action buttons
- [x] Link dropdown menus to filter saved CSV data by section
- [x] Support user-created custom sections that automatically appear in the View dropdown
- [x] Add mileage countdown math to calculate miles remaining until next maintenance
- [ ] Add ability to edit or delete individual entries directly from the interface

## Demo

- [Video WalkThrough](https://youtu.be/3J_70zKivK0)

## Author

Landon Rivera, https://github.com/Landonr1127
