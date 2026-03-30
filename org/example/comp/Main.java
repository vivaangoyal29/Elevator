package org.example.comp;

import org.example.comp.Model.Direction;
import org.example.comp.Request.ExternalRequest;
import org.example.comp.Request.InternalRequest;
import org.example.comp.Strategy.NearestElevatorStrategy;
import org.example.comp.System.ElevatorSystem;

import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ElevatorSystem system = new ElevatorSystem(
                3,
                10,
                new NearestElevatorStrategy(),
                List.of(400, 400, 400)
        );

        system.getBuilding().getFloor(2).addWeight(80);
        system.getBuilding().getFloor(5).addWeight(150);
        system.getBuilding().getFloor(8).addWeight(70);

        system.handleExternalRequest(new ExternalRequest(2, Direction.UP));
        system.handleExternalRequest(new ExternalRequest(5, Direction.DOWN));
        system.handleExternalRequest(new ExternalRequest(8, Direction.UP));

        system.getElevators().get(0).addInternalRequest(new InternalRequest(7));
        system.getElevators().get(1).addInternalRequest(new InternalRequest(3));

        System.out.println("=== Simulation Start ===");
        for (int tick = 0; tick < 20; tick++) {
            System.out.println("\n--- Tick " + tick + " ---");
            system.step();
            Thread.sleep(1000);
        }
        System.out.println("\n=== Simulation End ===");
    }
}