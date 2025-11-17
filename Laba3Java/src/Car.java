import java.time.LocalDate;

public class Car {
    // Свойства
    private String nameCar;
    private int year;
    private double price;
    private String complect;
    private String country;
    private LocalDate sale;
    private String fullName;

    // Конструктор
    public Car (String nameCar, int year, double price, String complect,
               String country, LocalDate sale, String fullName) {
        this.nameCar = nameCar;
        this.year = year;
        this.price = price;
        this.complect = complect;
        this.country = country;
        this.sale = sale;                //this.saleDate = LocalDate.now();
        this.fullName = fullName;
    }

    public String getNameCar() {
        return nameCar;
    }

    public void setName(String nameCar) {
        this.nameCar = nameCar;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getComplect() {
        return complect;
    }

    public void setComplect(String complect) {
        this.complect = complect;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LocalDate getSale() {
        return sale;
    }

    public void setSale(LocalDate sale) {
        this.sale = sale;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return "Информация о продаже автомобиля:\n" +
                "Марка: " + nameCar + "\n" +
                "Год выпуска: " + year + "\n" +
                "Цена: " + price + "\n" +
                "Комплектация: " + complect + "\n" +
                "Страна производитель: " + country + "\n" +
                "Дата продажи: " + sale.toString() + "\n" +
                "ФИО покупателя: " + fullName;
    }

    public static void main(String[] args) {
        Car car = new Car("Лада", 2015, 4000000.00,
                "Полная ", "Россия",
                LocalDate.of(2025, 4, 19),          //можно сменить на автофикс даты
                "Иванов Иван Иванович");                                   // тогда car.printSaleInfo();
        System.out.println(car);
    }
}