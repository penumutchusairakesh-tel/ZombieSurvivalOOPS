
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Player p = new Player();
        Scenarios s;
        Fortify fr = new Fortify();
        attacks atk = new attacks(p, fr);
        sleep sl = new sleep();
        campfire c = new campfire();
        Scout scout = new Scout();
        ScoutPeople sp = new ScoutPeople();
        Savetofile.printTutorial();
        System.out.println("Do u want to check for saved file? ");
        String load = sc.next();
        if(load.equalsIgnoreCase("yes")){
           
            Savetofile.LoadFile(p, fr);
        }
        else{
            
            System.out.println("May be 1st time ? :)");
        }
        
        //System.out.println(p.f.getFood());
        
        int choice;
        do { 
            if(p.getName()==null){
                System.out.println("Player Whats your name: ");
                String name = sc.next();
                p.setName(name);
                System.out.println("Welcome "+p.getName());
                System.out.println("Day 1");
            }
            System.out.println("1.Food 2.Sleep 3.Fortify 4.Campfire 5.Scout 6.Scout for people 7.Display Stats 8.Save and Quit");
            choice = sc.nextInt();
            switch(choice){

                case 1:
                    System.out.println("eating increases hp and energy : enter amout u want to eat");
                    System.out.println(p.getHp()+" "+p.getEnergy());
                    System.out.println(p.f.getFood());
                    int eat = sc.nextInt();
                    p.eatFood(eat);
                    break;
                case 2:
                    System.out.println("Sleep increases energy only");
                    System.out.println("Prev:"+p.getEnergy());
                    
                    sl.increaseEnergy(p,atk);
                    break;
                case 3 :
                    System.out.println("checks your defence points and increases ur current def points ");
                    System.out.println(fr.getdefencepoints());
                    fr.incFortify(p,atk);
                    
                    break;
                case 4:
                    System.out.println("increases peacepoints");
                    System.out.println("prev woods : "+p.getWood());
                    
                    c.incCamp(p,atk);
                    break;
                case 5:
                    System.out.println("Going into Forests ");
                    
                    scout.ChooseScenes(p,atk,fr);
                    //System.out.println("Location : "+p.getLoc());
                    break;
                case 6:
                    sp.Scoutppl(p, fr);
                    break;
                case 7 :
                    Display.DispStats(p, fr);
                    break;
                case 8:
                    Savetofile.SaveFile(p, fr);
                    break;


            }
            if(p.getDaycounter()==7){
                Final_Attack.Final_attack(p, fr);
                break;
            }

        } while (choice !=8 && p.getisAlive()); 
        if(p.getisAlive() == false){
            System.out.println("YOU DIED !!!!");
            Savetofile.Clear();
        }

    }
}
