package InheritanceExample;

public class Fish extends  Animal{

    public void swim(){
        System.out.println("Fish can swim");
    }
    @Override
    public void see(){
        System.out.println(" Fish can see.");
    }
    @Override
    public void breath(){
        System.out.println(" Fish can breath");
    }
    @Override
    public void eat(){
        System.out.println(" Fish can eat.");
    }
}
