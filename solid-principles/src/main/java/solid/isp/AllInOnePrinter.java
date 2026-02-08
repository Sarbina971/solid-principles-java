package solid.isp;

public class AllInOnePrinter implements Printer, Scanner, Fax {

    @Override
    public void print(String content) {
        System.out.println("Басып шығару: " + content);
    }

    @Override
    public void scan(String content) {
        System.out.println("Сканерлеу: " + content);
    }

    @Override
    public void fax(String content) {
        System.out.println("Факс жіберу: " + content);
    }
}
