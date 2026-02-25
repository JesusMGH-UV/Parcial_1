package Parcial_1;

public class Circle extends GeometricObject {
        
        double radius = 1.0;

        public Circle() {
            this.color = "white";
            this.filled = false;
        }

        public Circle(double radius, String color, boolean filled) {
            setRadius(radius);
            this.color = color;
            this.filled = filled;
        }

        getRadius() { return radius; }
        setRadius(double radius) {
            this.radius = radius;
        }
    
        getArea() {
            return Math.PI * radius * radius;
        }

        getPerimeter() {
            return 2 * Math.PI * radius;
        }

        getDiameter() {
            return 2 * radius;
        }

        toString() {
            return "Circulo: radio = " + radius;
        }
}
