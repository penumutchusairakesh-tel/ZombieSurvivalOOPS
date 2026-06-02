
class Final_Attack {

    public static void Final_attack(Player p , Fortify fr){
        try{
        System.out.println("FINAL DAY : SURVIVE THE MASSIVE HORDE OF ZOMBIES! ");
        int final_attackp = 20000;
        Thread.sleep(1000);
        System.out.println("FINDING IF YOUR TOTAL OF (Defence Points , Attack Points , Peace Points is greater than the offence ");
        System.out.print(fr.getdefencepoints());
        Thread.sleep(500);
        System.out.print(" + "+p.getAtkpoints());
        Thread.sleep(500);
        System.out.print(" + "+p.getPP());
        double total = fr.getdefencepoints() + p.getAtkpoints() + p.getPP();
        Thread.sleep(750);
        System.out.print(" = "+total);
        Thread.sleep(100);
        System.out.println("\nMassive fight taking place");
        Thread.sleep(2000);
        if(total >= final_attackp){
            System.out.println("YOU WINNNNN!!!!!! YOU HAVE SURVIVED THE 7 DAYS !!!");
        }
        else{
            System.out.println("COULDNT GATHER ENOUGH POINTS TO WIN!! **DEAD**");
            p.NotisAlive();
            
        }

        
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}
