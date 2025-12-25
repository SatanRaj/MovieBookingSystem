package model;

import enums.SeatType;

public class Seat {
    private int seatNumber;
    private SeatType type;
    private double priceModifier; // multiplier
    private boolean booked;

    public Seat(int seatNumber, SeatType type, double priceModifier) {
        this.seatNumber = seatNumber;
        this.type = type;
        this.priceModifier = priceModifier;
        this.booked = false;
    }

    public int getSeatNumber() { return seatNumber; }
    public SeatType getType() { return type; }
    public double getPriceModifier() { return priceModifier; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }

    @Override
    public String toString() {
        return "Seat#" + seatNumber + "(" + type + ")" + (booked ? "[X]" : "[ ]");
    }
}
