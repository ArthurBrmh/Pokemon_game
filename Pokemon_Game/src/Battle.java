public class Battle {
    public int calculateDamage(Pokemon attacker, Move move, Pokemon defender){
       int a = attacker.getAttack();
       int d = defender.getDefence();
       int p = move.getPower();

       double damage = ((double) a / d) * p;
       return (int)Math.round(damage);

    }
}
