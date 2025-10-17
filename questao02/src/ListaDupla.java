class ListaDupla {
    private NoDuplo inicio;
    private NoDuplo fim;

    public ListaDupla() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirNoInicio(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirNoFinal(int valor) {
        NoDuplo novo = new NoDuplo(valor);
        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    public void inserirNaPosicao(int pos, int valor) {
        if (pos <= 0) {
            inserirNoInicio(valor);
            return;
        }

        NoDuplo aux = inicio;
        for (int i = 0; i < pos - 1 && aux != null; i++) {
            aux = aux.proximo;
        }

        if (aux == null || aux.proximo == null) {
            inserirNoFinal(valor);
        } else {
            NoDuplo novo = new NoDuplo(valor);
            novo.proximo = aux.proximo;
            novo.anterior = aux;
            aux.proximo.anterior = novo;
            aux.proximo = novo;
        }
    }

    public void removerNoInicio() {
        if (inicio == null) return;

        if (inicio.proximo == null) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
    }

    public void removerNoFinal() {
        if (fim == null) return;

        if (fim.anterior == null) {
            inicio = fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
    }

    public void removerNaPosicao(int pos) {
        if (inicio == null) return;

        if (pos == 0) {
            removerNoInicio();
            return;
        }

        NoDuplo aux = inicio;
        for (int i = 0; i < pos && aux != null; i++) {
            aux = aux.proximo;
        }

        if (aux == null) return;

        if (aux.proximo == null) {
            removerNoFinal();
        } else {
            aux.anterior.proximo = aux.proximo;
            aux.proximo.anterior = aux.anterior;
        }
    }

    public int tamanho() {
        int cont = 0;
        NoDuplo aux = inicio;
        while (aux != null) {
            cont++;
            aux = aux.proximo;
        }
        return cont;
    }

    public void exibir() {
        NoDuplo aux = inicio;
        System.out.print("Lista Dupla: ");
        while (aux != null) {
            System.out.print(aux.valor + " ");
            aux = aux.proximo;
        }
        System.out.println();
    }
}
