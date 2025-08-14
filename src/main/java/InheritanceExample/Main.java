package InheritanceExample;

public class Main {

    public static void main(String[] args) {

        System.out.println("...............Animal ParentClass...............");

         Animal A = new Animal();
         A.eat();
         A.breath();
         A.see();



        System.out.println("...............Dog ChildClass...................");

            Dog d = new Dog();
            d.bark();
            d.eat();
            d.breath();
            d.see();


        System.out.println("...............Human ChildClass...................");

           Human H = new Human();
           H.speak();
           H.eat();
           H.breath();
           H.see();



        System.out.println("...............Bird ChildClass...................");

            Bird B = new Bird();
            B.fly();
            B.eat();
            B.breath();
            B.see();



        System.out.println("...............Fish ChildClass...................");
         Fish f = new Fish();
         f.swim();
         f.eat();
         f.breath();
         f.see();
    }
}
