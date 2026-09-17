/* Contributor 2020/06/24
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package question1Contributorpt2;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Question1Contributorpt2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String item1= "";
        String item2 = "";
        String item3 ="";
        double p1 =0.0;
        double p2 =0.0;
        double p3 =0.0;
        
        
        item1 = JOptionPane.showInputDialog("Please enter price for Item 1");
        item2 = JOptionPane.showInputDialog("Please enter price for Item 2");
        item3 = JOptionPane.showInputDialog("Please enter price for Item 3");
        
       
         p1 = Double.parseDouble(item3);
          p2 = Double.parseDouble(item2);
           p3 = Double.parseDouble(item1);
        
           double no = p1 + p2 +p3;
           double vat= ((15*no)/100);
           double total= (vat + no);

      
        
        
        System.out.println("Bob's corner cafe'");
        System.out.println("*********************");
        System.out.println("R" + item1 +" =item1");
        System.out.println("R" + item2 +" =item2");
        System.out.println("R" + item3 +" =item3");
        System.out.println("*********************");
        System.out.println("vat R" + vat);
        System.out.println("Total no VAT R" + no);
        System.out.println("total R" + total);
        System.out.println("*********************");
        
        
        
        
        
        
        
        
        
    }
    
}
