package exercicio01;

public class DataTeste {
    
    public static void main(String[] args) {

        Data data1 = new Data("22", "12", "2022");

        System.out.println(data1);

        Data data2 = new Data("11");

        System.out.println(data2);

        Data data3 = new Data("12", "2005");

        System.out.println(data3);

        Data data4 = new Data();

        System.out.println(data4);
    }
}
