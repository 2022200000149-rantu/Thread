public class Printer extends Thread{
    private String name;
    private int start;
    private int end;

    public Printer(String name, int start, int end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public void print() {
        for (int i = start; i <= end; i++) {
            IO.println(name + ": " + i);
        }
    }

    @Override
    public void run(){
        print();
    }
}
