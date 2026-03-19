public class Main {
    public static void main(String[] args) {


        Elevador elevador = new Elevador(5);


        elevador.mostrarAndarAtual();
        elevador.mostrarPorta();
        elevador.abrirPorta();
        elevador.mostrarPorta();
        elevador.subir();
        elevador.fecharPorta();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();


        elevador.mostrarPorta();
        elevador.descer();
        elevador.mostrarAndarAtual();


        elevador.mostrarPorta();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.mostrarAndarAtual();


        elevador.mostrarPorta();
        elevador.abrirPorta();
        elevador.mostrarPorta();
    }
}
