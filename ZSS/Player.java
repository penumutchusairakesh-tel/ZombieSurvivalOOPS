
public class Player {
    private boolean isAlive = true;
    private String name=null;
    private double HP=100,energy=150,protectionpoints=30,atkpoints=10,buildingblocks=10;
    private double wood =10;
    private int DayCounter=1;
    private int scenecounter;
    private String location = "home";

    //Composition:
    Food f = new Food(); 
    //setters or mutators
    public void NotisAlive(){
        isAlive = false;
    }
    public void setDayCounter(int dc){
        this.DayCounter = dc;
    }
    public void setSceneCounter(int sc ){
        this.scenecounter = sc;
    }
    public void setBB(double bb){
        this.buildingblocks=bb;
    }
    public void incDayCounter(){
        setDayCounter(getDaycounter()+1);
        
    }
    public void incscenecounter(){
        setSceneCounter(getscenecounter()+1);
    }
    public void setWood(double wood){
        this.wood=wood;
    }
    public void setLoc(String location){
        this.location = location;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setHp(double hp){
        //no limit on HP
            this.HP = hp;
        
            
    }
    public void setEnergy(double energy){
        this.energy = energy;
         //no limit on energy
        
        
    }
    public void setPP(double pp){
        this.protectionpoints = pp;
    }
    public void setAtkpoints(double atkp){
        this.atkpoints=atkp;
    }
    

    //getters or accessors
    public  boolean getisAlive(){
        return isAlive;
    }
    public int getscenecounter(){
        return scenecounter;
    }
    public int getDaycounter(){
        return DayCounter;
    }
    public double getWood(){
        return this.wood;
    }
    public String getLoc(){
        return location;
    }
    public double getBB(){
        return buildingblocks;
    }
    public String getName(){
        return name;
    }
    public double getHp(){
        return HP;
    }
    public double getEnergy(){
        return energy;
    }
    public double getPP(){
        return protectionpoints;
    }
    public double getAtkpoints(){
        return atkpoints;
    }

    public void eatFood(int quantity){
        if(f.getFood()>=quantity){
        setHp(getHp()+(quantity*2));
        setEnergy(getEnergy()+(quantity*1.5));
        
        //1 food = 2hp and 1.5 energy
        }
        
    else{
        System.out.println("NOT ENOUGH FOOD AVALIABLE !! ");
        return;
    }
    f.setFood(f.getFood()-quantity);
}

}
