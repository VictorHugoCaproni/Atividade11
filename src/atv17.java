public class atv17 {

    private static final int LIMITE = 5;
    private int[] dados;
    private int quantidade;

    public atv17() {
        dados = new int[LIMITE];
        quantidade = 0;
    }

    public void adicionar(int valor) {
        if (quantidade >= LIMITE) {
            System.out.println("Fila cheia!");
            return;
        }
        dados[quantidade] = valor;
        quantidade++;
    }

    public int remover() {
        if (quantidade == 0) {
            System.out.println("Fila vazia!");
            return -1;
        }
        int valor = dados[0];
        for (int i = 0; i < quantidade - 1; i++) {
            dados[i] = dados[i + 1];
        }
        quantidade--;
        return valor;
    }

    public void ultimoElemento() {
        if (quantidade == 0) {
            System.out.println("Fila vazia");
            return;
        }
        int ultimo = dados[quantidade - 1];
        System.out.println("Último elemento da fila: " + ultimo);
    }

    public void exibir() {
        if (quantidade == 0) {
            System.out.println("Fila vazia.");
            return;
        }
        System.out.print("Fila: [ ");
        for (int i = 0; i < quantidade; i++)
            System.out.print(dados[i] + " ");
        System.out.println("]");
    }

    public static void main(String[] args) {
        atv17 fila = new atv17();

        System.out.println("Adicionando elementos: 10, 25, 37, 42, 58\n");
        fila.adicionar(10);
        fila.adicionar(25);
        fila.adicionar(37);
        fila.adicionar(42);
        fila.adicionar(58);
        fila.exibir();
        System.out.println();

        fila.ultimoElemento();
        System.out.println();

        System.out.println(" Removendo alguns elementos\n");
        System.out.println("Removido: " + fila.remover());
        System.out.println("Removido: " + fila.remover());
        fila.exibir();
        System.out.println();

        fila.ultimoElemento();
    }
}
