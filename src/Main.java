void main() {
Printer printer1 = new Printer("Printer 1", 1000, 1999);
Printer printer2 = new Printer("Printer 2", 2000, 2999);
Printer printer3 = new Printer("Printer 3", 3000, 3999);
Printer printer4 = new Printer("Printer 4", 4000, 4999);

printer1.start();
printer2.start();
printer3.start();
printer4.start();
}
