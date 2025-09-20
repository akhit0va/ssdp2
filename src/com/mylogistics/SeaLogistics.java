package com.mylogistics;
public class SeaLogistics extends Logistics {
    private final String shipId;
    public SeaLogistics(String shipId) { this.shipId = shipId; }
    @Override
    protected Transport createTransport() {
        return new Ship(shipId);
    }
}
