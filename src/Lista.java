public class Lista {

    private No cabeca;

    public void add(int valor){
        No no = new No();
        no.setValor(valor);
        no.setProximo(cabeca);
        cabeca = no;
    }

    //45 -> 65 -> 7 -> 34
    public void remove(int valor){//7
        No atual = cabeca;
        No anterior = null;

        while (atual != null && atual.getValor() != valor){
            anterior = atual;
            atual = atual.getProximo();
        }

        if(atual != null){
            anterior.setProximo(atual.getProximo());
        }
    }


    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();

        No percorerLista = cabeca;

        while (percorerLista != null){
            sb.append(percorerLista.getValor() + " ");
            percorerLista = percorerLista.getProximo();
        }

        return sb.toString();
    }
}
