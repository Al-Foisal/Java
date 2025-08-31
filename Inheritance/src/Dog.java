public class Dog extends Animal {
    private String earShape;
    private String tailShape;

    public Dog() {
        super("Mutt","Big",50);
    }

    public Dog(String type,double weight){
        this(type,weight,"Perky","Curled");
    }

    public Dog(String type, double weight, String earShape, String tailShape) {
        super(type, weight <15?"small":(weight<35?"medium":"large"), weight);
        this.earShape = earShape;
        this.tailShape = tailShape;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", tailShape='" + tailShape + '\'' +
                "} " + super.toString();
    }

    public void makeNoise(){
        if(type == "Wolf"){
            System.out.print("Wolf Ooo");
        } else {
           bark();
        }
        System.out.println();
    }

    @Override
    public void move(String speed) {
        super.move(speed);
        if(speed == "slow"){
            walk();
            wagTail();
        } else {
            run();
            bark();
        }

        System.out.println();
    }

    private void bark(){
        System.out.print("Barking a dog ");
    }
    private void run(){
        System.out.print("Running a dog ");
    }
    private void walk(){
        System.out.print("Walking a dog ");
    }
    private void wagTail(){
        System.out.print("Tail Wagging ");
    }
}
