
package models;
public class PopulationData {
    private String countryCode;
    private long population;

    // Constructor
    public PopulationData(String countryCode, long population) {
        this.countryCode = countryCode;
        this.population = population;
    }

    // Constructor vacío (por si acaso)
    public PopulationData() {
    }

    // Getters
    public String getCountryCode() {
        return countryCode;
    }

    public long getPopulation() {
        return population;
    }

    // Setters
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setPopulation(long population) {
        this.population = population;
    }

    @Override
    public String toString() {
        return String.format("PopulationData{countryCode='%s', population=%,d}",
                countryCode, population);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        PopulationData that = (PopulationData) obj;
        return population == that.population &&
                countryCode != null ? countryCode.equals(that.countryCode) : that.countryCode == null;
    }

    @Override
    public int hashCode() {
        int result = countryCode != null ? countryCode.hashCode() : 0;
        result = 31 * result + (int) (population ^ (population >>> 32));
        return result;
    }
}