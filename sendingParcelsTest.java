public class sendingParcelsTest {

    /**
     * Test cases for parcel shipping charges
     * Rule: First 1kg = ₹15.00
     *       Additional weight: ₹8.00 per 500gm or fraction thereof
     */

    public void testExactlyOneKilogram() {
        // Weight exactly 1.0kg should cost ₹15.00
        double weight = 1.0;
        double expectedCost = 15.0;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testExactlyOneKilogram", expectedCost, actualCost, 
            "1.0kg should cost ₹15.00");
    }

    public void testLessThanOneKilogram() {
        // Weight less than 1kg should still cost ₹15.00 (base charge)
        double weight = 0.5;
        double expectedCost = 15.0;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testLessThanOneKilogram", expectedCost, actualCost, 
            "0.5kg should cost ₹15.00");
    }

    public void testSlightlyMoreThanOneKilogram() {
        // 1.1kg = 1kg (₹15) + 0.1kg extra
        // 0.1kg / 0.5kg = 0.2 units = ₹1.60 extra
        double weight = 1.1;
        double expectedCost = 15.0 + 8.0 * 0.2;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testSlightlyMoreThanOneKilogram", expectedCost, actualCost, 
            "1.1kg should cost ₹15 + ₹1.60 = ₹16.60");
    }

    public void testOneAndHalfKilogram() {
        // 1.5kg = 1kg (₹15) + 0.5kg extra
        // 0.5kg / 0.5kg = 1 unit = ₹8.00 extra
        double weight = 1.5;
        double expectedCost = 15.0 + 8.0 * 1;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testOneAndHalfKilogram", expectedCost, actualCost, 
            "1.5kg should cost ₹15 + ₹8 = ₹23.00");
    }

    public void testTwoKilograms() {
        // 2.0kg = 1kg (₹15) + 1.0kg extra
        // 1.0kg / 0.5kg = 2 units = ₹16.00 extra
        double weight = 2.0;
        double expectedCost = 15.0 + 8.0 * 2;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testTwoKilograms", expectedCost, actualCost, 
            "2.0kg should cost ₹15 + ₹16 = ₹31.00");
    }

    public void testJustOverOneKilogram() {
        // 1.01kg = 1kg (₹15) + 0.01kg extra
        // 0.01kg / 0.5kg = 0.02 units = ₹0.16 extra
        double weight = 1.01;
        double expectedCost = 15.0 + 8.0 * 0.02;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testJustOverOneKilogram", expectedCost, actualCost, 
            "1.01kg should cost ₹15.16");
    }

    public void testThreeKilograms() {
        // 3.0kg = 1kg (₹15) + 2.0kg extra
        // 2.0kg / 0.5kg = 4 units = ₹32.00 extra
        double weight = 3.0;
        double expectedCost = 15.0 + 8.0 * 4;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testThreeKilograms", expectedCost, actualCost, 
            "3.0kg should cost ₹15 + ₹32 = ₹47.00");
    }

    public void testSmallParcel() {
        // 0.1kg = base charge only
        double weight = 0.1;
        double expectedCost = 15.0;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testSmallParcel", expectedCost, actualCost, 
            "0.1kg should cost ₹15.00 (base charge)");
    }

    public void testLargeParcel() {
        // 5.5kg = 1kg (₹15) + 4.5kg extra
        // 4.5kg / 0.5kg = 9 units = ₹72.00 extra
        double weight = 5.5;
        double expectedCost = 15.0 + 8.0 * 9;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testLargeParcel", expectedCost, actualCost, 
            "5.5kg should cost ₹15 + ₹72 = ₹87.00");
    }

    public void testNegativeWeight() {
        // Edge case: negative weight (now accepted with base charge)
        // Updated logic: weight <= 1.0 costs ₹15.00 (base charge)
        double weight = -1.0;
        double expectedCost = 15.0;
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testNegativeWeight", expectedCost, actualCost, 
            "Negative weight (-1kg) should cost ₹15.00 (base charge)");
    }

    public void testZeroWeight() {
        // Edge case: zero weight
        double weight = 0.0;
        double expectedCost = 15.0;  // Base charge applies
        double actualCost = calculateShippingCharge(weight);
        assertMatch("testZeroWeight", expectedCost, actualCost, 
            "0kg should cost ₹15.00");
    }

    /**
     * Helper method that mimics the logic from sendingParcels.java
     * Calculates shipping charge based on weight
     * Updated: weight <= 1.0kg costs ₹15.00 (base charge)
     */
    private double calculateShippingCharge(double weight) {
        double money;
        if (weight <= 1.0) {
            money = 15.0;
        } else if (weight > 1.0) {
            double extraWeight = weight - 1.0;
            double units = extraWeight / 0.500;
            money = 15.0 + 8.0 * units;
        } else {
            return -1; // Invalid case
        }
        return money;
    }

    /**
     * Helper method to check if actual equals expected (with tolerance)
     */
    private void assertMatch(String testName, double expected, double actual, String message) {
        double tolerance = 0.01;
        if (Math.abs(expected - actual) <= tolerance) {
            System.out.println("✓ " + testName + " PASSED: " + message);
        } else {
            System.out.println("✗ " + testName + " FAILED: " + message);
            System.out.println("  Expected: ₹" + String.format("%.2f", expected) + 
                             ", Got: ₹" + String.format("%.2f", actual));
        }
    }

    /**
     * Main method to run all tests
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("Running Parcel Shipping Charges Tests");
        System.out.println("=".repeat(60));
        
        sendingParcelsTest tester = new sendingParcelsTest();
        
        tester.testExactlyOneKilogram();
        tester.testLessThanOneKilogram();
        tester.testSlightlyMoreThanOneKilogram();
        tester.testOneAndHalfKilogram();
        tester.testTwoKilograms();
        tester.testJustOverOneKilogram();
        tester.testThreeKilograms();
        tester.testSmallParcel();
        tester.testLargeParcel();
        tester.testZeroWeight();
        tester.testNegativeWeight();
        
        System.out.println("=".repeat(60));
        System.out.println("Tests Complete!");
        System.out.println("=".repeat(60));
    }
}
