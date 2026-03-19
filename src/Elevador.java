public class Elevador {


    private int andarAtual;
    private int totalAndares;
    private boolean portaAberta;


    // Construtor
    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        this.andarAtual = 0;
        this.portaAberta = false;
    }


    // Abrir a porta
    public void abrirPorta() {
        if (!portaAberta) {
            portaAberta = true;
            System.out.println("Porta aberta.");
        } else {
            System.out.println("A porta está aberta.");
        }
    }


    // Fechar a porta
    public void fecharPorta() {
        if (portaAberta) {
            portaAberta = false;
            System.out.println("Porta fechada.");
        } else {
            System.out.println("A porta está fechada.");
        }
    }


    // Subir
    public void subir() {
        if (portaAberta) {
            System.out.println("Não é possível subir com a porta aberta.");
        } else if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("Subiu para o andar " + andarAtual);
        } else {
            System.out.println("Você está no último andar.");
        }
    }


    // Descer
    public void descer() {
        if (portaAberta) {
            System.out.println("Não é possível descer com a porta aberta.");
        } else if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Desceu para o andar " + andarAtual);
        } else {
            System.out.println("Você já se encontra no andar térreo.");
        }
    }


    // Mostrar estado da porta
    public void mostrarPorta() {
        if (portaAberta) {
            System.out.println("A porta está aberta.");
        } else {
            System.out.println("A porta está fechada.");
        }
    }


    // Mostrar em qual andar o elevador se encontra
    public void mostrarAndarAtual() {
        System.out.println("O andar atual é: " + andarAtual);
    }
}
