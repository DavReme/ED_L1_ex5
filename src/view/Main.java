package view;

import javax.swing.JOptionPane;

import controller.Controller;

public class Main {
    public static void main(String[] args) {
        Controller controller = new Controller();
        JOptionPane.showMessageDialog(null, String.format("%.2f",
        controller.fractionSum(Double.parseDouble(JOptionPane.showInputDialog("Insert a value below")))));
    }
}