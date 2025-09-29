package HoneyBee.Application;

import HoneyBee.Model.Drone;
import HoneyBee.Model.HoneyBee;
import HoneyBee.Model.Queen;
import HoneyBee.Model.Worker;

public class HoneyBeeMain {

    public static void main(String[] args) {

        System.out.println("--------------------------------------------");
        System.out.println(" Some honeybees ");
        System.out.println("--------------------------------------------");

        HoneyBee queen = new Queen("Mellifera");
        HoneyBee firstWorker = new HoneyBee("Maya");
        HoneyBee secondWorker = new Worker("Marguerite");
        HoneyBee thirdWorker = new Worker("Propolis");
        HoneyBee firstDrone = new HoneyBee("Willy");
        HoneyBee secondDrone = new Drone("Didier");

        System.out.println(queen.doYourJob());
        System.out.println(firstWorker.doYourJob());
        System.out.println(secondWorker.doYourJob());
        System.out.println(thirdWorker.doYourJob());
        System.out.println(firstDrone.doYourJob());
        System.out.println(secondDrone.doYourJob());

        System.out.println("--------------------------------------------");

        System.out.println(queen.fly());
        System.out.println(firstWorker.fly());
        System.out.println(secondWorker.fly());
        System.out.println(thirdWorker.fly());
        System.out.println(firstDrone.fly());
        System.out.println(secondDrone.fly());

    }

}

