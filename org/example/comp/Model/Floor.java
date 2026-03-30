package org.example.comp.Model;

public class Floor {
    int floor;
    int waitingload;
    Floor(int floor){
        this.floor = floor;
    }
    public void addWeight(int weight){
        waitingload+=weight;
    }
    public int getFloorNumber(){
        return this.floor;
    }
    public int getLoad(int allowedCapacity){
        int load = Math.min(waitingload, allowedCapacity);
        waitingload-=load;
        return load;
    }

}
