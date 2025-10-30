// SoilAnalysis.java
public class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;
    private String cropType;

    // Constructor initializing all six fields
    public SoilAnalysis(String farmerId, String districtName, double nitrogenLevel,
                        double phosphorusLevel, double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    // Method to check if nutrient levels are balanced
    public boolean isBalanced() {
        return (nitrogenLevel >= 20 && nitrogenLevel <= 100) &&
                (phosphorusLevel >= 20 && phosphorusLevel <= 100) &&
                (potassiumLevel >= 20 && potassiumLevel <= 100);
    }

    // Method to calculate fertiliser recommendation
    public String calculateFertiliserNeeded() {
        // Check for invalid (zero or negative) values
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading");
        }

        // If balanced, return optimal recommendation
        if (isBalanced()) {
            return "Optimal - maintenance fertiliser only";
        }

        boolean hasDeficient = false;
        boolean hasExcess = false;
        StringBuilder deficient = new StringBuilder();
        StringBuilder excess = new StringBuilder();

        // Check for deficient nutrients
        if (nitrogenLevel < 20) { deficient.append("Nitrogen "); hasDeficient = true; }
        if (phosphorusLevel < 20) { deficient.append("Phosphorus "); hasDeficient = true; }
        if (potassiumLevel < 20) { deficient.append("Potassium "); hasDeficient = true; }

        // Check for excess nutrients
        if (nitrogenLevel > 100) { excess.append("Nitrogen "); hasExcess = true; }
        if (phosphorusLevel > 100) { excess.append("Phosphorus "); hasExcess = true; }
        if (potassiumLevel > 100) { excess.append("Potassium "); hasExcess = true; }

        StringBuilder recommendation = new StringBuilder();

        // Prepare deficiency message
        if (hasDeficient) {
            recommendation.append("Deficient - High application needed for [")
                    .append(deficient.toString().trim())
                    .append("]");
        }

        // Prepare excess message
        if (hasExcess) {
            if (recommendation.length() > 0) recommendation.append(" and ");
            recommendation.append("Reduce [")
                    .append(excess.toString().trim())
                    .append("] application");
        }

        return recommendation.toString();
    }

    // For easy display
    @Override
    public String toString() {
        return "FarmerID: " + farmerId + ", District: " + districtName + ", Crop: " + cropType +
                ", N=" + nitrogenLevel + ", P=" + phosphorusLevel + ", K=" + potassiumLevel;
    }
}
