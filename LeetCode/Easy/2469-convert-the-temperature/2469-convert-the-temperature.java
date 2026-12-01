class Solution {
    public double[] convertTemperature(double c) {
        double f = 1.8*c + 32;
        double k = 273.15 +c;

        return new double[]{k,f};
    }
}