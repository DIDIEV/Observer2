package Producers;

public class CoffeeBatch {
    private String variety, notes, productionPlace, name;
    private long height;

    public CoffeeBatch(String variety, String notes, String productionPlace, long height, String name) {
        this.variety = variety;
        this.notes = notes;
        this.productionPlace = productionPlace;
        this.height = height;
        this.name = name;
    }

    @Override
    public String toString() {
        return "variety: " + variety + ", notes: " + notes + ", productionPlace: " + productionPlace + ", height: " + height + ", name: " + name;
    }

    public String getVariety() {
        return variety;
    }

    public void setVariety(String variety) {
        this.variety = variety;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getProductionPlace() {
        return productionPlace;
    }

    public void setProductionPlace(String productionPlace) {
        this.productionPlace = productionPlace;
    }

    public long getHeight() {
        return height;
    }

    public void setHeight(long height) {
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
