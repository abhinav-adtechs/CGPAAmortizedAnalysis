package abhinav.hackdev.co.amortizedanalysis.Model.Entities;

import java.util.ArrayList;

public class CalculateCGPA {

    public ArrayList<GPAData> gpaDataArrayList ;
    public float finalCGPA = 0 ;
    public int totalCredits = 0 ;

    public CalculateCGPA(ArrayList<GPAData> gpaDataArrayList) {
        this.gpaDataArrayList = gpaDataArrayList ;
    }

    public float getCGPA() {
        float gradePoints = 0;
        totalCredits = 0;
        for (GPAData semester : gpaDataArrayList) {
            gradePoints += semester.getSemGPA() * semester.getSemCreds();
            totalCredits += semester.getSemCreds();
        }
        finalCGPA = gradePoints / totalCredits;
        return finalCGPA;
    }
}
