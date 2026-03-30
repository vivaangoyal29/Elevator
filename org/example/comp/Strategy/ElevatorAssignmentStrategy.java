package org.example.comp.Strategy;

import org.example.comp.Model.Elevator;
import org.example.comp.Request.ExternalRequest;

import java.util.List;

public interface ElevatorAssignmentStrategy {
    Elevator selectElevator(List<Elevator> elevators, ExternalRequest request);
}
