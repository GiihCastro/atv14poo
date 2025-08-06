public class Usuario {
    
    private static int contadorDeInstancias = 0;

    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
        contadorDeInstancias++; // Incrementa o contador da CLASSE.
        System.out.println(">> Objeto '" + this.nome + "' criado.");
    }

    public static int getContador() {
        return contadorDeInstancias;
    }

    public String getNome() {
        return this.nome;
    }

    // --- Classe Main para Teste ---
    public static void main(String[] args) {

        System.out.println("--- Iniciando o Programa ---");
        System.out.println("Número de usuários antes de criar qualquer instância: " + Usuario.getContador());
        System.out.println("--------------------------------------------------");

        Usuario usuario1 = new Usuario("Ana");
        Usuario usuario2 = new Usuario("Bruno");

        System.out.println("--------------------------------------------------");
        System.out.println("Número atual de usuários: " + Usuario.getContador());
        System.out.println("--------------------------------------------------");

        Usuario usuario3 = new Usuario("Carla");
        Usuario usuario4 = new Usuario("Daniel");

        System.out.println("--------------------------------------------------");
        System.out.println("RESULTADO FINAL: O total de objetos 'Usuario' criados foi: " + Usuario.getContador());
        System.out.println("--------------------------------------------------");
    }
}