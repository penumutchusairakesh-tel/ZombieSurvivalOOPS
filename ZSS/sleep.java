
import java.util.Scanner;


class sleep extends Scenarios {

    Scanner sc = new Scanner(System.in);
    public void increaseEnergy(Player p,attacks atk){
        int inc = (int)(Math.random()*100);
        System.out.println("Are you sure you want to sleep, (note : that costs a scene!)");
        System.out.println("Current Energy "+p.getEnergy());
        String s  = sc.next();
        if(s.equalsIgnoreCase("no")){
            System.out.println("NO sleeping ;)");
            return;
        }
        
        if(inc<10){
            inc += 50;
        }
        else if(inc>=10 && inc <=40){
            inc+=20;
        }
        else if(inc>40 && inc<=60){
            inc+=25;
        }
        p.setEnergy(p.getEnergy()+inc);
        p.setLoc("home");
        System.out.println("Energy increased "+p.getEnergy());
        double poss = 0.2;
        HouseAttack(p,atk,poss);
        increaseScene(p);
        
        
    }

}
