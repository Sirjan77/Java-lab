import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.*;

public class Basic_calculator {
 public static void main(String[] args) {
        
        JFrame frame = new JFrame("Lab Task");
       
        frame.setSize(400, 400);
        
        frame.setVisible(true);

        JPanel mainPanel = new JPanel();
        frame.add(mainPanel);

       GridBagLayout layout = new GridBagLayout();
       mainPanel.setLayout(layout);

       JLabel Firstnumlabel = new JLabel("First Number:");
       JTextField Firstnumtext = new JTextField(5); 

       JLabel Lastnumlabel = new JLabel("Last Number:"); 
       JTextField Lastnumtext = new JTextField(5);

       JButton butoon = new JButton();
         butoon.setText("+");

         
       JButton butoon1 = new JButton();
         butoon1.setText("-");

         
       JButton butoon2 = new JButton();
         butoon2.setText("*");
         
         
       JButton butoon3 = new JButton();
         butoon3.setText("/");


       GridBagConstraints gridBagConstraints = new GridBagConstraints();

       gridBagConstraints .gridx=0;
       gridBagConstraints .gridy=0;
       mainPanel.add(Firstnumlabel, gridBagConstraints);


       gridBagConstraints .gridx=1;
       gridBagConstraints .gridy=0;
       mainPanel.add(Firstnumtext, gridBagConstraints);

       gridBagConstraints .gridx=0;
       gridBagConstraints .gridy=1;
       mainPanel.add(Lastnumlabel, gridBagConstraints);

       gridBagConstraints .gridx=1;
       gridBagConstraints .gridy=1;
       mainPanel.add(Lastnumtext, gridBagConstraints);

       gridBagConstraints .gridx=2;
       gridBagConstraints .gridy=2;
       mainPanel.add(butoon, gridBagConstraints);

       gridBagConstraints .gridx=1;
       gridBagConstraints .gridy=2;
       mainPanel.add(butoon1, gridBagConstraints);


       gridBagConstraints .gridx=2;
       gridBagConstraints .gridy=3;
       mainPanel.add(butoon2, gridBagConstraints);


       gridBagConstraints .gridx=1;
       gridBagConstraints .gridy=3;
       mainPanel.add(butoon3, gridBagConstraints);





       butoon.addActionListener(e -> {
           String firstNumber = Firstnumtext.getText();
           String lastNumber = Lastnumtext.getText();
           if(firstNumber.isEmpty() || lastNumber.isEmpty()) {
               JOptionPane.showMessageDialog(frame, "Please enter both numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
           } else {
               int num1 = Integer.parseInt(firstNumber);
               int num2 = Integer.parseInt(lastNumber);
               int sum = num1 + num2;
               JOptionPane.showMessageDialog(frame, "Sum: " + sum, "Result", JOptionPane.INFORMATION_MESSAGE);
           }
       });

        butoon1.addActionListener(e -> {
            String firstNumber = Firstnumtext.getText();
            String lastNumber = Lastnumtext.getText();
            if(firstNumber.isEmpty() || lastNumber.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int num1 = Integer.parseInt(firstNumber);
                int num2 = Integer.parseInt(lastNumber);
                int difference = num1 - num2;
                JOptionPane.showMessageDialog(frame, "Difference: " + difference, "Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        butoon2.addActionListener(e -> {
            String firstNumber = Firstnumtext.getText();
            String lastNumber = Lastnumtext.getText();
            if(firstNumber.isEmpty() || lastNumber.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int num1 = Integer.parseInt(firstNumber);
                int num2 = Integer.parseInt(lastNumber);
                int product = num1 * num2;
                JOptionPane.showMessageDialog(frame, "Product: " + product, "Result", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        butoon3.addActionListener(e -> {
            String firstNumber = Firstnumtext.getText();
            String lastNumber = Lastnumtext.getText();
            if(firstNumber.isEmpty() || lastNumber.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int num1 = Integer.parseInt(firstNumber);
                int num2 = Integer.parseInt(lastNumber);
                if(num2 == 0) {
                    JOptionPane.showMessageDialog(frame, "Last number cannot be zero.", "Input Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    double quotient = (double) num1 / num2;
                    JOptionPane.showMessageDialog(frame, "Quotient: " + quotient, "Result", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

    }
}
