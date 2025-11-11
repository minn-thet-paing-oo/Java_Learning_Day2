class Calculator{

    public int add(int n1,int n2){
        return n1 + n2;
    }
    public int add(int n1,int n2, int n3){
        return n1 + n2 + n3;
    }
    public int add(int n1,int n2, int n3, int n4){
        return n1 + n2 + n3 + n4;
    }
}

class Car {
    private boolean isRunning;

    public Car() {
        this.isRunning = false;
    }

    public void start() {
        if (!isRunning) {
            isRunning = true;
            System.out.println("Car started.");
        } else {
            System.out.println("Car is already running.");
        }
    }

    public void stop() {
        if (isRunning) {
            isRunning = false;
            System.out.println("Car stopped.");
        } else {
            System.out.println("Car is already stopped.");
        }
    }

    public boolean isRunning() {
        return isRunning;
    }
}

public class ObjectAndMethodExample {
    public static void main(String[] args) {
        int num1 = 4;
        int num2 = 5;
        int num3 = 6;
        int num4 = 7;
        Calculator calc = new Calculator();
        int result = calc.add(num1, num2, num3, num4);
        System.out.println("The sum is: " + result);

        // Demonstrate Car class
        Car myCar = new Car();
        myCar.start();
        System.out.println("Is car running? " + myCar.isRunning());
        myCar.stop();
        System.out.println("Is car running? " + myCar.isRunning());
    }
}
