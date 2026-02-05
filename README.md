# ABC Logistics - Fleet Simulation System v1.0

## Project Overview
This project is a Java-based simulation engine designed for **ABC Logistics** to optimize fleet management and monitor fuel efficiency. The system models trucks as autonomous agents that navigate a 2D grid, delivering loads while managing gasoline consumption based on distance and cargo weight.

## Technical Architecture
The system is built using **Object-Oriented Programming (OOP)** principles:
- **Encapsulation**: Vehicle states (fuel, location, capacity) are protected within the `Truck` class.
- **Dynamic Physics Model**: Fuel consumption is calculated using the formula:
  `Consumption = Distance * (Base_Rate + (Current_Load * Penalty_Factor))`
- **Decision Support Logic**: Implements "Policy 1" which triggers an automatic refill alert when fuel levels drop below 10 Liters.

## Key Features
- **Multi-Type Fleet**: Supports Light, Medium, and Heavy Duty vehicles.
- **Real-time Monitoring**: Live terminal output of truck coordinates and fuel status.
- **Analytics Reporting**: Generates a final performance report for fleet managers.

## How to Run
1. Ensure you have the **Java Development Kit (JDK)** installed.
2. Clone this repository.
3. Open the folder in **VS Code**.
4. Run `ABCLogistics.java`.

## Academic Context
This project was developed as part of a Logistics Information Systems course to demonstrate the application of **Discrete Event Simulation (DES)** in supply chain optimization.