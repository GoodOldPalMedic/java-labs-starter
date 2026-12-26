package edu.course.lab03;

public final class FeatureProcessor {

    private final NormalizationStrategy strategy;

    public FeatureProcessor(NormalizationStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Normalization strategy cannot be null");
        }
        this.strategy = strategy;
    }

    public double[] process(double[] values) {
        return strategy.normalize(values);
    }
}
