public class Main {
    public static void main(String[] args) {
        MilkProduct[] products = {
            // Проверка конструкторов по умолчанию
            new Yogurt(),
            new Curd(),
            new Kefir(),

            // Проверка конструкторов с частью параметров
            new Yogurt(14, 3.2, "Клубника"),
            new Curd(6, 9.0, 350.0),
            new Kefir(10, 1.0, 10_000_000L),

            // Проверка конструкторов с полным набором параметров
            new Yogurt(30, 4.1, 2.5, "Персик-маракуйя", 250.0, true),
            new Curd(5, 18.5, 5.0, 220.0, "Крупнозернистый"),
            new Kefir(7, 3.2, 3.2, 50_000_000L)
        };

        WriterInfo.printAll(products);
    }
}
