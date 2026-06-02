
class ScoutPeople extends Scenarios {
    private int dec =90;

    public void Scoutppl(Player p , Fortify fr){
        System.out.println("scouting for people : ");
        int atkInc = 2000;
        int defInc = 2500;
        int ppInc = 100;
        if(p.getEnergy()>100){
            if(Math.random()<0.3){
                System.out.println("FOUND A SURVIVOR!!");
                if(fr.getPeople()<fr.getPplaccom()){
                    fr.setPeople(fr.getPeople()+1);
                    System.out.println("Defence Points increased : "+defInc);
                    fr.setdefencepoints(fr.getdefencepoints()+defInc);
                    defInc += 250;
                    System.out.println("Attack Points increased : "+atkInc);
                    p.setAtkpoints(p.getAtkpoints()+atkInc);
                    atkInc += 300;
                    System.out.println("Protection Points increased : "+ppInc);
                    p.setPP(p.getPP()+atkInc);
                    ppInc+= 30;
                }
                else{
                    System.out.println("Upgrade fort to accomodate more people");
                }
                increaseScene(p);
                decreaseEnergy(p,dec);
            }
            else{
                System.out.println("NO SURVIVORS FOUND");
                increaseScene(p);
                decreaseEnergy(p,dec);
            }

        }
        else{
            System.out.println("Not Enough energy to scout for people!");
        }

    }
}
