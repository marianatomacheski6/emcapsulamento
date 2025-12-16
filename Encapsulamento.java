import java.util.Scanner;
 
 public class Encapsulamento {
     
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
    
         Veiculo veiculo = new Veiculo();

        veiculo.setPlaca("4525Psd"); 
        veiculo.setAno("2008");
        veiculo.setCor("Amarelo neon");
        veiculo.setModelo("Corola");
        veiculo.setChassi("1212sjak");

         
         Responsavel responsavel = new Responsavel();
       
         Checklist checklist = new Checklist();
    
         Seguro seguro = new Seguro();
    
         Agendamento agendamento = new Agendamento();
    
         Orcamento orcamento = new Orcamento();
 
     }
 }