package Library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ReturnBook extends JFrame implements ActionListener {

    JLabel l1, l2, l3;
    JTextField tf1, tf2;
    JButton bt1, bt2;

    Font f = new Font("Arial", Font.BOLD, 25);
    Font fl = new Font("Arial", Font.BOLD, 20);


    ReturnBook() {
        setSize(650, 400);
        setLocation(0, 0);
        l1 = new JLabel("Return Book");
        l2 = new JLabel("Book No");
        l3 = new JLabel("Student Id");


        l1.setFont(f);
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(Color.WHITE);

        tf1 = new JTextField();
        tf2 = new JTextField();

        bt1 = new JButton("Return Book");
        bt2 = new JButton("Cancel");


        bt1.addActionListener(this);
        bt2.addActionListener(this);

        l2.setFont(fl);
        l3.setFont(fl);

        tf1.setFont(fl);
        tf2.setFont(fl);

        bt1.setFont(fl);
        bt2.setFont(fl);

        JPanel p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);
        p1.setBackground(Color.BLACK);

        JPanel p2 = new JPanel();
        p2.setLayout(new GridLayout(3, 2, 10, 10));
        p2.add(l2);
        p2.add(tf1);
        p2.add(l3);
        p2.add(tf2);
        p2.add(bt1);
        p2.add(bt2);

        setLayout(new BorderLayout(10,10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);

    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        if (e.getSource() == bt1) {

            String bookno = tf1.getText();
            String studid = tf2.getText();

            if (bookno.isEmpty() || studid.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all details carefully!");
                return;
            }

            try {
                ConnectionClass obj = new ConnectionClass();


                String q = "delete from issuebook where bookno='" + bookno + "' and studentId='" + studid + "'";

                int res = obj.stm.executeUpdate(q);

                if (res == 0) {
                    JOptionPane.showMessageDialog(null, "Book is not issue or incorrect details!");
                    this.setVisible(false);
                } else {
                    String q1 = "update addbook set issuebook=issuebook-1 where BookNo='" + bookno + "'";
                    String q2 = "update addbook set quantity=quantity+1 where BookNo='" + bookno + "'";

                    int aaa = obj.stm.executeUpdate(q1);
                    int aaaa = obj.stm.executeUpdate(q2);

                    if (aaa == 1) {
                        if (aaaa == 1) {
                            JOptionPane.showMessageDialog(null, "Your book successfully updated");
                            this.setVisible(false);
                        } else {
                            JOptionPane.showMessageDialog(null, "Please Fill all details carefully!");
                        }
                    } else {

                        JOptionPane.showMessageDialog(null, "Please Fill all details carefully!");
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
                ex.printStackTrace();
            }

        } else if (e.getSource() == bt2) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        ReturnBook rb = new ReturnBook();
        rb.setTitle("Return Book");
        rb.setSize(500, 300);
        rb.setLocationRelativeTo(null);
        rb.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        rb.setVisible(true);
    }
}