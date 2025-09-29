package HoneyBee.Model;

public class Queen extends HoneyBee {
    public Queen(String name){
        super(name);
        super.doYourJob();
    }
    public String doYourJob(){
        return getName()+"I'm a Queen, any questions?";
    }
}
