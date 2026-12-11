package edu.course.lab03;

public final class MeanCenteringNormalization implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values cannot be null");
        }

        double sum = 0;
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Values must be finite");
            }
            sum += value;
        }

        double[] result = values.clone();
        if (values.length == 0) {
            return result;
        }

        double mean = sum / values.length;
        for (int i = 0; i < result.length; i++) {
            result[i] = values[i] - mean;
        }
        return result;
    }
}
