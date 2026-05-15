public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        System.out.println("Inserindo nós na árvore");
        arvore.inserir(5); // Raiz
        arvore.inserir(3);
        arvore.inserir(7);
        arvore.inserir(2);
        arvore.inserir(4);
        arvore.inserir(6);
        arvore.inserir(8);
        arvore.inserir(1);

        System.out.println("\nÁrvore atual (Em-ordem):");
        arvore.exibir("Em");

        System.out.println("\nTeste 1: Remover nó folha (8)");
        arvore.remover(8);
        arvore.exibir("Em");

        System.out.println("\nTeste 2: Remover nó com um filho (2)");
        arvore.remover(2);
        arvore.exibir("Em");

        System.out.println("\nTeste 3: Remover nó com dois filhos (3)");
        arvore.remover(3);
        arvore.exibir("Em");

        System.out.println("\nTeste 4: Remover a raiz (5)");
        arvore.remover(5);
        arvore.exibir("Em");

        System.out.println("\nTeste 5: Valor que não existe (99)");
        arvore.remover(99);
        
        System.out.println("\nÁrvore final (Pós-ordem):");
        arvore.exibir("Pos");
    }
}
