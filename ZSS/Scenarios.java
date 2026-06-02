


class Scenarios {
    //Scenarios has Player , both can exsist independently , inheritance cus i have to re write in every class if it is interface , one use


    public void increaseScene(Player P){
        checker(P);
    }
    public void decreaseEnergy(Player P,int dec){
        if(P.getEnergy()>0){
            P.setEnergy(P.getEnergy()-dec);
        }
    }
    public void checker(Player P){
        P.incscenecounter();
        if(P.getscenecounter()>=3){
            P.setSceneCounter(0);
            System.out.println("3 Scenarios done for the day !!\n"+P.getDaycounter()+" DAY ENEDED!");
            P.incDayCounter();
            System.out.println("======== DAY : "+P.getDaycounter()+" ========");
        }
    }
    public void HouseAttack(Player P,attacks atk,double poss){
        if(P.getDaycounter()<3){
            return;
        }
        if((Math.random())<poss){
            System.out.println("BE READY THERE IS A ZOMBIE ATTACK ON YOUR FORT");
            atk.Attacks();
        }

    }
}

