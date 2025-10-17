public class App {
    public static void main(String[] args) {
        ListaSimples lista = new ListaSimples();

        lista.inserirNoInicio(10);
        lista.inserirNoFinal(20);
        lista.inserirNoFinal(30);
        lista.inserirNaPosicao(1, 15);
        lista.exibir();

        System.out.println("Tamanho: " + lista.tamanho());

        lista.removerNoInicio();
        lista.exibir();

        lista.removerNoFinal();
        lista.exibir();

        lista.removerNaPosicao(0);
        lista.exibir();

        System.out.println("Tamanho final: " + lista.tamanho());
    }
}