public class Curd extends DairyProduct {
    private double weight;      // масса (г)
    private String graininess;  // зернистость

    // 1. Конструктор по умолчанию
    public Curd() {
        super(5, 16.0, 5.0);
        this.weight = 200.0;
        this.graininess = "Мелкозернистый";
    }

    // 2. Конструктор с частью параметров
    public Curd(int shelfLife, double fatContent, double weight) {
        super(shelfLife, 18.0, fatContent);
        this.weight = weight;
        this.graininess = "Рассыпчатый";
    }

    // 3. Конструктор с полным набором параметров
    public Curd(int shelfLife, double proteinAmount, double fatContent,
                         double weight, String graininess) {
        super(shelfLife, proteinAmount, fatContent);
        this.weight = weight;
        this.graininess = graininess;
    }

    // Get-методы
    public double getWeight() {
        return weight;
    }

    public String getGraininess() {
        return graininess;
    }

    @Override
    public String getManufacturer() {
        return "АО «Фермерские продукты» (творожный комбинат)";
    }
}
