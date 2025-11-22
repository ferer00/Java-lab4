package example;


public class Main {

    public static void main(String[] args) {

        try {
            StringBuffer input = new StringBuffer(
                    "Java is a powerful programming language.  " +
                            "It   is widely used in   software   development. " +
                            "Many developers love Java for its portability!"
            );

            Executor executor = new Executor();
            StringBuffer result = executor.run(input);

            System.out.println("Початковий текст ");
            System.out.println(input);

            System.out.println("\n Результат (відсортовані слова за кількістю голосних) ");
            System.out.println(result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
