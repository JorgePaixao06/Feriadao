public class App {
    public static void main(String[] args) {
        ListaDupla lista = new ListaDupla();

        lista.inserirNoInicio(5);
        lista.inserirNoFinal(10);
        lista.inserirNoFinal(20);
        lista.inserirNaPosicao(1, 7);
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