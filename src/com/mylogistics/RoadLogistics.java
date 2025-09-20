package com.mylogistics;
public class RoadLogistics extends Logistics {
    private final String truckId;
    public RoadLogistics(String truckId) { this.truckId = truckId; }
    @Override
    protected Transport createTransport() {
        return new Truck(truckId);
    }
}
