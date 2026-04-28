# Multi-Elevator Control System

A high-concurrency, strategy-based Java implementation of an Elevator Control System. This project simulates real-world elevator dynamics, including load management, multi-threaded execution, and intelligent request dispatching.

## System Architecture

The system is designed around a central `ElevatorSystem` that manages a fleet of elevators, a building's floors, and a swappable assignment strategy.

### UML Design Diagram

```mermaid
classDiagram
    class ElevatorSystem {
        -List~Elevator~ elevators
        -ElevatorAssignmentStrategy strategy
        -Building building
        +handleExternalRequest(ExternalRequest)
        +handleStop(Elevator, int)
        +step()
    }

    class Elevator {
        -int currentFloor
        -int currentLoad
        -ElevatorState state
        -Direction direction
        -PriorityQueue~Integer~ UpQueue
        -PriorityQueue~Integer~ DownQueue
        +addInternalRequest(InternalRequest)
        +addExternalRequest(ExternalRequest)
        +step()
    }

    class ElevatorAssignmentStrategy {
        <<interface>>
        +selectElevator(List~Elevator~, ExternalRequest) Elevator
    }
    class NearestElevatorStrategy
    ElevatorAssignmentStrategy <|.. NearestElevatorStrategy

    class Request {
        <<abstract>>
        #int floor
    }
    class ExternalRequest
    class InternalRequest
    Request <|-- ExternalRequest
    Request <|-- InternalRequest

    class Building {
        -List~Floor~ floors
        +getFloor(int) Floor
    }

    class Floor {
        -int floorNumber
        -int waitingLoad
        +getLoad(int allowedCapacity) int
    }

    ElevatorSystem o-- Elevator : manages
    ElevatorSystem o-- Building : has-a
    ElevatorSystem --> ElevatorAssignmentStrategy : uses
    Elevator ..> ElevatorState : state
    Elevator ..> Direction : direction
    Building o-- Floor : contains
