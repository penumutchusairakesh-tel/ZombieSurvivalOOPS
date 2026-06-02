class Display {

    public static void DispStats(Player p, Fortify fr){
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
            int day = p.getDaycounter();
            System.out.printf(
    "\n=== GAME STATUS ===%nHP: %.1f%nEnergy: %.1f%nDefense Points: %.1f%nFort Level: %d%nFort Capacity: %d%nPeople in Fort: %d%nProtection Points: %.1f%nAttack Points: %.1f%nFood: %d%nWood: %.1f%nDay: %d%n",
    hp, eneergy, defp, level, ppl_accom, ppl, pp, atkp, food, wood, day
);           
        }

}
