package utils;

/**
 * MathUtils provides mathematical utility functions
 * Demonstrates: Static methods, Mathematical operations
 */
public class MathUtils {
    
    // Calculate average
    public double calculateAverage(double total, int count) {
        if (count == 0) {
            return 0.0;
        }
        return total / count;
    }
    
    // Calculate percentage
    public static double calculatePercentage(double value, double total) {
        if (total == 0) {
            return 0.0;
        }
        return (value / total) * 100;
    }
    
    // Round to specified decimal places
    public static double roundToDecimalPlaces(double value, int decimalPlaces) {
        double multiplier = Math.pow(10, decimalPlaces);
        return Math.round(value * multiplier) / multiplier;
    }
    
    // Calculate completion rate
    public double calculateCompletionRate(int completed, int total) {
        return calculatePercentage(completed, total);
    }
    
    // Find maximum value in array
    public static double findMax(double[] values) {
        if (values.length == 0) {
            return 0.0;
        }
        
        double max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }
    
    // Find minimum value in array
    public static double findMin(double[] values) {
        if (values.length == 0) {
            return 0.0;
        }
        
        double min = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) {
                min = values[i];
            }
        }
        return min;
    }
    
    // Validate percentage range (0-100)
    public static boolean isValidPercentage(double value) {
        return value >= 0.0 && value <= 100.0;
    }
    
    // Clamp value between min and max
    public static double clamp(double value, double min, double max) {
        if (value < min) {
            return min;
        } else if (value > max) {
            return max;
        }
        return value;
    }
}
