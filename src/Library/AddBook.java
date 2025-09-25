package Library;

import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class AddBook extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4, l5, l6, l7;
    JButton b1, b2;
    JPanel p1, p2;
    JTextField tf1, tf2, tf3, tf4, tf5;
    Font f1, f2;

    AddBook() {
        super("Add Books");
        setLocation(450, 400);
        setSize(650, 400);

        f2 = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 20);

        l1 = new JLabel("Add Book");
        l2 = new JLabel("Book No");
        l3 = new JLabel("Book Name");
        l4 = new JLabel("Author");
        l5 = new JLabel("Publisher");
        l6 = new JLabel("Quantity");


        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.WHITE);

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();

        b1 = new JButton("Add Book");
        b2 = new JButton("Cancel");

        b1.setFont(f1);
        b2.setFont(f1);

        b1.addActionListener(this);
        b2.addActionListener(this);

        l1.setFont(f2);
        l2.setFont(f1);
        l3.setFont(f1);
        l4.setFont(f1);
        l5.setFont(f1);
        l6.setFont(f1);

        tf1.setFont(f1);
        tf2.setFont(f1);
        tf3.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 0, 0));
        p1.add(l1);
        p1.setBackground(Color.black);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(7, 2, 10, 10));

        p2.add(l2);
        p2.add(tf1);
        p2.add(l3);
        p2.add(tf2);
        p2.add(l4);
        p2.add(tf3);
        p2.add(l5);
        p2.add(tf4);
        p2.add(l6);
        p2.add(tf5);
        p2.add(b1);
        p2.add(b2);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);

    }
    public void actionPerformed(ActionEvent e) {
        String bookno = tf1.getText();
        String bookname = tf2.getText();
        String author = tf3.getText();
        String publisher = tf4.getText();
        String quantity = tf5.getText();
        String date=new java.util.Date().toString();

        if (e.getSource() == b1) {
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "insert into addbook(BookNo,BookName,Author,Publisher,Quantity,Date) values('"
                        + bookno + "','" + bookname + "','" + author + "','" + publisher + "','" + quantity + "','" + date + "')";
                int aa = obj.stm.executeUpdate(q);
                if (aa == 1) {
                    JOptionPane.showMessageDialog(null, "Your data successfully inserted");
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Please fill all details carefully");
                    this.setVisible(true);
                }
            } catch (Exception ee) {
                ee.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new AddBook().setVisible(true);
    }
}

