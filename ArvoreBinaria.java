public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore Binária criada com sucesso!");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);
        if(estaVazia()) {
            this.raiz = novoNo;
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No atual) {
        if (atual.getConteudo() > novoNo.getConteudo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
            } else {
                inserirRecursivo(novoNo, atual.getEsquerda());
            }
        } else if (atual.getConteudo() == novoNo.getConteudo()) {
            System.out.println("Não é possível informar nós repetidos.");
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
            } else {
                inserirRecursivo(novoNo, atual.getDireita());
            }
        }
    }

    public boolean estaVazia() {
        return this.raiz.getConteudo() == null;
    }

    private void preOrdem(No no) {
        if(no == null) return;
        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if(no == null) return;
        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }

    private void posOrdem(No no) {
        if(no == null) return;
        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    private boolean verificarSeEFolha(No n) {
        return n.getEsquerda() == null && n.getDireita() == null;
    }

    private boolean temApenasUmFilho(No n) {
        return (n.getEsquerda() == null) != (n.getDireita() == null);
    }

    private No pegarFilhoUnico(No n) {
        if (n.getEsquerda() != null) return n.getEsquerda();
        return n.getDireita();
    }

    private No buscarMenor(No atual) {
        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }
        return atual;
    }

    public void remover(Integer valor) {
        if (estaVazia()) {
            System.out.println("Nada para remover, a árvore está vazia!");
            return;
        }
        this.raiz = removerNo(this.raiz, valor);
    }

  private No removerNo(No atual, Integer valor) {
        if (atual == null) {
            System.out.println("Valor " + valor + " não encontrado.");
            return null;
        }

        if (valor < atual.getConteudo()) {
            atual.setEsquerda(removerNo(atual.getEsquerda(), valor));
        } else if (valor > atual.getConteudo()) {
            atual.setDireita(removerNo(atual.getDireita(), valor));
        } else {
            return tratarCasos(atual);
        }
        return atual;
    }

    private No tratarCasos(No noARemover) {
        if (verificarSeEFolha(noARemover)) {
            System.out.println("Removendo nó folha");
            return null;
        }

        if (temApenasUmFilho(noARemover)) {
            System.out.println("Removendo nó com um filho");
            return pegarFilhoUnico(noARemover);
        }

        System.out.println("Removendo nó com dois filhos");
        return removerComDoisFilhos(noARemover);
    }

    private No removerComDoisFilhos(No n) {
        No sucessor = buscarMenor(n.getDireita());
        n.setConteudo(sucessor.getConteudo());
        n.setDireita(removerNo(n.getDireita(), sucessor.getConteudo()));
        return n;
    }

    public void exibir(String percurso) {
        switch (percurso){
            case("Pre"): preOrdem(this.raiz); break;
            case("Em"): emOrdem(this.raiz); break;
            case("Pos"): posOrdem(this.raiz); break;
        }
    }
}