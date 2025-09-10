package app.rpg;

public class Character {
    private final String name;
    private final Race race;
    private final ClassType classType;
    private final int str, dex, intl;

    public Character(String name, Race race, ClassType classType, int str, int dex, int intl) {
        this.name = name;
        this.race = race;
        this.classType = classType;
        this.str = str;
        this.dex = dex;
        this.intl = intl;
    }

    public String getName() { return name; }
    public Race getRace() { return race; }
    public ClassType getClassType() { return classType; }
    public int getStr() { return str; }
    public int getDex() { return dex; }
    public int getInt() { return intl; }
}
