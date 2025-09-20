package com.mylogistics;
public class Ship implements Transport {
    private final String id;
    public Ship(String id) { this.id = id; }
    @Override
    public void deliver(String cargo) {
        System.out.println("Ship " + id + " delivering by sea: " + cargo);
    }
}
