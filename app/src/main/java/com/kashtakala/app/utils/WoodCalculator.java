package com.kashtakala.app.utils;

public class WoodCalculator {

    // ── Wood types and their cost per sq.ft (₹) ──────────────────────────────
    public static final String[] WOOD_TYPES = {
            "Teak", "Mango Wood", "Plywood (BWR)", "MDF", "Pine"
    };

    public static final double[] WOOD_RATES = {
            450.0,  // Teak
            220.0,  // Mango Wood
            95.0,   // Plywood (BWR)
            70.0,   // MDF
            150.0   // Pine
    };

    // ── Furniture types ───────────────────────────────────────────────────────
    public static final String[] FURNITURE_TYPES = {
            "Wardrobe / Cabinet",
            "Bed Frame",
            "Dining Table",
            "Sofa Frame",
            "Shelf Unit"
    };

    // Standard board size in sq.ft (8ft x 4ft)
    private static final double BOARD_AREA = 32.0;

    // Waste buffer (10%)
    private static final double WASTE_BUFFER = 1.10;

    /**
     * Calculate surface area in sq.ft based on furniture type
     * All dimensions in feet
     */
    public static double calculateArea(String furnitureType, double L, double W, double H) {
        switch (furnitureType) {
            case "Wardrobe / Cabinet":
                // All 6 sides: 2(H×D) + 2(H×W) + (W×D) + top
                return (2 * H * W) + (2 * H * L) + (2 * L * W);

            case "Bed Frame":
                // Platform + headboard + footboard + side rails
                return (L * W) + (2 * H * L) + (2 * H * W);

            case "Dining Table":
                // Top surface + 4 legs (simplified)
                return (L * W) + 4 * (H * 0.1);

            case "Sofa Frame":
                // Seat + arms + back (structural wood only)
                return (L * W) + 2 * (H * 0.5 * W) + (L * H * 0.4);

            case "Shelf Unit":
                // N shelves (assume 4) + 2 side panels
                return 4 * (L * W) + 2 * (H * W);

            default:
                return L * W * 2 + H * L * 2 + H * W * 2;
        }
    }

    /**
     * Calculate number of boards needed (with 10% waste buffer)
     */
    public static int calculateBoards(double areaSqFt) {
        return (int) Math.ceil((areaSqFt * WASTE_BUFFER) / BOARD_AREA);
    }

    /**
     * Calculate total material cost
     */
    public static double calculateMaterialCost(double areaSqFt, int woodIndex) {
        return areaSqFt * WASTE_BUFFER * WOOD_RATES[woodIndex];
    }

    /**
     * Calculate final quote total
     */
    public static double calculateTotal(double materialCost, double labourCost, double profitPercent) {
        double subtotal = materialCost + labourCost;
        double profit = subtotal * (profitPercent / 100.0);
        return subtotal + profit;
    }

    /**
     * Get wood rate by index
     */
    public static double getWoodRate(int index) {
        return WOOD_RATES[index];
    }

    /**
     * Get wood name by index
     */
    public static String getWoodName(int index) {
        return WOOD_TYPES[index];
    }
}
