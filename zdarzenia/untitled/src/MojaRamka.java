import javax.swing.*;
import java.awt.*;

class MojaRamka extends JFrame {

    int x = 0;
    public MojaRamka() {

        super("zdazenia1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 150);

        JButton Btn = new JButton("kliknij");
        JLabel label1 = new JLabel("Liczba kliknięć: 0");

        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        add(Btn);
        add(label1);

        Btn.addActionListener(e -> {
            x+=1;
            label1.setText("Liczba kliknięć: "+x);
        });

        setVisible(true);
    }


    public static void main(String[] args) {
        new MojaRamka();
    }
}
