import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.MouseAdapter;

class Loger extends JFrame {

    int x = 0;
    public Loger() {

        super("Loger");
        setSize(500, 500);

        JTextArea text = new JTextArea();
        JScrollPane panel = new JScrollPane(text);

        JButton btn = new JButton("Wyczyść logi");
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                text.setText("");
            }
        });

        text.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                text.append("MYSZ: Kliknięcie w: ["+e.getX()+"], ["+e.getY()+"]\n");
            }
        });

        final int[] counts = new int[256];

        text.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char ch = e.getKeyChar();
                counts[ch]++;
                text.append("KLAWISZ: Wpisano: ["+ch+"]  "+counts[ch]+" razy\n");
            }
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (JOptionPane.showConfirmDialog(
                        Loger.this,
                        "Potwierdź",
                        "Zamknąć Aplikacje",
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    dispose();
                    System.exit(0);
                }
            }
        });

        setLayout(new BorderLayout());

        add(panel, BorderLayout.CENTER);
        add(btn, BorderLayout.SOUTH);


        setVisible(true);
    }
    public static void main(String[] args) {
        new Loger();
    }
}