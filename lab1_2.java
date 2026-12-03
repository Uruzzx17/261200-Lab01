
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        Turtle p = new Turtle();
        p.width(3);
        p.down();
        p.penColor(Color.black);

        p.up();
        p.forward(110);
        p.down();
        for (int i = 0; i < 36; i++) {
            p.forward(20);
            p.right(10);
        }
        p.up();
        p.left(90);
        p.forward(150);
        p.right(90);
        p.down();
        for (int i = 0; i < 36; i++) {
            p.forward(15);
            p.right(10);
        }
        p.up();
        p.forward(10);
        p.right(90);
        p.forward(100);
        p.down();
        p.penColor(Color.orange);
        p.right(90);
        p.forward(10);
        p.left(100);
        p.forward(55);
        p.left(160);
        p.forward(55);
        p.left(100);
        p.forward(10);
        p.up();
        p.forward(40);
        p.right(90);
        p.forward(50);
        p.down();
        p.penColor(Color.black);
        for (int i = 0; i < 36; i++) {
            p.forward(2);
            p.right(10);
        }
        p.up();
        p.forward(12);
        p.right(90);
        p.forward(70);
        p.down();
        for (int i = 0; i < 36; i++) {
            p.forward(2);
            p.right(10);
        }
        p.up();
        p.right(90);
        p.forward(115);
        p.down();
        p.penColor(Color.red);
        p.right(90);
        p.forward(90);
        p.left(90);
        p.forward(20);
        p.left(90);
        p.forward(120);
        p.left(90);
        p.forward(20);
        p.left(90);
        p.forward(35);
        p.left(90);
        p.forward(70);
        p.left(90);
        p.forward(20);
        p.left(90);
        p.forward(70);
        p.up();
        p.left(90);
        p.forward(40);
        p.left(90);
        p.forward(50);
        p.down();
        p.penColor(Color.blue);
        for (int i = 0; i < 36; i++) {
            p.forward(1);
            p.right(10);
        }
        p.up();
        p.forward(50);
        p.down();
        for (int i = 0; i < 36; i++) {
            p.forward(1);
            p.right(10);
        }
        p.up();
        p.forward(50);
        p.down();
        for (int i = 0; i < 36; i++) {
            p.forward(1);
            p.right(10);
        }
        p.up();
        p.right(90);
        p.forward(112);
        p.right(90);
        p.forward(60);
        p.left(45);
        p.down();
        Color brown = new Color(102, 51, 0);
        p.penColor(brown);
        p.forward(50);
        p.left(45);
        p.forward(25);
        p.right(180);
        p.forward(25);
        p.left(90);
        p.forward(25);
        p.up();
        p.right(180);
        p.forward(25);
        p.left(45);
        p.forward(50);
        p.left(45);
        p.forward(222);
        p.down();
        p.left(45);
        p.forward(50);
        p.right(45);
        p.forward(25);
        p.left(180);
        p.forward(25);
        p.right(90);
        p.forward(25);
        p.up();
        p.forward(10000);
    }
}
