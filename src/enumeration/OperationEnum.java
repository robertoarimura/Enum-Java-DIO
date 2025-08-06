package enumeration;

import java.util.function.BiFunction;

public enum OperationEnum {
    SUM((Double v1, Double v2) -> v1 + v2, "+"),

    SUBTRACTION((Double v1, Double v2) -> v1 - v2, "-"),

    MULTIPLICATION((Double v1, Double v2) -> v1 * v2, "*"),

    DIVISION((Double v1, Double v2) -> v1 / v2, "/");

    private final BiFunction<Double, Double, Double> operation;

    private final String symbol;

    OperationEnum(BiFunction<Double, Double, Double> operation, String symbol) {
        this.operation = operation;
        this.symbol = symbol;
    }

    public BiFunction<Double, Double, Double> getOperation() {
        return operation;
    }

    public String getSymbol() {
        return symbol;
    }
}
