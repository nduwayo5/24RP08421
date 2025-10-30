// FertiliserAdvisorySystem_24RP08421.java
public class FertiliserAdvisorySystem_24RP08421 {
    public static void main(String[] args) {
        // Create SoilAnalysis objects with diverse data
        SoilAnalysis[] samples = {
                new SoilAnalysis("F001", "kirehe", 50, 60, 80, "Maize"),    // Balanced
                new SoilAnalysis("F002", "bugesera", 15, 25, 30, "rice"),  // Deficient
                new SoilAnalysis("F003", "nyagatare", -5, 40, 50, "beans"),   // Invalid
                new SoilAnalysis("F004", "Gicumbi", 120, 80, 90, "Rice"),    // Excess
                new SoilAnalysis("F005", "huye", 25, 18, 110, "rice")   // Mixed (P<20, K>100)
        };

        // Loop through samples and print recommendations
        for (SoilAnalysis sample : samples) {
            try {
                System.out.println("\n" + sample);
                System.out.println("Recommendation: " + sample.calculateFertiliserNeeded());
            } catch (IllegalArgumentException e) {
                System.out.println("Error for " + sample + ": " + e.getMessage());
            }
        }
    }
}

