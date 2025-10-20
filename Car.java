public class Car {
    // id, Марка, Модель, Год выпуска, Цвет, Цена, Регистрационный номер
    private int id;
    private String company;
    private String model;
    private int year;
    private String color;
    private int cost;
    private int regNum;
    Car(int id, String company, String model, int year, String color, int cost, int regNum){
        this.id = id;
        this.company = company;
        this.model = model;
        this.year = year;
        this.color = color;
        this.cost = cost;
        this.regNum = regNum;
    }
    // getters
    public int getYear(){
        return year;
    }
    public int getCost(){
        return cost;
    }
    public int getId(){
        return id;
    }
    public int getRegNum(){
        return regNum;
    }
    public String getModel(){
        return model;
    }
    public String getColor(){
        return color;
    }
    public String getCompany(){
        return company;
    }
    // setters
    public void setId(int id){
        this.id = id;
    }
    public void setCompany(String company){
        this.company = company;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setYear(int year){
        this.year = year;
    }
    public void setColor(String color){
        this.color = color;
    }
    public void setCost(int cost){
        this.cost = cost;
    }
    public void setRegNum(int regNum){
        this.regNum = regNum;
    }
}
