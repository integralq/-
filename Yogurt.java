public class Yogurt extends DairyProduct {
    private String flavorAdditive;  // вкусовая_добавка
    private double containerVolume; // объем_тары (мл)
    private boolean thermized;      // термизированность

    // 1. Конструктор по умолчанию
    public Yogurt() {
        super();
        this.flavorAdditive = "Без добавок";
        this.containerVolume = 150.0;
        this.thermized = false;
    }

    // 2. Конструктор с частью параметров
    public Yogurt(int shelfLife, double fatContent, String flavorAdditive) {
        super(shelfLife, fatContent);
        this.flavorAdditive = flavorAdditive;
        this.containerVolume = 200.0;
        this.thermized = false;
    }

    // 3. Конструктор с полным набором параметров
    public Yogurt(int shelfLife, double proteinAmount, double fatContent,
                  String flavorAdditive, double containerVolume, boolean thermized) {
        super(shelfLife, proteinAmount, fatContent);
        this.flavorAdditive = flavorAdditive;
        this.containerVolume = containerVolume;
        this.thermized = thermized;
    }

    // Get-методы
    public String getFlavorAdditive() {
        return flavorAdditive;
    }

    public double getContainerVolume() {
        return containerVolume;
    }

    public boolean isThermized() {
        return thermized;
    }

    @Override
    public String getManufacturer() {
        return "ООО «Молочный край» (цех кисломолочных десертов)";
    }
}



