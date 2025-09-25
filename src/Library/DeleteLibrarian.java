package Library;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class DeleteLibrarian extends JFrame implements ActionListener {
    String x[] = {"Id","Name","Password","Email","Contact","Address","City"};
    String y[][] = new String[20][7];
    int i = 0, j = 0;

    JButton bt1;
    JTable t;
    Font f;
    JTextField tf1;
    JPanel pl;
    JLabel l1;

    public DeleteLibrarian() {
        super("Delete Librarian");
        setLocation(100, 100);
        setSize(1000, 400);

        f = new Font("Arial", Font.BOLD, 15);

        // Fetch librarian data from DB
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "select * from librarian";
            ResultSet rest = obj.stm.executeQuery(q);

            while (rest.next()) {
                y[i][j++] = rest.getString("Id");
                y[i][j++] = rest.getString("Name");
                y[i][j++] = rest.getString("Password");
                y[i][j++] = rest.getString("Email");
                y[i][j++] = rest.getString("Contact");
                y[i][j++] = rest.getString("Address");
                y[i][j++] = rest.getString("City");
                i++;
                j = 0;
            }

            t = new JTable(y, x);
            t.setFont(f);
            t.setRowHeight(25);

        } catch (Exception eee) {
            eee.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(t);


        l1 = new JLabel("Enter ID to Delete:");
        tf1 = new JTextField();
        bt1 = new JButton("Delete");
        bt1.addActionListener(this);

        l1.setFont(f);
        tf1.setFont(f);
        bt1.setFont(f);

        pl = new JPanel();
        pl.setLayout(new GridLayout(1, 3, 10, 10));
        pl.add(l1);
        pl.add(tf1);
        pl.add(bt1);
        setLayout(new BorderLayout(10, 10));
        add(sp, BorderLayout.CENTER);
        add(pl, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String id = tf1.getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter ID to delete.");
            return;
        }

        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "delete from librarian where Id='" + id + "'";
            int aa = obj.stm.executeUpdate(q);

            if (aa == 1) {
                JOptionPane.showMessageDialog(this, "Your Data  successfully deleted");
                this.setVisible(false);
                new DeleteLibrarian().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "ID not found.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new DeleteLibrarian().setVisible(true);
    }
}
