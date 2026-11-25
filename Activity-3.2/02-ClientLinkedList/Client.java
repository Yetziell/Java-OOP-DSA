import java.util.LinkedList;

public class Client {
    public static void printNodes(LinkedList<Data> list) {
        int index = 0;

        for (Data person : list) {
            System.out.println("Index: " + index
                    + " | Name: " + person.getName()
                    + " | Age: " + person.getAge());
            index++;
        }
    }

    public static void main(String[] args) {
        LinkedList<Data> list = new LinkedList<>();

        list.addFirst(new Data("Pedrito el Escamoso", 61, 0));
        list.addLast(new Data("Ana Maria Polo", 67, 1));
        list.addLast(new Data("Petraca la Vaca", 27, 2));
        list.addLast(new Data("Georgie Navarro", 62, 3));
        list.addLast(new Data("Pirulo", 49, 4));

        printNodes(list);
    }
}
