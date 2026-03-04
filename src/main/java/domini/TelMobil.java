package domini;

public class TelMobil {
    private Integer id;
    private String marca;
    private String model;
    private int any;
    private boolean reacondicionat;
    private double preu;

    // Constructor amb tots els atributs
    public TelMobil(Integer id, String marca, String model, int any, boolean reacondicionat, double preu) {
        this.id = id;
        this.marca = marca;
        this.model = model;
        this.any = any;
        this.reacondicionat = reacondicionat;
        this.preu = preu;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModel() {
        return model;
    }

    public int getAny() {
        return any;
    }

    public boolean isReacondicionat() {
        return reacondicionat;
    }

    public double getPreu() {
        return preu;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setAny(int any) {
        this.any = any;
    }

    public void setReacondicionat(boolean reacondicionat) {
        this.reacondicionat = reacondicionat;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    // Mètode toString()
    @Override
    public String toString() {
        return "TelMobil{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", model='" + model + '\'' +
                ", any=" + any +
                ", reacondicionat=" + reacondicionat +
                ", preu=" + preu +
                '}';
    }
}

