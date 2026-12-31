package abhinav.hackdev.co.amortizedanalysis;

import org.junit.Test;

import java.util.ArrayList;

import abhinav.hackdev.co.amortizedanalysis.Model.Entities.CalculateAmortizedGPA;
import abhinav.hackdev.co.amortizedanalysis.Model.Entities.CalculateCGPA;
import abhinav.hackdev.co.amortizedanalysis.Model.Entities.GPAData;

import static org.junit.Assert.assertEquals;

public class CalculatorsTest {
    private static final float TOLERANCE = 0.0001f;
    private final ArrayList<GPAData> semesters = new ArrayList<>();

    @Test
    public void sampleUsesCreditWeightsAndPredictsBothEndsOfTheTable() {
        semesters.add(new GPAData(9.4f, 24, 1));
        semesters.add(new GPAData(9.3f, 26, 2));
        semesters.add(new GPAData(9.2f, 24, 3));
        semesters.add(new GPAData(9.0f, 24, 4));

        assertEquals(9.2265f, new CalculateCGPA(semesters).getCGPA(), TOLERANCE);
        CalculateAmortizedGPA estimate = new CalculateAmortizedGPA(semesters);
        assertEquals(7.6125f, estimate.getMinPredictedGPA(16), TOLERANCE);
        assertEquals(8.1778f, estimate.getMinPredictedGPA(27), TOLERANCE);
    }

    @Test
    public void evenTheLargestLoadCanRequireMoreThanTen() {
        semesters.add(new GPAData(8.2f, 23, 1));
        semesters.add(new GPAData(8.6f, 25, 2));

        CalculateAmortizedGPA estimate = new CalculateAmortizedGPA(semesters);
        assertEquals(10.05185f, estimate.getMinPredictedGPA(27), TOLERANCE);
        for (int n = 16; n <= 27; n++) {
            assertEquals(9 + 48 * (9 - 403.6f / 48) / n, estimate.getMinPredictedGPA(n), TOLERANCE);
        }
    }

    @Test
    public void atTargetEveryCreditLoadRequiresNine() {
        semesters.add(new GPAData(8.5f, 20, 1));
        semesters.add(new GPAData(10, 10, 2));

        CalculateAmortizedGPA estimate = new CalculateAmortizedGPA(semesters);
        for (int n = 16; n <= 27; n++) {
            assertEquals(9, estimate.getMinPredictedGPA(n), TOLERANCE);
        }
    }

    @Test
    public void recalculationCountsEachSemesterOnce() {
        semesters.add(new GPAData(8, 20, 1));
        CalculateCGPA calculator = new CalculateCGPA(semesters);
        assertEquals(8, calculator.getCGPA(), TOLERANCE);
        assertEquals(8, calculator.getCGPA(), TOLERANCE);

        semesters.add(new GPAData(10, 20, 2));
        assertEquals(9, calculator.getCGPA(), TOLERANCE);
    }
}
