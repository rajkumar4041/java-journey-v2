package methodOverloading;

public class Calculator {

    // 1. Same Class
    // 2. Same method name
    // 3. Different parameter
    // 4. Different type of param or number of param must be changed
    // 5. Return type doesn't matter

    public int add(int x, int y) {
        return x + y;
    }

    // param - number of params are changed
    public int add(int x, int y, int q) {
        return x + y + q;
    }

    // double - type is changed here
    public double add(int x,double y){
        return x+y;
    }

}
