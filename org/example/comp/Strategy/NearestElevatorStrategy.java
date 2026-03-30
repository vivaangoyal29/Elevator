package org.example.comp.Strategy;

import org.example.comp.Model.Elevator;
import org.example.comp.Request.ExternalRequest;

import java.util.List;

public class NearestElevatorStrategy implements  ElevatorAssignmentStrategy {
    @Override
    public Elevator selectElevator(List<Elevator> elevators, ExternalRequest request) {
        Elevator best = null;
        int minDistance = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            int distance = Math.abs(elevator.getCurrentFloor() - request.getFloor());

            if (elevator.isIdle()) {
                return elevator;
            }

            if (distance < minDistance) {
                minDistance = distance;
                best = elevator;
            }
        }
        return best;
    }
}
