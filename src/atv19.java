public class atv19 {

    private int[] pilha;
    private int topo;

    public atv19() {
        pilha = new int[50];
        topo = -1;
    }

    public void empilhar(int valor) {
        if (topo < pilha.length - 1) {
            topo++;
            pilha[topo] = valor;
        }
    }

    public int desempilhar() {
        if (topo >= 0) {
            int valor = pilha[topo];
            topo--;
            return valor;
        }
        return -1;
    }

    public boolean pilhaVazia() {
        return topo == -1;
    }

    public void converterDecimalParaBase(int numero, int base) {
        if (numero == 0) {
            System.out.println("Número em base " + base + ": 0");
            return;
        }

    
        topo = -1;

        
        int temp = numero;
        while (temp > 0) {
            int resto = temp % base;
            empilhar(resto);
            temp = temp / base;
        }


        System.out.print("Número " + numero + " em base " + base + ": ");
        while (!pilhaVazia()) {
            System.out.print(desempilhar());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        atv19 conversor = new atv19();

        System.out.println("CONVERSOR DE DECIMAL PARA BASE\n");

        int numero = 25;

        System.out.println("Convertendo o número: " + numero + "\n");

        for (int base = 2; base <= 8; base++) {
            conversor.converterDecimalParaBase(numero, base);
        }

        System.out.println("\nTestando com outro número\n");
        numero = 100;
        System.out.println("Convertendo o número: " + numero + "\n");

        for (int base = 2; base <= 8; base++) {
            conversor.converterDecimalParaBase(numero, base);
        }
    }
}
