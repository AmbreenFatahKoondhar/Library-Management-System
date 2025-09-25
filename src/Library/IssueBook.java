package Library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;

public class IssueBook extends JFrame implements ActionListener {


    JLabel l1, l2, l3, l4, l5, l6, l7, l8;
    JButton bt1, bt2;
    JPanel p1, p2;
    Font f, f1;
    Choice ch;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6;

    IssueBook() {
        super("Issue Book");
        setSize(650, 400);
        setLocation(0, 0);

        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 20);

        l1 = new JLabel("Issue Books");
        l2 = new JLabel("Book Id");
        l3 = new JLabel("Book No");
        l4 = new JLabel("Book Name");
        l5 = new JLabel("Student Id");
        l6 = new JLabel("Student Name");
        l7 = new JLabel("Student Contact");
        l8 = new JLabel("Book Quantity");

        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.WHITE);
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();

        bt1 = new JButton("Issue Book");
        bt2 = new JButton("Cancel");

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        l1.setFont(f);
        l2.setFont(f1);
        l3.setFont(f1);
        l4.setFont(f1);
        l5.setFont(f1);
        l6.setFont(f1);
        l7.setFont(f1);
        l8.setFont(f1);

        tf1.setFont(f);
        tf1.setEditable(false);
        tf1.setForeground(Color.RED);
        tf2.setFont(f1);
        tf2.setEditable(false);
        tf2.setForeground(Color.RED);
        tf3.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);
        tf6.setFont(f1);
        tf6.setEditable(false);
        tf6.setForeground(Color.RED);
        bt1.setFont(f1);
        bt2.setFont(f1);
        ch = new Choice();
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "select id from addbook";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                ch.add(rest.getString("id"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ch.setFont(f1);

        // Panels
        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);
        p1.setBackground(Color.black);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(8, 2, 10, 10));
        p2.add(l2);
        p2.add(ch);
        p2.add(l3);
        p2.add(tf1);
        p2.add(l4);
        p2.add(tf2);
        p2.add(l5);
        p2.add(tf3);
        p2.add(l6);
        p2.add(tf4);
        p2.add(l7);
        p2.add(tf5);
        p2.add(l8);
        p2.add(tf6);
        p2.add(bt1);
        p2.add(bt2);
        setLayout(new BorderLayout(10, 10));
        add(p1, "North");
        add(p2, "Center");
        ch.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent arg0) {
                try {
                    ConnectionClass obj2 = new ConnectionClass();
                    int id = Integer.parseInt(ch.getSelectedItem());
                    String q1 = "select * from addbook where id='" + id + "'";
                    ResultSet rest1 = obj2.stm.executeQuery(q1);
                    while (rest1.next()) {
                        tf1.setText(rest1.getString("bookno"));
                        tf2.setText(rest1.getString("bookname"));
                        tf6.setText(rest1.getString("quantity"));
                    }
                } catch (Exception exx) {
                    exx.printStackTrace();
                }
            }
        });
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) { // Issue Book
            try {
                ConnectionClass obj3 = new ConnectionClass();
                int id = Integer.parseInt(ch.getSelectedItem());
                String bookno = tf1.getText();
                String bookname = tf2.getText();
                String studentId = tf3.getText();
                String studentname = tf4.getText();
                String studentcontact = tf5.getText();
                String q0 = "select quantity from addbook where id='" + id + "'";
                ResultSet rest0 = obj3.stm.executeQuery(q0);
                int qnt = 0;
                while (rest0.next()) {
                    qnt = Integer.parseInt(rest0.getString("quantity"));
                }

                if (qnt <= 0) {
                    JOptionPane.showMessageDialog(null, "Book quantity is less ! can't issue");
                    this.setVisible(false);
                } else {
                    String q2 = "insert into issuebook(BookId, Bookno, bookname, studentId, studentname, studentcontact, IssueDate) " +
                            "values('" + id + "','" + bookno + "','" + bookname + "','" + studentId + "','" + studentname + "','" + studentcontact + "',NOW())";
                    String q3 = "update addbook set issuebook=issuebook+1 where id='" + id + "'";
                    String q4 = "update addbook set quantity=quantity-1 where id='" + id + "'";

                    int aa = obj3.stm.executeUpdate(q2);
                    int aaa = obj3.stm.executeUpdate(q3);
                    int aaaa = obj3.stm.executeUpdate(q4);
                    if (aaaa == 1) {
                        JOptionPane.showMessageDialog(null, "your data successfully updated");
                        this.setVisible(false);
                    } else {
                        JOptionPane.showMessageDialog(null, "Please! Fill all details carefully");
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == bt2) {
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new IssueBook().setVisible(true);
    }

}