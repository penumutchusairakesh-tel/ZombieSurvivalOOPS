
class campfire extends Scenarios {

    private final int dec = 20;
    double range =5;
    private int level=1;
    public void setLevel(int level){
        this.level= level;
    }
    public int getLevel(){
        return level;
    }
    public void incLevel(){
        level ++;

    }
    public void incCamp(Player p,attacks atk){
        double prev_woods = p.getWood();
        double rand = (Math.random()*range);
        double req = prev_woods+rand;
        if(p.getWood()>=req){
            range = range*1.5;
            p.setWood(p.getWood()+rand);
            p.setPP(p.getPP()+(rand*2));
            incLevel();
            System.out.println("campire level Increased : "+this.getLevel());
            System.out.printf("Campfire increased by %.1f | Campfire points: %.1f | Protection Points gained: %.1f | Total PP: %.1f%n", rand, p.getWood(), rand * 2, p.getPP());
            double poss = 0.3;
            HouseAttack(p,atk,poss);
            increaseScene(p);
            decreaseEnergy(p,this.dec);
            p.setLoc("home");
            
        }
        else{
            System.out.printf("NOT ENOUGH CAMPFIRE POINTS | Missing: %.1f%n", req - prev_woods);
            double poss = 0.2;
            HouseAttack(p,atk,poss);
        }
    }

}

