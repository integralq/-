public class WriterInfo {
    public static void printInfo(DairyProduct product) {
        System.out.println("=== Класс: " + product.getClass().getSimpleName() + " ===");
        System.out.println("Производитель: " + product.getManufacturer());
        System.out.println("Срок годности: " + product.getShelfLife() + " сут.");
        System.out.println("Количество белка: " + product.getProteinAmount() + " г");
        System.out.println("Жирность: " + product.getFatContent() + "%");

        if (product instanceof Yogurt y) {
            System.out.println("Вкусовая добавка: " + y.getFlavorAdditive());
            System.out.println("Объем тары: " + y.getContainerVolume() + " мл");
            System.out.println("Термизированный: " + (y.isThermized() ? "Да" : "Нет"));
        } else if (product instanceof CottageCheese c) {
            System.out.println("Масса: " + c.getWeight() + " г");
            System.out.println("Зернистость: " + c.getGraininess());
        } else if (product instanceof Kefir k) {
            System.out.println("Количество бифидобактерий: " + k.getBifidobacteriaCount() + " КОЕ/г");
        }
        System.out.println();
    }

    public static void printAll(DairyProduct[] products) {
        for (DairyProduct product : products) {
            printInfo(product);
        }
    }
}

