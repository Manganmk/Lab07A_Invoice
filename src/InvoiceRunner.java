import javax.swing.*;

public class InvoiceRunner
{
    public static void main(String[] args)
    {
        JFrame frame = new InvoiceFrame();
        frame.setTitle("Invoice");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
