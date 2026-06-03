//multiple inheritance
interface Father 
{
    final int LAND = 10;
    abstract public void fProperty();
}

interface Mother 
{
    final int GOLD = 500;
    abstract public void mProperty();
}

class Child implements Father, Mother 
{
    public void fProperty() {
        System.out.println("Father's Land:" + LAND + "acres");
    }

    public void mProperty() {
        System.out.println("Mother's Gold:" + GOLD + "grams");
    }
    public static void main(String[] args) {
        Child c = new Child();
        c.fProperty();
        c.mProperty();
    }
}