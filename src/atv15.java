public class atv15 {

    private static final int LIMITE = 5;
    private int[] dados;
    private int quantidade;

    public atv15() {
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

    public boolean contem(int valor) {
        for (int i = 0; i < quantidade; i++) {
            if (dados[i] == valor)
                return true;
        }
        return false;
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
        atv15 fila = new atv15();

        fila.adicionar(10);
        fila.adicionar(25);
        fila.adicionar(37);
        fila.adicionar(42);
        fila.exibir();
        System.out.println();

        int[] valores = {25, 99, 10, 0, 42};
        for (int v : valores) {
            String resultado = fila.contem(v) ? "encontrado" : "não encontrado";
            System.out.println("contem(" + v + ") → " + resultado);
        }
    }
}