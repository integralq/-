public class MilkProduct {
    private int shelfLife;        // срок_годности (в сутках)
    private double proteinAmount; // количество_белка (г на 100 г)
    private double fatContent;    // жирность (%)

    // 1. Конструктор по умолчанию
    public MilkProduct() {
        this.shelfLife = 7;
        this.proteinAmount = 3.0;
        this.fatContent = 2.5;
    }

    // 2. Конструктор с частью параметров
    public MilkProduct(int shelfLife, double fatContent) {
        this.shelfLife = shelfLife;
        this.proteinAmount = 3.0; // значение по умолчанию
        this.fatContent = fatContent;
    }

    // 3. Конструктор с полным набором параметров
    public MilkProduct(int shelfLife, double proteinAmount, double fatContent) {
        this.shelfLife = shelfLife;
        this.proteinAmount = proteinAmount;
        this.fatContent = fatContent;
    }

    // Get-методы
    public int getShelfLife() {
        return shelfLife;
    }

    public double getProteinAmount() {
        return proteinAmount;
    }

    public double getFatContent() {
        return fatContent;
    }

    // Метод «Производитель», который переопределяется в производных классах
    public String getManufacturer() {
        return "Общий производитель молочной продукции";
    }
}
