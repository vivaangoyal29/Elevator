package org.example.comp.Model;

import org.example.comp.Request.ExternalRequest;
import org.example.comp.Request.InternalRequest;
import org.example.comp.System.ElevatorSystem;

import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.concurrent.locks.ReentrantLock;

public class Elevator implements Runnable{
    private final int id;
    private final int maxFloor;
    private final int maxCapacity;

    private int currentFloor;
    private int currentLoad;
    private ElevatorState state;
    private Direction direction;

    private final PriorityQueue<Integer> UpQueue;
    private final PriorityQueue<Integer> DownQueue;

    private ElevatorSystem system;
    private ReentrantLock lock = new  ReentrantLock();
    public Elevator(int id, int maxFloor, int maxCapacity, ElevatorSystem system){
        this.id=id;
        this.maxCapacity = maxCapacity;
        this.maxFloor = maxFloor;
        this.system = system;
        UpQueue = new PriorityQueue<>();
        DownQueue = new PriorityQueue<>(Collections.reverseOrder());
        state = ElevatorState.IDLE;
        direction = Direction.IDLE;
    }
    public void addInternalRequest(InternalRequest request){
        lock.lock();
        try{
            if(request.getFloor()>currentFloor){
                UpQueue.offer(request.getFloor());
            }
            else{
                DownQueue.offer(request.getFloor());
            }
            if(state==ElevatorState.IDLE) {
                state = ElevatorState.MOVING;
                pickDirection();
            }
        }
        finally {
            lock.unlock();
        }
    }
    public void addExternalRequest(ExternalRequest request){
        lock.lock();
        try{
            int floor = request.getFloor();

            if(floor>currentFloor){
                UpQueue.offer(floor);
            }
            else{
                DownQueue.offer(floor);
            }
            if(state == ElevatorState.IDLE){
                state = ElevatorState.MOVING;
                pickDirection();
            }
        }
        finally {
            lock.unlock();
        }
    }
    private void pickDirection(){
        if(!UpQueue.isEmpty()){
            direction = Direction.UP;
        }
        else if(!DownQueue.isEmpty()){
            direction = Direction.DOWN;
        }
        else{
            direction = Direction.IDLE;
            state = ElevatorState.IDLE;
        }
    }
    @Override
    public void run() {
        while(true){
            step();
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){}
        }
    }
    public boolean isOverloaded(){
        return currentLoad > maxCapacity;
    }
    public void step(){
        lock.lock();
        try{
            if(isOverloaded()){
                state = ElevatorState.STOPPED;
                direction = Direction.IDLE;
                System.out.println("Elevator " + id+ " overloaded");
                return;
            }
            if(UpQueue.isEmpty() && DownQueue.isEmpty()){
                state = ElevatorState.IDLE;
                direction = Direction.IDLE;
                return;
            }
            if(state == ElevatorState.IDLE){
                pickDirection();
            }
            if(direction == Direction.UP){
                moveUp();
            }
            else if(direction == Direction.DOWN){
                moveDown();
            }
        }
        finally {
            lock.unlock();
        }
    }
    public void moveUp(){
        if (!UpQueue.isEmpty() && currentFloor < maxFloor) {
            currentFloor++;

            if (currentFloor == UpQueue.peek()) {
                UpQueue.poll();
                stop();
            }
        } else {
            if (DownQueue.isEmpty()) {
                direction = Direction.IDLE;
                state = ElevatorState.IDLE;
            } else {
                direction = Direction.DOWN;
            }
        }
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        lock.lock();
        try {
            return currentFloor;
        } finally {
            lock.unlock();
        }
    }

    public Direction getDirection() {
        lock.lock();
        try {
            return direction;
        } finally {
            lock.unlock();
        }
    }

    public boolean isIdle() {
        lock.lock();
        try {
            return state == ElevatorState.IDLE;
        } finally {
            lock.unlock();
        }
    }

    public void moveDown(){
        if (!DownQueue.isEmpty() && currentFloor > 0) {
            currentFloor--;

            if (currentFloor == DownQueue.peek()) {
                DownQueue.poll();
                stop();
            }
        } else {
            if (UpQueue.isEmpty()) {
                direction = Direction.IDLE;
                state = ElevatorState.IDLE;
            } else {
                direction = Direction.UP;
            }
        }
    }

    public void addLoad(int weight) {
        currentLoad += weight;
    }
    private void stop() {
        state = ElevatorState.STOPPED;

        openDoor();
        system.handleStop(this, currentFloor);
        closeDoor();

        state = ElevatorState.MOVING;
    }

    public void unload(int weight) {
        currentLoad = Math.max(0, currentLoad - weight);
    }

    public int getRemainingCapacity() {
        return maxCapacity - currentLoad;
    }

    private void openDoor() {
        System.out.println("Elevator " + id + " opening at floor " + currentFloor);
    }

    private void closeDoor() {
        System.out.println("Elevator " + id + " closing");
    }

}
