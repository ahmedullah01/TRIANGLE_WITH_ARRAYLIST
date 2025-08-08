public class points {
    int x;
    int y ;
    points(){
        x = 0 ;
         y  = 0 ;
    }
    points(int x , int y){
        this.x= x;
        this.y = y;
    }
    points(points other){
        this.x =  other.x;
        this.y = other.y;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
}
