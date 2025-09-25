package Library;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class ViewBook extends JFrame {
    String x[] = {"Id", "Book No", "Book Name", "Author", "Publisher", "Quantity", "Issued","Date"};
    JButton bt;

    String y[][] = new String[20][8];

    int i = 0, j = 0;

    JTable t;

    Font f, fl;
    ViewBook()
    {
        super("Book Information");
        setLocation(1,1);
        setSize(1000, 400);

        f = new Font("Arial", Font.BOLD, 15);

        try
        {
            ConnectionClass obj = new ConnectionClass();
            String q = "Select * from addbook";
            ResultSet rest = obj.stm.executeQuery(q);
            while(rest.next())
            {
                y[i][j++] =rest.getString("id");
                y[i][j++] =rest.getString("BookNo");
                y[i][j++] =rest.getString("bookname");
                y[i][j++] =rest.getString("author");
                y[i][j++] =rest.getString("Publisher");
                y[i][j++] =rest.getString("quantity");
                y[i][j++] =rest.getString("issuebook");
                y[i][j++] =rest.getString("date");
                i++;
                j=0;
            }
            t = new JTable(y,x);
            t.setFont(f);

        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        JScrollPane ap = new JScrollPane(t);
        add(ap);
    }
    public  static void main(String[]args){

        new ViewBook().setVisible(true);
    }
}

