package Library;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class ViewIssueBook extends JFrame {
    String x[] = {"Issue Id", "Book Id", "Book No", "Book Name", "Student Id", "Student Name", "Student Contact", "Issue Date"};
    String y[][] = new String[20][8];

    int i = 0, j = 0;
    JTable t;
    Font f;

    ViewIssueBook() {
        super("Issued Book Information");
        setLocation(100, 100);
        setSize(1100, 400);

        f = new Font("Arial", Font.BOLD, 15);

        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "SELECT * FROM issuebook";
            ResultSet rs = obj.stm.executeQuery(q);

            while (rs.next()) {
                y[i][j++] = rs.getString("IssueId");
                y[i][j++] = rs.getString("BookId");
                y[i][j++] = rs.getString("BookNo");
                y[i][j++] = rs.getString("BookName");
                y[i][j++] = rs.getString("StudentId");
                y[i][j++] = rs.getString("StudentName");
                y[i][j++] = rs.getString("StudentContact");
                y[i][j++] = rs.getString("IssueDate");
                i++;
                j = 0;
            }

            t = new JTable(y, x);
            t.setFont(f);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(t);
        add(sp);
    }

    public static void main(String[] args) {
        new ViewIssueBook().setVisible(true);
    }
}

