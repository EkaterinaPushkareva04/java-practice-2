record Temperature(double value, Unit unit) {
    
    enum Unit { CELSIUS, FAHRENHEIT, KELVIN }
    
    public Temperature {
        double kelvin = toKelvin(value, unit);
        if (kelvin < 0) {
            throw new IllegalArgumentException("Температура не может быть ниже абсолютного нуля");
        }
    }
    
    private double toKelvin(double val, Unit u) {
        return switch (u) {
            case CELSIUS -> val + 273.15;
            case FAHRENHEIT -> (val - 32) * 5/9 + 273.15;
            case KELVIN -> val;
        };
    }
    
    public Temperature convertTo(Unit targetUnit) {
        double kelvin = toKelvin(value, unit);
        double result = switch (targetUnit) {
            case CELSIUS -> kelvin - 273.15;
            case FAHRENHEIT -> (kelvin - 273.15) * 9/5 + 32;
            case KELVIN -> kelvin;
        };
        return new Temperature(result, targetUnit);
    }
    
    @Override
    public String toString() {
        String symbol = switch (unit) {
            case CELSIUS -> "°C";
            case FAHRENHEIT -> "°F";
            case KELVIN -> "K";
        };
        return String.format("%.2f %s", value, symbol);
    }
}

enum MathOperation {
    ADD {
        @Override
        public double apply(double a, double b) { return a + b; }
    },
    SUBTRACT {
        @Override
        public double apply(double a, double b) { return a - b; }
    },
    MULTIPLY {
        @Override
        public double apply(double a, double b) { return a * b; }
    },
    DIVIDE {
        @Override
        public double apply(double a, double b) {
            if (b == 0) throw new ArithmeticException("Деление на ноль");
            return a / b;
        }
    };
    
    public abstract double apply(double a, double b);
}

public class RecordEnumDemo {
    public static void main(String[] args) {
        Temperature body = new Temperature(36.6, Temperature.Unit.CELSIUS);
        System.out.println(body);
        System.out.println(body.convertTo(Temperature.Unit.FAHRENHEIT));
        System.out.println(body.convertTo(Temperature.Unit.KELVIN));

        System.out.println();

        double a = 10, b = 3;
        for (MathOperation op : MathOperation.values()) {
            System.out.printf("%s(%g, %g) = %g%n", op.name(), a, b, op.apply(a, b));
        }
    }
}