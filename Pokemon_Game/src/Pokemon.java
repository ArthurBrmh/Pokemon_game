public class Pokemon {
    private String name;
    private int maxHp;
    //the hp celling never changes in battle
    private int currentHp;
    //hp dropes as the pokemon takes damage battel end when the hp is zero
    private int attack;
    //the amount of damage the pokemon deals
    private int defence;
    //reduces the amount of incoming damage the pokemon receives
    private int speed;
    //decides who goes first

    //Constructor for the pokemon variables
    public Pokemon(String name, int currentHp, int attack ,int defence, int maxHp, int speed){
        this.name = name;
        //gets name from the attributes of the object and assigns it name
        this.currentHp = maxHp;
        //gets current Hp and sets it to max hp
        this.defence = defence;
        this.currentHp = currentHp;
        this.attack = attack;
        this.speed = speed;
    }
}