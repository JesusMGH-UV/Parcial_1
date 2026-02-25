package Parcial_1;

public class Rectangle extends GeometricObject {
        
        double width = 1.0;
        double height = 1.0;

        public Rectangle() {
            this.color = "white";
            this.filled = false;
        }

        public Rectangle(double width, double height, String color, boolean filled) {
            this.width = width;
            this.height = height;
            this.color = color;
            this.filled = filled;
        }

        getWidth() { return width; }
        getHeight() { return height; }
    
        getArea() {
            return width * height;
        }

        getPerimeter() {
            return 2 * (width + height);
        }

        toString() {
            return "Rectangulo: ancho = " + width + " y alto = " + height;
        }
}
