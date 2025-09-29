package HoneyBee.Model;

public class Worker extends HoneyBee {
    public Worker(String name){
        super(name);
        super.doYourJob();
    }
    public String doYourJob(){
        return getName()+"I'm a worker, I work all day!";
    }
}
