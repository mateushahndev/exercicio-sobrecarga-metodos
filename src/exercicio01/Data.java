/* Construa a classe Data com os seguintes métodos:
• Construtor recebendo todos os parâmetros (dia, mês e ano) inteiros.
• Construtor recebendo como parâmetros valor para mês e ano, e então chamar o
construtor anterior passando o dia com o valor default 1.
• Construtor recebendo somente o valor do dia.
• Chamar o construtor completo, passando por parâmetro o valor do dia recebido,
além dos valores default 1 para mês e 2010 para ano.
• Construtor não recebendo parâmetros.
• Chamar o construtor completo, passando os valores:
• Dia = 1;
• Mês = 1;
• Ano = 2010.
• Método toString( ) que retorna uma String com os valores de Data, no seguinte
formato:
• “dia/mês/ano”.
Construa a classe DataTeste que:
• Instancie a classe Data passando para o método construto três
valores inteiros (dia, mês e ano).
• Instancie a classe Data novamente, porém desta vez passe ao
método construtor apenas os valores de mês e ano.
• Instancie a classe Data passando ao método construtor apenas o
valor do dia.
• Instancie a classe Data não passando parâmetros ao método
construtor.
• Para cada data instanciada, invoque o método toString( ) e
imprima o seu valor de retorno.
*/

package exercicio01;

public class Data {

    private String dia;
    private String mes;
    private String ano;

    
    public Data(String mes, String ano) {
        
        this("1", mes, ano);
    }

    public Data(String dia) {

        this(dia, "1", "2010");
    }

    public Data() {

        this("1", "1", "2010");
    }

    public Data(String dia, String mes, String ano) {

        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public String toString() {

        return dia + "/" + mes + "/" + ano;
    }

}