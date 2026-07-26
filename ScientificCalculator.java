import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ScientificCalculator extends JFrame implements ActionListener {

    JTextField tf;

    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    public ScientificCalculator() {

        setTitle("Scientific Calculator");
        setSize(450, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tf = new JTextField();
        tf.setFont(new Font("Arial", Font.BOLD, 30));
        tf.setHorizontalAlignment(JTextField.RIGHT);
        add(tf, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 5, 5, 5));

        String buttons[] = {
                "7","8","9","/","√",
                "4","5","6","*","x²",
                "1","2","3","-","sin",
                "0",".","=","+","cos",
                "C","log","tan","1/x","%",
                "(",")","π","e","Exit"
        };

        for(String text : buttons){
            JButton b = new JButton(text);
            b.setFont(new Font("Arial", Font.BOLD,20));
            b.addActionListener(this);
            panel.add(b);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();

        if((cmd.charAt(0)>='0' && cmd.charAt(0)<='9') || cmd.equals(".")){
            tf.setText(tf.getText()+cmd);
        }

        else if(cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/") || cmd.equals("%")){

            num1 = Double.parseDouble(tf.getText());
            operator = cmd;
            tf.setText("");
        }

        else if(cmd.equals("=")){

            num2 = Double.parseDouble(tf.getText());

            switch(operator){

                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    result = num1 / num2;
                    break;

                case "%":
                    result = num1 % num2;
                    break;
            }

            tf.setText(String.valueOf(result));
        }

        else if(cmd.equals("C")){
            tf.setText("");
        }

        else if(cmd.equals("√")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.sqrt(n)));
        }

        else if(cmd.equals("x²")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.pow(n,2)));
        }

        else if(cmd.equals("sin")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.sin(Math.toRadians(n))));
        }

        else if(cmd.equals("cos")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.cos(Math.toRadians(n))));
        }

        else if(cmd.equals("tan")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.tan(Math.toRadians(n))));
        }

        else if(cmd.equals("log")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(Math.log10(n)));
        }

        else if(cmd.equals("1/x")){
            double n = Double.parseDouble(tf.getText());
            tf.setText(String.valueOf(1/n));
        }

        else if(cmd.equals("π")){
            tf.setText(String.valueOf(Math.PI));
        }

        else if(cmd.equals("e")){
            tf.setText(String.valueOf(Math.E));
        }

        else if(cmd.equals("Exit")){
            System.exit(0);
        }
    }

    public static void main(String args[]){
        new ScientificCalculator();
    }
}