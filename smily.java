import java.awt.*;
import java.applet.*;

/*<applet code="smily" height=400 width=400>
</applet>*/

public class smily extends Applet
{
  public void paint (Graphics g)
  { 
    g.drawOval(100,50,100,100);
    g.drawOval(120,80,20,20);
    g.drawOval(160,80,20,20);
    g.drawArc(140,110,20,20,180,180);
   }
}