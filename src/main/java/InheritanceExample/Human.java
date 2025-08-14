package InheritanceExample;

public class Human  extends Animal{

    public void speak() {
        System.out.println("Human can speak well and also think well.....!");
    }
    @Override
        public void see(){
            System.out.println(" Human can see.");
        }
       @Override
        public void breath(){
            System.out.println(" Human can breath");
        }
        @Override
        public void eat(){
            System.out.println(" Human can eat.");
        }
    }

