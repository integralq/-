public class Kefir extends DairyProduct {
    private long bifidobacteriaCount; // количество_бифидобактерий (КОЕ/г)

    // 1. Конструктор по умолчанию
    public Kefir() {
        super(7, 3.0, 2.5);
        this.bifidobacteriaCount = 1_000_000L;
    }

    // 2. Конструктор с частью параметров
    public Kefir(int shelfLife, double fatContent, long bifidobacteriaCount) {
        super(shelfLife, fatContent);
        this.bifidobacteriaCount = bifidobacteriaCount;
    }

    // 3. Конструктор с полным набором параметров
    public Kefir(int shelfLife, double proteinAmount, double fatContent, long bifidobacteriaCount) {
        super(shelfLife, proteinAmount, fatContent);
        this.bifidobacteriaCount = bifidobacteriaCount;
    }

    // Get-метод
    public long getBifidobacteriaCount() {
        return bifidobacteriaCount;
    }

    @Override
    public String getManufacturer() {
        return "ЗАО «Здоровье» (линия биопродуктов)";
    }
}


