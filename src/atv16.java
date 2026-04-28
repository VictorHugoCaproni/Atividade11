public class atv16 {

    private static class Node {
        int valor;
        Node proximo;

        Node(int valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    private Node inicio;
    private int quantidade;

    public atv16() {
        inicio = null;
        quantidade = 0;
    }

    public void adicionar(int valor) {
        Node novo = new Node(valor);
        
        if (inicio == null) {
            inicio = novo;
        } else {
            Node temp = inicio;
            while (temp.proximo != null) {
                temp = temp.proximo;
            }
            temp.proximo = novo;
        }
        quantidade++;
    }

    public int remover() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return -1;
        }
        int valor = inicio.valor;
        inicio = inicio.proximo;
        quantidade--;
        return valor;
    }

    public int buscar(int valor) {
        Node temp = inicio;
        int posicao = 0;

        while (temp != null) {
            if (temp.valor == valor)
                return posicao;
            temp = temp.proximo;
            posicao++;
        }
        return -1;
    }

    public void exibir() {
        if (inicio == null) {
            System.out.println("Fila vazia.");
            return;
        }
        
        System.out.print("Fila: [ ");
        Node temp = inicio;
        while (temp != null) {
            System.out.print(temp.valor);
            if (temp.proximo != null) System.out.print(" → ");
            temp = temp.proximo;
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) {
        atv16 fila = new atv16();

        fila.adicionar(10);
        fila.adicionar(25);
        fila.adicionar(37);
        fila.adicionar(42);
        fila.adicionar(58);

        fila.exibir();
        System.out.println();

        int[] valores = {10, 37, 58, 99};
        for (int v : valores) {
            int pos = fila.buscar(v);
            if (pos != -1)
                System.out.println("buscar(" + v + ") → encontrado na posição " + pos);
            else
                System.out.println("buscar(" + v + ") → não encontrado");
        }
    }
}