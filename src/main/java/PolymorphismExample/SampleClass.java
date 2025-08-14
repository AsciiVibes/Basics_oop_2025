package PolymorphismExample;

public class SampleClass {

     // polymorphism - one method taking in different forms(it is also called as
     //                method overloding)


     public void sum(int a ,int b ){
         System.out.println("Sum is : " + (a + b));
     }

    public void sum(int a ,int b ,int c ){
        System.out.println("Sum is : " + (a + b + c));
    }

    public void sum(float a ,float b ){
        System.out.println("Sum is : " + (a + b));
    }

    public void sum(double a ,double b ,double c){
        System.out.println("Sum is : " + (a + b + c));
    }
}
