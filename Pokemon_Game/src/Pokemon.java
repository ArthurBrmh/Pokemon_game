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
    private Type primaryType;

    //Constructor for the pokemon variables
    public Pokemon(String name,int maxHp ,int attack,int defence , int speed, Type type){
        this.name = name;
        //gets name from the attributes of the object and assigns it name
        this.currentHp = maxHp;
        //gets current Hp and sets it to max hp
        this.attack = attack;
        this.defence = defence;
        this.maxHp = maxHp;
        this.speed = speed;
        this.primaryType = type;

    }
    public int takeDamage(int amount){
        currentHp = currentHp - amount;
        if (currentHp <= 0){currentHp = 0;}
        return currentHp;

    }
    public boolean isFainted(){
        return currentHp <= 0;
    }

    public String getName() {
        return name;
    }
    public int getAttack(){
        return attack;
    }
    public int getMaxHp(){
        return maxHp;
    }
    public Type getPrimaryType(){
        return primaryType;
    }
    public int getDefence(){
        return defence;
    }
    public int getCurrentHp(){
        return currentHp;
    }
    public int getSpeed(){
        return speed;
    }
}