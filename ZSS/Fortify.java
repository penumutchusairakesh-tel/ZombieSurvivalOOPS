
public class Fortify extends Scenarios {
Player p;
private double defensepoints = 20;

private final int dec = 80;
private int level =1 ;
private int people = 0 ; //number of people
private int pplaccom = 5;

    public void setdefencepoints(double dp){
        this.defensepoints=dp;
    }
    public double getdefencepoints(){
        return defensepoints;
    }
    public void setLevel(int level){
        this.level= level;
    }
    public int getLevel(){
        return level;
    }
    public void incLevel(){
        level ++;
        setPplaccom(getPplaccom()+5);

    }
    public void setPeople(int people){
        this.people = people;
    }
    public int getPeople(){
        return people;
    }
    public void setPplaccom(int accppl){
        this.pplaccom = accppl;
    }
    public int getPplaccom(){
        return pplaccom;
    }
            
    private double range =  10;

    public void incFortify(Player p,attacks atk){
        double prev_dp = getdefencepoints();
        
        double rand = (Math.random()*range);
        double req = (prev_dp/2)+rand;
        //System.out.println("prev :"+prev_dp+ " random:  "+rand+" prev + rand  "+req);
        if(getdefencepoints()>=req){
            range *= 2.5;
            setdefencepoints(getdefencepoints()+rand);
            p.setPP(p.getPP()+prev_dp/4);
            incLevel();
            System.out.printf("Defense points increased by %.1f | Defense = %.1f | Protection Points gained = %.1f | Total PP = %.1f%n",rand,getdefencepoints(),prev_dp / 4,p.getPP());            
            double poss = 0.2;
            HouseAttack(p,atk,poss);
            increaseScene(p);
            decreaseEnergy(p,this.dec);
            p.setLoc("home");
            
        }
        else{
            System.out.println("NOT ENOUGH DEFENCE POINTS : "+(req-prev_dp)+" required");
            double poss = 0.4;
            HouseAttack(p,atk,poss);
        }
        
    }
    

}
