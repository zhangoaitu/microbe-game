# Petri Lab: Grow Your First Colony

## 1. Program description

This project simulates a colony of microbes inside a Petri dish.
Each microbe has a name, species, energy, size and generation.
Microbes can eat, lose energy, divide and die.
The Petri dish stores microbes in an array and simulates time using ticks.

## 2. How to compile and run

Requirements: Java 17 or newer.

Compile the project:

    javac -d out src/*.java

Run the simulation:

    java -cp out Main

Run tests:

    java -cp out PetriTests

## 3. Screenshots

### Main program

![Main output](docs/screenshots/main-1.png)

![Main output continued](docs/screenshots/main-2.png)

### Tests

![Test results](docs/screenshots/tests-1.png)

![Test results continued](docs/screenshots/tests-2.png)

### UML Class Diagram

![UML Diagram](docs/screenshots/classes.png)

## 4. Questions

### Why are there no setters for species, energy and generation?

Species does not change after a microbe is created.
Energy changes through eating, metabolism and division.
Generation changes when a microbe divides.
Setters would allow uncontrolled changes to these values.

### Why does tick() save the count before processing?

The saved count ensures that daughter microbes do not live or divide
during the same tick in which they were created.

### One bug and how it was fixed

An energy value could exceed 100 when food was added.
This was fixed by checking the available energy before adding food.

## 5. AI usage

ChatGPT was used to help understand the assignment, prepare an initial
implementation and explain Java concepts. AI-generated code was used
in the Microbe, PetriDish, Main and PetriTests classes. The student
must review, test and understand the implementation.