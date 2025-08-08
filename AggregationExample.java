class Engine {
    String engineDetails;

    Engine(String engineDetails) {
        this.engineDetails = engineDetails;
    }

    public void disp1() {
        System.out.println("Engine condition: " + engineDetails);
    }
}

class Sample {
    private Engine eng;   // Aggregation: Engine passed from outside
    String carName, model;

    Sample(String carName, String model, Engine eng) {
        this.carName = carName;
        this.model = model;
        this.eng = eng;  // Engine object is assigned, not created here
    }

    public void display() {
        System.out.println("Car name: " + carName);
        System.out.println("Model: " + model);
        eng.disp1();
    }
}

public class AggregationExample {
    public static void main(String[] args) {
        Engine e1 = new Engine("Well maintained");
        Sample s1 = new Sample("Bolero", "ZLX", e1);  // Engine passed to Sample
        s1.display();
    }
}
