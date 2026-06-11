class FilaDeCaixa {

    // método que mostra todos os clientes presentes na fila
    public static void mostrarFila(String[] cliente, int primeiro, int ultimo) {

        // verifica se a fila está vazia
        if (primeiro > ultimo) {

            System.out.println("Fila vazia!");

        } else {

            for (int i = primeiro; i <= ultimo; i++) {
                System.out.println(cliente[i]);
            }

        }
    }

    public static void main(String args[]) {

        // criação do vetor de tipo String com os clientes da fila do caixa
        String[] cliente = new String[5];

        // colocação de nomes aos clientes em determinados índices do vetor
        cliente[0] = "Wanessa";
        cliente[1] = "Sthefanne";
        cliente[2] = "Jucelino";
        cliente[3] = "Ana";

        // variáveis de controle
        int primeiro = 0;
        int ultimo = 3;

        System.out.println("\nFila atual:");

        // laço em que mostra todos os clientes presentes na fila
        for (int i = primeiro; i <= ultimo; i++) {
            System.out.println(cliente[i]);
        }

        // verifica se existe espaço disponível para adicionar um novo cliente
        if (ultimo < cliente.length - 1) {

            // adiciona uma posição ao final da fila
            ultimo = ultimo + 1;

            // adiciona um novo cliente ao final da fila
            cliente[ultimo] = "Mario";

            System.out.println("\nMario entrou no final da fila.");

        } else {

            System.out.println("\nA fila está cheia, aguarde um pouco");

        }

        // imprime na tela como a fila ficou após a entrada de Mario
        System.out.println("\nFila após a entrada de Mario:");
        mostrarFila(cliente, primeiro, ultimo);

        // mostra que o primeiro cliente da fila está sendo atendido
        System.out.println("\nCliente a ser atendido:");
        System.out.println(cliente[primeiro]);

        // torna o segundo da fila o novo primeiro depois do antigo primeiro ser atendido
        primeiro = primeiro + 1;

        // imprime na tela como a fila ficou depois do atendimento do primeiro cliente
        // e da mudança do segundo se tornando o novo primeiro
        System.out.println("\nFila depois do primeiro atendimento:");
        mostrarFila(cliente, primeiro, ultimo);

    }
}
