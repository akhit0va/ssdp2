package com.mylogistics;
public class AirLogistics extends Logistics {
    private final String planeId;
    public AirLogistics(String planeId) { this.planeId = planeId; }
    @Override
    protected Transport createTransport() {
        return new Plane(planeId);
    }
}
