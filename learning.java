class student{
    int rollno;
    int class_;
    static String Principal = "haleem";
}

class Car{
    int speed ;
    String color;
    Car(){
        speed = 200;
        color = "black" ;
    }
    Car (int x){

    }
    

    Car (int s , String c){
        speed = s;
        color = c;
    }

    void Run(){
        System.out.println("you can run fast");
    }

}


public class learning {
    public static void main(String[] args) {
        Car audi = new Car(300,"silver");
        Car bmw = new Car();
        System.out.println();

       // bmw.speed = 200;
        //audi.color = "black" ;


       // System.out.println(audi.speed);
       // System.out.println(bmw.speed);
        System.out.println(audi.color);
        //System.out.println(bmw.color);

        bmw.Run();

        student nisa = new student();
        nisa.class_=12;
        nisa.rollno = 12345;

        student athee = new student();
        athee.class_ =12;
        System.out.println(athee.class_);
        System.out.println(nisa.rollno);
        System.out.println(student.Principal);

    }
}
