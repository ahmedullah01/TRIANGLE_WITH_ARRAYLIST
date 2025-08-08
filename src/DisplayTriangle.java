import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DisplayTriangle {
line line;
ArrayList<line> tri = new ArrayList<>();

public void add(points p1 , points p2 , points p3){
    tri.add(new line(p1,p2,p3));
}
    public void Display(){

        JFrame frame = new JFrame("TRI BY AHMEDULLAH");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(500 ,400);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(Color.RED);
                g.fillRect(0,0,1000,1000);
                g.setColor(Color.GREEN);



                for(int  i = 0 ; i < tri.size() ; i++) {
                    line =  tri.get(i);
                    int[] Xpoint = new int[3];
                    int[] Ypoint = new int[3];
                    Xpoint[0] = line.firstCo.x;
                    Xpoint[1] = line.secondCo.x;
                    Xpoint[2] = line.thirdCo.x;

                    Ypoint[0] = line.firstCo.y;
                    Ypoint[1] = line.secondCo.y;
                    Ypoint[2] = line.thirdCo.y;

    g.fillPolygon(Xpoint,Ypoint,3);
}

            }
        };
        frame.add(panel);
        frame.setVisible(true);
    }








}
