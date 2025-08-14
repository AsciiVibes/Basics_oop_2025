package InheritanceExample;

public class Bird  extends Animal{

    public void fly(){
        System.out.println("Bird fly in sky ");
    }
   @Override
    public void see(){
        System.out.println(" Bird can see.");
    }
    @Override
    public void breath(){
        System.out.println(" Bird can breath");
    }
    @Override
    public void eat(){
        System.out.println(" Bird can eat.");
    }
}
