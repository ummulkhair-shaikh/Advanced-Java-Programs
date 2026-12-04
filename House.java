
import java.awt.*;
import java.applet.*;


public class House extends Applet {
    public void paint(Graphics g) {
        // House
        g.drawRect(100, 150, 200, 150);

        // Roof
        g.drawLine(100, 150, 200, 50);
        g.drawLine(200, 50, 300, 150);

        // Door
        g.drawRect(175, 220, 50, 80);

        // Windows
        g.drawRect(120, 180, 40, 40);
        g.drawRect(240, 180, 40, 40);
    }
}
