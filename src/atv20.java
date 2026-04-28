public class atv20 {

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

    public atv20() {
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

    public boolean estaEmOrdenCrescente() {
        if (inicio == null || quantidade == 1) {
            return true;
        }

        Node temp = inicio;
        while (temp.proximo != null) {
            if (temp.valor >= temp.proximo.valor) {
                return false;
            }
            temp = temp.proximo;
        }
        return true;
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
        System.out.println("VERIFICADOR DE ORDEM CRESCENTE\n");

        
        System.out.println("Teste 1: Fila em ordem crescente\n");
        atv20 fila1 = new atv20();
        fila1.adicionar(10);
        fila1.adicionar(20);
        fila1.adicionar(30);
        fila1.adicionar(40);
        fila1.exibir();
        System.out.println("está em ordem crescente? " + fila1.estaEmOrdenCrescente());
        System.out.println();

        
        System.out.println("Teste 2: Fila aleatória\n");
        atv20 fila2 = new atv20();
        fila2.adicionar(10);
        fila2.adicionar(35);
        fila2.adicionar(25);
        fila2.adicionar(40);
        fila2.exibir();
        System.out.println("tá em ordem crescente? " + fila2.estaEmOrdenCrescente());
        System.out.println();

    
    }
}
