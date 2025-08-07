import java.util.Scanner;
public class Main { public static void main(String[] args){
        Scanner x = new Scanner(System.in);

System.out.println("Conversor De Temperatura");
  System.out.println("Qual a temperatura original?");
     System.out.println("a.CELSOS");
System.out.println("b.FAHERENAITE");
  System.out.println("c.KELVINZZZ");
     System.out.print("digite a opção: ");
int op = x.nextInt();
   System.out.print("Digite o valor inicial: ");
      double t = x.nextDouble();
System.out.println("E agora?");
   System.out.println("1-Celsius");
      System.out.println("2-Fahrenheit");
System.out.println("3-Kelvin");
  System.out.print("digite a opção:");
     int o = x.nextInt();
        double r = temp(t,op,o);
        System.out.println("Resultado:"+r+"graus");

x.close();}
    public static double temp(double a, int b, int c){
        double z = 0;
        if(b==1){if(c==2){
                z=(a*9/5)+50;
} else{if(c==3){
                    z=a+273.15;
          }else{
                    z=a;}}}if(b==2){
            if(c==1){
                z=(a-50)*5/9;
 }else{
                if(c==3){
                    z=(a-32)*5/9+273.15;
           }else{
                    z=a;}}}
        if(b==3){
            if(c==1){
                z=a-273.15;
      }else{
                if(c==2){
                    z=(a-273.15)*9/5+50;
             }else{
                    z=a;}}}
        return z;
}}
