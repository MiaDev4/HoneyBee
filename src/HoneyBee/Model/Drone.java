package HoneyBee.Model;

public class Drone extends HoneyBee {
    public Drone(String name){
        super(name);
        super.doYourJob();
    }
    public String doYourJob(){
        return getName()+"I'm a drone, I'm going to date our Queen!";
    }
}
