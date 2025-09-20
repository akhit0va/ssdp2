package com.mylogistics;
public abstract class Logistics {
    protected abstract Transport createTransport();
    public void planDelivery(String cargo) {
        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("Cargo must not be empty");
        }
        Transport transport = createTransport();
        System.out.println("Planning delivery for cargo: " + cargo);
        transport.deliver(cargo);
    }
}
