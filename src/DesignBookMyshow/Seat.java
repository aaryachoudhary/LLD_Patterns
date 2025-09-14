package DesignBookMyshow;

import DesignBookMyshow.Enums.SeatCategory;

public class Seat {

    int seatId;
    String row;
    SeatCategory seatCategory;

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public String getRow() {
        return row;
    }

    public void setRow(String row) {
        this.row = row;
    }

    public void setSeatCategory(SeatCategory seatCategory) {
        this.seatCategory = seatCategory;
    }

    public SeatCategory getSeatCategory() {
        return seatCategory;
    }
}
