package JavaOops;
 class  Car {
    public String name;
    public int year;
    private double price;
    private int speed;
Car(String name,int year,double price,int speed){
    this.name=name;
    this.year=year;
    this.price=price;
    this.speed=speed;
}
public int increseSpeed(int increase){
    return this.speed+increase;
}   
    
}
public class Remm {
    public static void main(String[] args) {
        System.out.println("these is all class in java just for the recap porpose ");
        Car myc=new Car("bmw",2019,100000,1);
        System.out.println(myc.name+" "+myc.year);
      int data=  myc.increseSpeed(100);
System.out.println(data);
    }
    
}
