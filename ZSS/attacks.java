
class attacks {
    Player p;
    Fortify fr;
    private int zattack;
    private int inc = 500;
    attacks(Player p,Fortify fr) {
        this.p = p;
        this.fr = fr;
    }
    public void Attacks(){
        //System.out.println("Location : "+p.getLoc());
        //System.out.println(inc);
        if(p.getPP()<=(Math.random()*inc)){

        if(p.getLoc().equalsIgnoreCase("home")|| p.getLoc().equalsIgnoreCase("house")){
            HomeAttack();
        }
        else if(p.getLoc().equalsIgnoreCase("forest")){
            
            ForestAttack();
        }
        else{
            System.out.println("Invalid Location");
            
            return;
        }
        }
        else{
            inc += 250;
            System.out.println("Enough Peace Points to not be attacked !! ");
            return;
        }
        
    }

    public void ForestAttack(){
        zattack = (int)((Math.random()*175)+75); 
        System.out.println("ZOMBIE HORDE IS ATTACKING YOU !! "+zattack+" strength");
        if(p.getAtkpoints()>=zattack){
            System.out.println("YOU SUCCESSFULLY DEFENDED THE ATTACK ");
            int atk_lost = ((int)(Math.random()*90));
            if(atk_lost<40){
                atk_lost += 40;
            }
            System.out.println("SPEND ATTACK POINTS : "+atk_lost);
            p.setAtkpoints(p.getAtkpoints()-atk_lost);
            int hp_lost = ((int)(Math.random()*80));
            if(hp_lost <=20){
                hp_lost+=30;
            }
            System.out.println("HP LOST = "+hp_lost);
            p.setHp(p.getHp()-hp_lost);
            int energy_lost = ((int)(Math.random()*60));
            if(energy_lost <=20){
                energy_lost+=10;
            }
            System.out.println("ENERGY SPENT : "+energy_lost);
            p.setEnergy(p.getEnergy()-energy_lost);

            int PP_lost = ((int)(Math.random()*110));
            if(PP_lost<60){
                PP_lost += 40;
            }
            System.out.println("PEACE POINTS LOST : "+PP_lost);
            p.setPP(p.getPP()-PP_lost);
        }
        else{
            System.out.println("NOT ENOUGH ATTACK POINTS !! TO DEFEND YOUR SELF!");
            p.NotisAlive();
        }
        
    }
    public void HomeAttack(){
        zattack = (int)((Math.random()*180)+30); //500 to 10000
        System.out.println("ZOMBIE HORDE IS ATTACKING YOUR BASE !! "+zattack+" strength");
        if(fr.getdefencepoints()>=zattack){
            System.out.println("SUCCESSFULLY DEFENDED THE ATTACK!! ");
            int def_lost = ((int)(Math.random()*100));
            if(def_lost<40){
                def_lost += 50;
            }
            System.out.println("DEFENCE POINTS SPENT :"+def_lost);
            fr.setdefencepoints(fr.getdefencepoints()-def_lost);
            int hp_lost = ((int)(Math.random()*40));
            if(hp_lost <=15){
                hp_lost+=20;
            }
            System.out.println("HP LOST = "+hp_lost);
            p.setHp(p.getHp()-hp_lost);
            int energy_lost = ((int)(Math.random()*30));
            if(energy_lost <=20){
                energy_lost+=10;
            }
            System.out.println("ENERGY SPENT : "+energy_lost);
            p.setEnergy(p.getEnergy()-energy_lost);

            int PP_lost = ((int)(Math.random()*120));
            if(PP_lost<50){
                PP_lost += 40;
            }
            System.out.println("PEACE POINTS LOST : "+PP_lost);
            p.setPP(p.getPP()-PP_lost);
    }
    else{
        System.out.println("NOT ENOUGH ATTACK POINTS !! TO DEFEND YOUR SELF!");
            p.NotisAlive();
    }
}
}
