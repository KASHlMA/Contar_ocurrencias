public class Main {
    public static void main(String[] args) {
        SimpleLinkedList lista = new SimpleLinkedList();
        int numBusqueda = 5;

        lista.add(5);
        lista.add(5);
        lista.add(8);
        lista.add(9);
        lista.add(10);

        System.out.println("Lista:");
        lista.printList();

        int ocurrencias = lista.contarOcurrencias(numBusqueda);

        System.out.println("Numero de ocurrencias del numero " + numBusqueda + " = " + ocurrencias);
    }
}
