package com.mylogistics;
public class Truck implements Transport {
    private final String id;
    public Truck(String id) { this.id = id; }
    @Override
    public void deliver(String cargo) {
        System.out.println("Truck " + id + " delivering by road: " + cargo);
    }
}
