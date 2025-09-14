public class main {
    public static void main(String[] args) {
        Mac mac = new MacBuilderIMpl()
                .setModelName("M1 Air")
                .setColor("Black")
                .setDisplay(13)
                .setReleaseYear(2020)
                .setMemory(8)
                .setPrice(999.99)
                .build();
        mac.print();
    }
}

class Mac {
    String modelname;
    int display;
    int releaseYear;
    String color;
    int memory;
    double price;
    public void print() {
        System.out.println(modelname + " " + display + " " + releaseYear + " " + color + " " + memory + " " + price);
    }
}
interface MacBuilder{
    MacBuilder setModelName(String modelname);
    MacBuilder setDisplay(int display);
    MacBuilder setReleaseYear(int releaseYear);
    MacBuilder setColor(String color);
    MacBuilder setMemory(int memory);
    MacBuilder setPrice(double price);
    Mac build();
}

class MacBuilderIMpl implements MacBuilder{
    Mac mac = new Mac();
    @Override
    public MacBuilder setModelName(String modelname) {
        mac.modelname = modelname;
        return this;
    }

    @Override
    public MacBuilder setDisplay(int display) {
        mac.display = display;
        return this;
    }

    @Override
    public MacBuilder setReleaseYear(int releaseYear) {
        mac.releaseYear = releaseYear;
        return this;
    }

    @Override
    public MacBuilder setColor(String color) {
        mac.color = color;
        return this;
    }

    @Override
    public MacBuilder setMemory(int memory) {
        mac.memory = memory;
        return this;
    }

    @Override
    public MacBuilder setPrice(double price) {
        mac.price = price;
        return this;
    }

    @Override
    public Mac build() {
        return mac;
    }

}


