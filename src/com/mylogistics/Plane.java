package com.mylogistics;
public class Plane implements Transport {
    private final String id;
    public Plane(String id) { this.id = id; }
    @Override
    public void deliver(String cargo) {
        System.out.println("Plane " + id + " delivering by air: " + cargo);
    }
}
