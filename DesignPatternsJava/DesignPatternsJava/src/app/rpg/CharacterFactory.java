package app.rpg;

public class CharacterFactory {
    public static Character of(String name, Race race, ClassType clazz, int str, int dex, int intl) {
        return new Character(name, race, clazz, str, dex, intl);
    }
}
