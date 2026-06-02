
import java.io.*;

class Savetofile {
    public static final String path = "E:\\VS_Java\\ZmbSurvival\\ZSS\\SaveFile.csv";
    
    public static void SaveFile(Player p , Fortify fr) {
        try (BufferedWriter br = new BufferedWriter(new FileWriter(path))) {
            //name,hp,energy,defp,defLevel,ppl accom,ppl staying,pp,atk points,food,wood,location,Day
            String name = p.getName();
            double hp = p.getHp();
            double eneergy = p.getEnergy();
            double defp = fr.getdefencepoints();
            int level = fr.getLevel();
            int ppl_accom = fr.getPplaccom();
            int ppl =  fr.getPeople();
            double pp = p.getPP();
            double atkp = p.getAtkpoints();
            int food =  p.f.getFood();
            double wood = p.getWood();
            String loc = p.getLoc();
            int day = p.getDaycounter();
            br.write(name+","+hp+","+eneergy+","+defp+","+level+","+ppl_accom+","+ppl+","+pp+","+atkp+","+food+","+wood+","+loc+","+day);
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public static void LoadFile(Player p, Fortify fr){

        if(isEmpty()){
            System.out.println("NO LAST ATTEMPT FOUND !! STARTING A NEW GAME! ");
            return;
        }
        double hp=0,energy=0,defp=0,pp=0,atkPoints=0,wood=0;
        int pplAccom=0,pplStaying=0,food=0,day=0,defLevel=0;
        String name=null,loc = null;
        try(BufferedReader bw = new BufferedReader(new FileReader(path))){
            String line ;

            while((line = bw.readLine())!=null){
                String[] data = line.split(",");
                name = data[0];
                hp= Double.parseDouble(data[1]);
                energy= Double.parseDouble(data[2]);
                defp= Double.parseDouble(data[3]);
                defLevel= Integer.parseInt(data[4]);
                pplAccom= Integer.parseInt(data[5]);
                pplStaying= Integer.parseInt(data[6]);
                pp= Double.parseDouble(data[7]);
                atkPoints= Double.parseDouble(data[8]);
                food= Integer.parseInt(data[9]);
                wood= Double.parseDouble(data[10]);
                loc=data[11];   
                day= Integer.parseInt(data[12]);
            }
            p.setName(name);
            p.setHp(hp);
            p.setEnergy(energy);
            fr.setdefencepoints(defp);
            fr.setLevel(defLevel);
            fr.setPplaccom(pplAccom);
            fr.setPeople(pplStaying);
            p.setPP(pp);
            p.setAtkpoints(atkPoints);
            p.f.setFood(food);
            p.setWood(wood);
            p.setLoc(loc);
            p.setDayCounter(day);
            System.out.println("Game Loaded Successfully!");
        }
         catch (Exception e) {
             System.out.println(e.getMessage());
         }

    }
    public static boolean isEmpty(){

        try(BufferedReader bw = new BufferedReader(new FileReader(path))){
            return bw.read() == -1;
        } catch (Exception e){
            return false;
        }

    }
    public static void Clear(){
        try(BufferedWriter br = new BufferedWriter(new FileWriter(path))){
            br.write("");
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
    public static void printTutorial(){
         try {
        BufferedReader br = new BufferedReader(new FileReader("E:\\VS_Java\\ZmbSurvival\\ZSS\\Tutorial"));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        
            }
        
        catch( Exception e){
            System.out.println(e.getMessage());
        }
    }

}
