import java.awt.*;

public class Main {
    public static void main(String[] args) {

//        points p1 = new points(500, 300);    // Top point
//        points p2 = new points(400, 500);   // Left point
//        points p3 = new points(500, 700);
//   DisplayTriangle t1 = new DisplayTriangle();
//   t1.add(p1,p2,p3);
//        points p4 = new points(600, 200);
//        points p5 = new points(700, 300);
//        points p6 = new points(800, 500);
//        t1.add(p4,p5,p6);
//   t1.Display();
        points p2 = new points(400, 500);   // Left point
        points p3 = new points(500, 700);
        DisplayTriangle t1 = new DisplayTriangle();
        points p1 = new points(500, 300);
        pen picasso = new pen(t1,p1);
        picasso.LineTo(p2,p3);
        t1.Display();
    }

}