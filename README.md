# Autonomous Vehicle System Design

A Simple Java application modeling a hierarchical class structure for managing autonomous vehicles across three manufacturers: Tesla, Toyota, and GM.

## Class Structure

- **AutonomousVehicle** — Parent class managing shared attributes (autonomy level, make, model, color) and compass-based directional navigation (N, E, S, W).
- **Tesla** — Extends AutonomousVehicle. Implements Tesla-specific Autopilot network attribute.
- **Toyota** — Extends AutonomousVehicle. Implements Lyft service detection using date/time logic to determine weekend status.
- **GM** — Extends AutonomousVehicle. Implements vehicle type validation limited to "pod", "robotaxi", and "car".

## Features

- Directional navigation system handling left/right turns with compass state management
- Manufacturer-specific attributes and validation logic
- Inheritance and polymorphism across vehicle types
- Input validation for vehicle type assignments (GM)

## Complexity

- **Time:** O(n) — linear operations on input, no nested loops
- **Space:** O(n) — arrays scale linearly with input size

## Built With

- Java
- OOP principles: inheritance, polymorphism, encapsulation

## StriDE Program

Built as part of the StriDE Program (Cohort 7) at Amazon.
