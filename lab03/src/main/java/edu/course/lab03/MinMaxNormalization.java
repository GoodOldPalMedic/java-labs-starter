package edu.course.lab03;

public final class MinMaxNormalization implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        validate(values);

        double[] result = values.clone();
        if (values.length == 0) {
            return result;
        }

        double minimum = values[0];
        double maximum = values[0];
        for (double value : values) {
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
        }

        double range = maximum - minimum;
        if (range == 0) {
            for (int i = 0; i < result.length; i++) {
                result[i] = 0;
            }
            return result;
        }

        for (int i = 0; i < result.length; i++) {
            result[i] = (values[i] - minimum) / range;
        }
        return result;
    }

    private void validate(double[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values cannot be null");
        }
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Values must be finite");
            }
        }
    }
}
