

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

class Scout extends Scenarios {
    Scanner sc = new Scanner(System.in);
    private int dec=30;
    public void resetDec(){
        dec = 30;
    }

    public String[] getScoutScenes(){
        String [] sences = new String [30];
        try(BufferedReader br = new BufferedReader(new FileReader("E:\\VS_Java\\ZmbSurvival\\ZSS\\scoutscenes.csv"))){
            String line; int j=0;
            while((line=br.readLine())!=null){
                sences[j] = line;
                j++;
            }
           
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
         return sences;
    }
        int nscene =0;
        
        boolean inForest = false;
        int choose;
        String message,type;
        String [] scenes;
        StringBuilder sb = new StringBuilder("");
    public void ChooseScenes(Player p,attacks atk,Fortify fr){
        nscene=0;
        resetDec();
        inForest=true;
        p.setLoc("forest");
         scenes = getScoutScenes();
        
        int points; double possibility;
        while(nscene<3 && inForest) { 
            try {
            //System.out.println(nscene + " "+inForest);
            //System.out.println("Location : "+p.getLoc());
            choose = (int)(Math.random()*28);
            message = scenes[choose].split(",")[0];
            type = scenes[choose].split(",")[1];
            points = Integer.parseInt(scenes[choose].split(",")[2]);
            possibility = Double.parseDouble(scenes[choose].split(",")[3]);
            System.out.println(message);
            Thread.sleep(5000);
            if(Math.random()<=possibility){
                Gathered(message, points, type);
                System.out.println("Points gathered Successfull!! ");
                ValuesUpdater(p,type,points,fr);
                nscene++;
                System.out.println("Energy decreased : "+dec);
                decreaseEnergy(p,dec);
                dec = (int) (dec *1.5);
                
            }
            else{
                System.out.println("Failed !!\nEnergy decreased : "+dec);
                decreaseEnergy(p,dec);
                dec = (int) (dec *1.5);
            }
            
            Ask(p,atk,nscene);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } 
        increaseScene(p);

    }
    public void ValuesUpdater(Player p,String type,int points,Fortify fr){
        try{
        if(type.equalsIgnoreCase("Weapons")){
            p.setAtkpoints(p.getAtkpoints()+points);
            p.setPP(p.getPP()+(points/2));
            Thread.sleep(1000);
            System.out.println(type + ": Attack points gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current Attack Points : "+p.getAtkpoints());
            Thread.sleep(1000);
            System.out.println("Protection points gained : "+p.getPP());
            Thread.sleep(1000);
        }
        else if(type.equalsIgnoreCase("wood")){
            p.setWood(p.getWood()+points);
            Thread.sleep(1000);
            System.out.println(type + ": wood gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current Wood : "+p.getWood());
        }
        else if(type.equalsIgnoreCase("Food")){
            p.f.setFood(p.f.getFood()+points);
            Thread.sleep(1000);
            System.out.println(type + ": food gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current Food : "+p.f.getFood());
        }
        else if(type.equalsIgnoreCase("BUILDING_MATERIALS")|| type.equalsIgnoreCase("FORT_CANNONS")){
            fr.setdefencepoints(fr.getdefencepoints()+points);
            p.setPP(p.getPP()+(points/2));
            Thread.sleep(1000);
            System.out.println(type + ": defense points gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current defense Points : "+fr.getdefencepoints());
            Thread.sleep(1000);
            System.out.println("Protection points gained : "+p.getPP());
        }
        else if(type.equalsIgnoreCase("medkits")){
            p.setHp(p.getHp()+points);
            Thread.sleep(1000);
            System.out.println(type + ":  Health points (HP) gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current HP : "+p.getHp());
        }
        else if(type.equalsIgnoreCase("ENERGY_DRINKS")){
            p.setEnergy(p.getEnergy()+points);
            Thread.sleep(1000);
            System.out.println(type + ": energy gained : "+points);
            Thread.sleep(1000);
            System.out.println("Current Energy : "+p.getEnergy());
        }
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
    }

    public void Ask(Player p,attacks atk,int nscenes){
        if(nscenes==3){
            return;
        }
        System.out.println("Engery Left : "+p.getEnergy());
        System.out.println("Would u like to scout again ? you have "+(3-nscenes)+ " chances");
        System.out.println("Energy cost for next : "+dec);
        String ans = sc.next();
        if(ans.equalsIgnoreCase("yes")){
            double poss = 0.4;
            HouseAttack(p, atk, poss); // NAme is house attack but checks for location and gets the ForestAttack
            
            if(p.getEnergy()>=dec){
                System.out.println("Scouting Again! ");
            }
            else{
                System.out.println("NOT ENOUGH ENERGY! ");
                inForest=false;
                
            }
        }
        else{
            p.setLoc("home");
            System.out.println("returning Home!! ");
            System.out.println(sb);
            System.out.println("Engery Left : "+p.getEnergy());
            inForest = false;
            //increaseScene(p); //increase only when returned 'n' scouts = 1 scene count and not 1 scout = 1 scene
            
            
        }
    }

    public void Gathered(String message,int points,String type){
        String str = message + " was successfull and gathered "+ String.valueOf(points)+" of "+type+"\n";
        sb.append(str);

    }

    
}
