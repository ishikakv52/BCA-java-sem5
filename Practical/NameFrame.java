import javax.swing.*;
import java.awt.*;
public class NameFrame extends JFrame{
    public void paint(Graphics g){
        g.drawString("Name : Jaat",50,70);
        g.drawString("College : IMR Ghaziabad",50,100);
    }
    public static void main(String[] args){
        NameFrame f=new NameFrame();
        f.setSize(500,150);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
