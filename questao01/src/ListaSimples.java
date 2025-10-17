class ListaSimples {
    private No inicio;

    public ListaSimples() {
        this.inicio = null;
    }

    public void inserirNoInicio(int valor) {
        No novo = new No(valor);
        novo.proximo = inicio;
        inicio = novo;
    }

    public void inserirNoFinal(int valor) {
        No novo = new No(valor);
        if (inicio == null) {
            inicio = novo;
        } else {
            No aux = inicio;
            while (aux.proximo != null) {
                aux = aux.proximo;
            }
            aux.proximo = novo;
        }
    }

    public void inserirNaPosicao(int pos, int valor) {
        if (pos <= 0) {
            inserirNoInicio(valor);
            return;
        }

        No novo = new No(valor);
        No aux = inicio;
        for (int i = 0; i < pos - 1 && aux != null; i++) {
            aux = aux.proximo;
        }

        if (aux == null) {
            inserirNoFinal(valor);
        } else {
            novo.proximo = aux.proximo;
            aux.proximo = novo;
        }
    }

    public void removerNoInicio() {
        if (inicio != null) {
            inicio = inicio.proximo;
        }
    }

    public void removerNoFinal() {
        if (inicio == null) return;
        if (inicio.proximo == null) {
            inicio = null;
            return;
        }

        No aux = inicio;
        while (aux.proximo.proximo != null) {
            aux = aux.proximo;
        }
        aux.proximo = null;
    }

    public void removerNaPosicao(int pos) {
        if (inicio == null) return;
        if (pos == 0) {
            removerNoInicio();
            return;
        }

        No aux = inicio;
        for (int i = 0; i < pos - 1 && aux.proximo != null; i++) {
            aux = aux.proximo;
        }

        if (aux.proximo != null) {
            aux.proximo = aux.proximo.proximo;
        }
    }

    public int tamanho() {
        int cont = 0;
        No aux = inicio;
        while (aux != null) {
            cont++;
            aux = aux.proximo;
        }
        return cont;
    }

    public void exibir() {
        No aux = inicio;
        System.out.print("Lista: ");
        while (aux != null) {
            System.out.print(aux.valor + " ");
            aux = aux.proximo;
        }
        System.out.println();
    }
}
