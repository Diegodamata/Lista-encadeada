import java.util.List;

public class Main {
    public static void main(String[] args) {

        //Lista encadeada

        //Logica: A lista ela é mais generica que uma pilha e uma fila, pois pode fazer
        //inserção tanto no começo meio ou fim, uma lista ela é dinamica
        //e cada elemento de uma lista é chamado de nó, esse nó tem o valor e a referencia para o outro nó

        //cabeça: é quem contem o ultimo elemento inserido
        //calda: o restante da lista

        //Objetivo, inserir, remover e mostrar lista


        Lista lista = new Lista();

        lista.add(45);
        lista.add(65);
        lista.add(7);
        lista.add(34);

        System.out.println("Imprimento a lista");
        System.out.print(lista.toString());
        System.out.println();
        System.out.println();

        System.out.println("Removendo da lista");
        lista.remove(7);
        System.out.print(lista.toString());
    }
}