package Library;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AdminSection extends JFrame implements ActionListener {

    JLabel l1;
    JButton bt1;
    JPanel p1, p2;
    Font f, f1;
    AdminSection() {
        super("Admin Page");
        setLocation(0, 0);
        setSize(1500, 800);

        f = new Font("Arial", Font.BOLD, 15);
        f1 = new Font("Arial", Font.BOLD, 15);

        // Background image
        ImageIcon ic = new ImageIcon(ClassLoader.getSystemResource("Library/icon/Home1.jpg"));
        Image img = ic.getImage().getScaledInstance(1290, 800, Image.SCALE_DEFAULT);
        ImageIcon ic1 = new ImageIcon(img);
        l1 = new JLabel(ic1);

        // Menu Bar
       JMenuBar mb = new JMenuBar();

        JMenu menu1 = new JMenu("Add Info");
        JMenuItem ment1 = new JMenuItem("Add Librarian");

        JMenu  m3 = new JMenu("View Info");
        JMenuItem  menu2 = new JMenuItem("View Librarian");

        JMenu  m4 = new JMenu("Delete Info");
        JMenuItem menu3 = new JMenuItem("Delete Librarian");
        JMenu  m5 = new JMenu("Exit");
        JMenuItem menu4 = new JMenuItem("Logout");
        menu1.add(ment1);
        m3.add(menu2);
        m4.add(menu3);
        m5.add(menu4);

        mb.add(menu1);
        mb.add(m3);
        mb.add(m4);
        mb.add(m5);

        menu1.setFont(f1);
        m3.setFont(f1);
        m4.setFont(f1);
        m5.setFont(f1);

        ment1.setFont(f);
        menu2.setFont(f);
        menu3.setFont(f);
        menu4.setFont(f);

        setJMenuBar(mb);
        add(l1);


        ment1.addActionListener(this);
        menu2.addActionListener(this);
        menu3.addActionListener(this);
        menu4.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.equals("Add Librarian")) {
            new AddLibrarian().setVisible(true);
        } else if (cmd.equals("View Librarian")) {
            new ViewLibrarian().setVisible(true);
        } else if (cmd.equals("Delete Librarian")) {
            new DeleteLibrarian().setVisible(true);
        } else if (cmd.equals("Logout")) {
            new Index().setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        new AdminSection().setVisible(true);
    }
}
