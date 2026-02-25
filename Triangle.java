package Parcial_1;

public class Triangle extends GeometricObject {
    
        double side1 = 1.0;
        double side2 = 1.0;
        double side3 = 1.0;

        public Triangle() {
            this.color = "white";
            this.filled = false;
        }

        public Triangle(double side1, double side2, double side3, String color, boolean filled) {
            this.side1 = side1;
            this.side2 = side2;
            this.side3 = side3;
            this.color = color;
            this.filled = filled;
        }

        getSide1() { return side1; }
        getSide2() { return side2; }
        getSide3() { return side3; }
    
        getArea() {
            double s = (side1 + side2 + side3) / 2;
            return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        }

        getPerimeter() {
            return side1 + side2 + side3;
        }

        toString() {
            return "Triangulo: side1 = " + side1 + ", side2 = " + side2 + ", side3 = " + side3;
        }
    
}
