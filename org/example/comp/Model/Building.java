package org.example.comp.Model;

import java.util.ArrayList;
import java.util.List;

public class Building {
    List<Floor> floors;
    public Building(int total){
        floors = new ArrayList<>();
        for(int i=0;i<total;i++){
            floors.add(new Floor(i));
        }
    }
    public Floor getFloor(int floorNumber){
        return floors.get(floorNumber);
    }
}
