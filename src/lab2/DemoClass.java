package lab2;

public class DemoClass {

    public String publicMethod1(String s) {
        return "publicMethod1: " + s;
    }

    public String publicMethod2(double x) {
        return "publicMethod2: " + x;
    }

    public String publicMethod3(double x, float y) {
        return "publicMethod3: " + x + " " + y;
    }

    @RunCount(3)
    protected String protectedMethod1(String s) {
        return "protectedMethod1: " + s;
    }

    @RunCount(2)
    protected String protectedMethod2(double x, float y) {
        return "protectedMethod2: " + x + " " + y;
    }

    @RunCount(4)
    private String privateMethod1(String s) {
        return "privateMethod1: " + s;
    }

    @RunCount(1)
    private String privateMethod2(int x) {
        return "privateMethod2: " + x;
    }

    @RunCount(5)
    private String privateMethod3() {
        return "privateMethod3";
    }
}
