package org.example.comp.Request;

import org.example.comp.Model.Direction;

public class ExternalRequest extends Request{
    Direction direction;

    public ExternalRequest(int floor, Direction direction){
        this.floor = floor;
        this.direction = direction;
    }
    public Direction getDirection(){
        return this.direction;
    }
    public int getFloor(){
        return this.floor;
    }
}
