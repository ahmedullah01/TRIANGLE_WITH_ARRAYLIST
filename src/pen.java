public class pen {

    points position;
DisplayTriangle t1;
    pen(){
        this.position.x = 0;
        this.position.y = 0;
    }

    pen(DisplayTriangle t1 , points other){
    this.t1 = t1;
    this.position = other;
    }
    public void LineTo(points other1 , points other2 ){
        System.out.println(position.x + "," + position.y + "to" + other1.x + other1.y);
        points start1 = new points(position);
        points end1 = new points(other1);
        points end2 = new points(other2);
        t1.add(start1,end1,end2);
    }
}
