package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NormalizationStrategyTest {

    @Test
    void minMaxNormalizesVector() {
        double[] result = new MinMaxNormalization().normalize(new double[]{10, 20, 30});

        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 0.000001);
    }

    @Test
    void minMaxDoesNotModifyInput() {
        double[] values = {2, 4, 6};

        new MinMaxNormalization().normalize(values);

        assertArrayEquals(new double[]{2, 4, 6}, values);
    }

    @Test
    void meanCenteringCentersVector() {
        double[] result = new MeanCenteringNormalization().normalize(new double[]{10, 20, 30});

        assertArrayEquals(new double[]{-10.0, 0.0, 10.0}, result, 0.000001);
    }

    @Test
    void meanCenteringDoesNotModifyInputAndRejectsNull() {
        double[] values = {1, 2, 3};

        double[] result = new MeanCenteringNormalization().normalize(values);

        assertArrayEquals(new double[]{-1.0, 0.0, 1.0}, result, 0.000001);
        assertArrayEquals(new double[]{1, 2, 3}, values);
        assertThrows(IllegalArgumentException.class,
                () -> new MeanCenteringNormalization().normalize(null));
    }

    @Test
    void featureProcessorCanReplaceNormalizationStrategy() {
        double[] values = {10, 20, 30};
        FeatureProcessor processor =
                new FeatureProcessor(new MinMaxNormalization());
        assertArrayEquals(new double[]{0.0, 0.5, 1.0},
                processor.process(values), 0.000001);

        processor = new FeatureProcessor(new MeanCenteringNormalization());
        assertArrayEquals(new double[]{-10.0, 0.0, 10.0},
                processor.process(values), 0.000001);
    }
}
