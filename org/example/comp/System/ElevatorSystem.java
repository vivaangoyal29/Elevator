package org.example.comp.System;

import org.example.comp.Model.Building;
import org.example.comp.Model.Elevator;
import org.example.comp.Model.Floor;
import org.example.comp.Request.ExternalRequest;
import org.example.comp.Strategy.ElevatorAssignmentStrategy;

import java.util.ArrayList;
import java.util.List;

public class ElevatorSystem {
    private List<Elevator> elevators;
    private ElevatorAssignmentStrategy strategy;
    private final Building building;

    public ElevatorSystem(int numElevators, int totalFloors, ElevatorAssignmentStrategy strategy, List<Integer> elevatorCapacities) {
        this.strategy = strategy;
        this.building = new Building(totalFloors);
        elevators = new ArrayList<>();

        for (int i = 0; i < numElevators; i++) {
            elevators.add(new Elevator(i, totalFloors, elevatorCapacities.get(i), this));
        }
    }

    public void setStrategy(ElevatorAssignmentStrategy strategy) {
        this.strategy = strategy;
    }

    public void handleExternalRequest(ExternalRequest request) {
        Elevator selected = strategy.selectElevator(elevators, request);
        System.out.println("Assigning Elevator " + selected.getId() + " to request at floor " + request.getFloor());
        selected.addExternalRequest(request);
    }

    public void step() {
        for (Elevator elevator : elevators) {
            elevator.step();
        }
    }

    public void handleStop(Elevator elevator, int floorNumber) {
        Floor floor = building.getFloor(floorNumber);

        elevator.unload(100);

        int remainingCapacity = elevator.getRemainingCapacity();
        int loadTaken = floor.getLoad(remainingCapacity);

        elevator.addLoad(loadTaken);
    }

    public List<Elevator> getElevators() {
        return elevators;
    }
    public Building getBuilding() {
        return building;
    }
}
