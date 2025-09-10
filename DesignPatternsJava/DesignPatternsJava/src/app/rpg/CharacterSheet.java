package app.rpg;

public class CharacterSheet {
    private final Character c;

    public CharacterSheet(Character c) {
        this.c = c;
    }

    public String render() {
        return "FICHA DE PERSONAGEM\n"
             + "Nome: " + c.getName() + "\n"
             + "Raça: " + c.getRace() + "\n"
             + "Classe: " + c.getClassType() + "\n"
             + "Atributos:\n"
             + "  Força: " + c.getStr() + "\n"
             + "  Destreza: " + c.getDex() + "\n"
             + "  Inteligência: " + c.getInt() + "\n";
    }
}
