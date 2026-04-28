public class atv21 {

    private static class Node {
        int valor;
        Node proximo;

        Node(int valor) {
            this.valor = valor;
            this.proximo = null;
        }
    }

    private Node topo;
    private int quantidade;

    public atv21() {
        topo = null;
        quantidade = 0;
    }

    public void empilhar(int valor) {
        Node novo = new Node(valor);
        novo.proximo = topo;
        topo = novo;
        quantidade++;
    }

    public int desempilhar() {
        if (topo == null) {
            System.out.println("Pilha vazia!");
            return -1;
        }
        int valor = topo.valor;
        topo = topo.proximo;
        quantidade--;
        return valor;
    }

    public void mostrarTopo() {
        if (topo == null) {
            System.out.println("Pilha vazia! Não há topo.");
            return;
        }
        System.out.println("Topo da pilha: " + topo.valor);
    }

    public void exibir() {
        if (topo == null) {
            System.out.println("Pilha vazia.");
            return;
        }
        
        System.out.print("Pilha: [ ");
        Node temp = topo;
        while (temp != null) {
            System.out.print(temp.valor);
            if (temp.proximo != null) System.out.print(" → ");
            temp = temp.proximo;
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) {
        atv21 pilha = new atv21();


        System.out.println("Pilha inicial (vazia)\n");
        pilha.exibir();
        pilha.mostrarTopo();
        System.out.println();

        System.out.println("Empilhando: 10, 25, 37, 42\n");
        pilha.empilhar(10);
        pilha.empilhar(25);
        pilha.empilhar(37);
        pilha.empilhar(42);
        pilha.exibir();
        pilha.mostrarTopo();
        System.out.println();

        System.out.println("Empilhando mais um valor: 99\n");
        pilha.empilhar(99);
        pilha.exibir();
        pilha.mostrarTopo();
        System.out.println();

        System.out.println("Desempilhando um valor\n");
        System.out.println("Removido: " + pilha.desempilhar());
        pilha.exibir();
        pilha.mostrarTopo();
        System.out.println();

        System.out.println("Desempilhando mais dois valores\n");
        System.out.println("Removido: " + pilha.desempilhar());
        System.out.println("Removido: " + pilha.desempilhar());
        pilha.exibir();
        pilha.mostrarTopo();
    }
}
