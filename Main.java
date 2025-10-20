import java.util.ArrayList;
import java.util.Objects;

public class Main {
    public static void main(String[]args){
        Car[] cars = {
                new Car(1, "Ferrari", "panamera", 2000, "Red", 23000000, 4049),
                new Car(2, "Ferrari", "rogaga", 2030, "Blue", 24000000, 4048)
        };
        Car[] testcars1 = getCarByBrand(cars,"Ferrari");
        for(int i = 0; i < testcars1.length;i++){
            System.out.println(testcars1[i] + "\n");
        }
    }
    public static Car[] getCarByBrand(Car[] cars, String brand){
        int count = 0;
        for(int i = 0; i < cars.length; i++){
            if (Objects.equals(cars[i].getCompany(), brand)){
                count++;
            }
        }
        Car[] carsToReturn = new Car[count];
        for(int i = 0; i < count; i++){
            if (Objects.equals(cars[i].getCompany(), brand)){
                carsToReturn[i] = cars[i];
            }
        }
        return carsToReturn;
    }
}
