package HoneyBee.Model;

public class HoneyBee {
    private String name;
    public HoneyBee(String name){
        this.name= name;
    }
    public String getName(){
        return name;
    }
    public String doYourJob() {
        return "I'm a HoneyBee!";
    }
    public String fly() {
        return "I believe, I can fly.";
    }
}

