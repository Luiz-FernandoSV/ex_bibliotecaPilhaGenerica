package br.aluno.LuizFernando.Pilha;

import br.aluno.LuizFernando.No.No;

public class PilhaGenerica<T> {

    private No<T> topo;

    public PilhaGenerica() {
        topo = null;
    }

    public boolean isEmpty() {
        return topo == null;
    }

    public void push(T valor) {
        No<T> elemento = new No<>();
        elemento.dado = valor;
        elemento.proximo = topo;
        topo = elemento;
    }

    public T pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Pilha vazia!");
        }

        T valor = topo.dado;
        topo = topo.proximo;
        return valor;
    }

    public T top() throws Exception {
        if (isEmpty()) {
            throw new Exception("Pilha vazia!");
        }

        return topo.dado;
    }

    public int size() {
        int contador = 0;
        No<T> auxiliar = topo;

        while (auxiliar != null) {
            contador++;
            auxiliar = auxiliar.proximo;
        }

        return contador;
    }
}
