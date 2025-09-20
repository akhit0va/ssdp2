package com.mylogistics;
public class LogisticsApp {
    public static void main(String[] args) {
        System.out.println("=== Factory Method Demo ===");
        Logistics road = new RoadLogistics("TR-01");
        road.planDelivery("Books");
        Logistics sea = new SeaLogistics("SH-77");
        sea.planDelivery("Furniture");
        Logistics air = new AirLogistics("PL-777");
        air.planDelivery("Medical Supplies");
    }
}
