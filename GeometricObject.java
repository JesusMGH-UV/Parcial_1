package Parcial_1;

import java.util.Date;

public class GeometricObject {
    
    private String color;
    private boolean filled;
    private Date dateCreated;

    public GeometricObject() {
        this.dateCreated = new Date();
        this.color = "white";
        this.filled = false;
    }

    public GeometricObject(String color, boolean filled) {
        this(); 
        this.color = color;
        this.filled = filled;
    }

    public String getColor() { return color; }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() { return filled; }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Date getDateCreated() { return dateCreated; }

    public String toString() {
        return "GeometricObject created on " + dateCreated + "\ncolor: " + color + " and filled: " + filled;
    }

    public static void main(String[] args) {
        GeometricObject objeto1 = new GeometricObject("Red", true);
        System.out.println(objeto1.toString());
    }
}
