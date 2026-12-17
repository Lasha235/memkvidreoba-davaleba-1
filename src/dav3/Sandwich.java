package dav3;

class Sandwich extends Product {
    private double length;

    public Sandwich(double price, String expirationDate, double length) {
        super(price, expirationDate);
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    static class Milk extends Product {
        private double volume;

        public Milk(double price, String expirationDate, double volume) {
            super(price, expirationDate);
            this.volume = volume;
        }

        public double getVolume() {
            return volume;
        }

        public void setVolume(double volume) {
            this.volume = volume;
        }
    }
}
