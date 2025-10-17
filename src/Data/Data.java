package Data;

public class Data {
    private final String jmeno;
    private final int sila;
    private final int obrana;
    private int zivoty;

    private Data(Builder builder) {
        this.jmeno = builder.jmeno;
        this.sila = builder.sila;
        this.obrana = builder.obrana;
        this.zivoty = builder.zivoty;
    }

    public String getJmeno() { return jmeno; }
    public int getSila() { return sila; }
    public int getObrana() { return obrana; }

    public int getZivoty() { return zivoty; }
    public void setZivoty(int zivoty) { this.zivoty = zivoty; }


    public static class Builder {
        private String jmeno;
        private int sila;
        private int obrana;
        private int zivoty;

        public Builder setJmeno(String jmeno) {
            this.jmeno = jmeno;
            return this;
        }

        public Builder setSila(int sila) {
            this.sila = sila;
            return this;
        }

        public Builder setObrana(int obrana) {
            this.obrana = obrana;
            return this;
        }

        public Builder setZivoty(int zivoty) {
            this.zivoty = zivoty;
            return this;
        }

        public Data build() {
            return new Data(this);
        }
    }
}
