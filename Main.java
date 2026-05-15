public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();

        // Testando a inserção 
        System.out.println("Inserindo nós na árvore");
        arvore.inserir(5); // Raiz
        arvore.inserir(3);
        arvore.inserir(7);
        arvore.inserir(2);
        arvore.inserir(4);
        arvore.inserir(6);
        arvore.inserir(8);
        arvore.inserir(3);
        arvore.inserir(1);

        System.out.println("\nPercurso em ordem (deve estar ordenado):");
        arvore.exibir("Em");

        // Testando a remoção de folha
        System.out.println("\nTeste 1: Remover folha (2)");
        arvore.remover(2);
        arvore.exibir("Em");

        // Testando a remoção de nó com 1 filho
        System.out.println("\nTeste 2: Remover nó com um filho (8)");
        arvore.remover(8);
        arvore.exibir("Em");

        // Testando a remoção de nó com 2 filhos 
        System.out.println("\nTeste 3: Remover nó com dois filhos (3)");
        arvore.remover(3);
        arvore.exibir("Em");

        // Testando remover a raiz (que também tem 2 filhos no meu caso)
        System.out.println("\nTeste 4: Remover a própria raiz (5)");
        arvore.remover(5);
        arvore.exibir("Em");

        // Testando erro
        System.out.println("\nTeste 5: Valor que não existe (99)");
        arvore.remover(99);
        
        System.out.println("\nVerificando estado final da árvore (Pós-ordem):");
        arvore.exibir("Pos");
    }
}
