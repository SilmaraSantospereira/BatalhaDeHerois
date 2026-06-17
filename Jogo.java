public class Jogo {
    public static void main(String[] args) {
        System.out.println("=== BATALHA INICIADA ===\n");

        // Instanciando os personagens e a poção
        Personagem artemis = new Personagem("Artemis", 35, 12, 6);
        Personagem goblin = new Personagem("Goblin", 20, 9, 4);
        Pocao pocaoPequena = new Pocao("Poção Pequena", 10);

        boolean goblinUsouPocao = false;

        // O loop continua enquanto os dois estiverem vivos
        while (artemis.estaVivo() && goblin.estaVivo()) {
            
            // Turno da Artemis
            artemis.atacar(goblin);

            // Verifica se o Goblin foi derrotado antes dele tentar atacar de volta
            if (!goblin.estaVivo()) {
                break; 
            }

            // Turno do Goblin (inteligência para usar a poção ou atacar)
            if (goblin.getVida() <= 14 && !goblinUsouPocao) {
                goblin.usarPocao(pocaoPequena);
                goblinUsouPocao = true; // Gasta o turno se curando
            } else {
                goblin.atacar(artemis);
            }
        }

        System.out.println("=== FIM DA BATALHA ===\n");

        // Identificando o vencedor
        if (artemis.estaVivo()) {
            System.out.println("Vencedor: " + artemis.getNome());
        } else {
            System.out.println("Vencedor: " + goblin.getNome());
        }
    }
}