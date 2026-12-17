package com.demo.model;

public class Seat {
    private final String label;
    private final boolean booked;
    public Seat(String label, boolean booked) { this.label=label; this.booked=booked; }
    public String getLabel() { return label; }
    public boolean isBooked() { return booked; }
}
