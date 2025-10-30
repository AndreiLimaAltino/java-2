import java.util.Scanner;
public class gasolina {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //PREÇO POR LITRO
        double precoAlcool = 1.90;
        double precoGasolina = 2.50;
        double valorSemDesconto = 0;
        double valorComDesconto = 0;
        double desconto = 0;
        double descontoAplicado = 0;
        // ENTRADAS 
        System.out.println("===POSTO DE COMBUSTÍVEL===");
        System.out.println("Informe o tipo de combustível (A para álcool, G para gasolina)");
        String tipo = input.nextLine();
        System.out.println("Informe a quantidade de litros vendidos");
        double litros = input.nextDouble();
        // ESTRUTURA DE DECISÃO 
        if (tipo == "A"){
       // Álcool
       if (litros <= 20){
          desconto = 0.03;}
            else{
                desconto = 0.05;
            }
        }
valorSemDesconto = litros*precoAlcool;

valorComDesconto = valorSemDesconto * desconto;

descontoAplicado = desconto*100;
 System.out.println("\n ===NOTA DE COMPRA ===");
 System.out.println( "Combustível Álcool%n");
 System.out.printf("Desconto aplicado: %.0f%%%n",descontoAplicado);
 System.out.println( "Valor total a pagar: R$%.2f%n");
       
        if (tipo =="G") {
       // GASOLINA 
       if (litros <=20){
        desconto = 0.04;
       }else {
        desconto = 0.06;
       }
       descontoAplicado = desconto*100;
       valorSemDesconto = litros*precoGasolina;
       valorComDesconto = valorSemDesconto - (valorSemDesconto*desconto);
       System.out.println("\n ===NOTA DE COMPRA===");
       System.out.println("Combustível Gasolian%n");
       System.out.printf( "Quantidade:%.2f litros%n",litros);

       System.out.printf("Preço por litro:R$%.2f%n",precoGasolina);
       System.out.printf("Desconto aplicado: %.0f%%%n",descontoAplicado *100);
       System.out.printf("Valor total a pagar:R$ %.2f%n",valorComDesconto);
       }else {
        System.out.println("Tipo de combustível inválido!Use A para Álcool ou G para Gasolina");
       }
       input.close();
    
    
}
}
