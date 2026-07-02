public class Battle {
    double [][] chart = new double[5][5];
    // a chart array that stores the effectiveness of every attack against a defence like electricity will work against water but might not work properly against grass
    // attack/ type is stored in the row and defence in the column
    public Battle(){
        for (int row = 0; row < 5; row++){
            for (int col = 0; col <5; col++){
                chart[row][col] = 1.0;
                // created a loop to loop through all the elements in the chart array and set all the values to 1
            }
        }
        chart[1][3] = 2.0;
        chart[1][2] = 0.5;
        chart[2][1] = 2.0;
        chart[2][3] = 0.5;
        chart[3][2] = 2.0;
        chart[3][1] = 0.5;
        chart[4][2] = 2.0;
        chart[4][3] = 0.5;
        // fire 1 attacking grass 3
    }
    public int calculateDamage(Pokemon attacker, Move move, Pokemon defender){
       int a = attacker.getAttack();
       int d = defender.getDefence();
       int p = move.getPower();
       double multiplier = chart[move.getType().ordinal()][defender.getPrimaryType().ordinal()];
       //double for the multiplier using the chart look up table

       double damage = (((double) a / d) * p) *multiplier;
       return (int)Math.round(damage);
    }
}
