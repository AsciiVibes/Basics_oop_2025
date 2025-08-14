package PolymorphismExample;

public class Main {

    public static void main(String[]args){

        SampleClass sampleClass = new SampleClass();

         sampleClass.sum(9,5);
         sampleClass.sum(5,8,7);
         sampleClass.sum(5.4f, 5.3f);
         sampleClass.sum(5.4 ,1.1, 4.2);
    }
}
