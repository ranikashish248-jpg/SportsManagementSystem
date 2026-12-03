package SportsManagmentSystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;

// 1. Person Class
abstract class Person implements Serializable {
    private String name, rollNumber;
    private int age;

    public Person(String n, String r, int a) {
        name = n;
        rollNumber = r;
        age = a;
    }

    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public int getAge() { return age; }
    public abstract String getPersonType();
}

// 2. SportsRegistration Interface
interface SportsRegistration {
    String getSport();
}

// 3. Student Class
class Student extends Person implements SportsRegistration {
    private String department, sport;

    public Student(String n, String r, int a, String d, String s) {
        super(n, r, a);
        department = d;
        sport = s;
    }

    public String getDepartment() { return department; }
    public String getSport() { return sport; }

    public String getPersonType() { return "Student"; }
}

// 4. StudentManager Class
class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public Student searchStudent(String roll) {
        for (Student s : students)
            if (s.getRollNumber().equals(roll))
                return s;
        return null;
    }

    public void deleteStudent(String roll) {
        students.removeIf(s -> s.getRollNumber().equals(roll));
    }
}

// 5. GUI Class
class SportsManagementGUI extends JFrame {
    StudentManager manager = new StudentManager();

    JTextField name = new JTextField();
    JTextField roll = new JTextField();
    JTextField age = new JTextField();
    JTextField dept = new JTextField();
    JTextField sport = new JTextField();

    DefaultTableModel model = new DefaultTableModel(
        new String[]{""
        		+ "Name","Roll No","Age","Department","Sport"}, 0);

    
    public SportsManagementGUI() {
        setTitle("University Sports Management System");
        setSize(850,550);
        setLayout(new BorderLayout(12,12));
        getContentPane().setBackground(new Color(240,244,249));

        
        JLabel heading = new JLabel(
            "   UNIVERSITY SPORTS MANAGEMENT SYSTEM");
        heading.setFont(new Font("Arial",Font.BOLD,21));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(25,45,75));
        heading.setPreferredSize(new Dimension(800,65));
        add(heading,BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5,2,10,12));
        form.setBorder(BorderFactory.createTitledBorder(
            "Student Registration"));

        form.add(new JLabel("Student Name")); form.add(name);
        form.add(new JLabel("Roll Number")); form.add(roll);
        form.add(new JLabel("Age")); form.add(age);
        form.add(new JLabel("Department")); form.add(dept);
        form.add(new JLabel("Sport")); form.add(sport);

        JButton add = new JButton("Add Student");
        JButton delete = new JButton("Delete");
       
        
        JPanel buttons = new JPanel(new GridLayout(2,2,8,8));
        buttons.add(add);
        buttons.add(delete);
       

        JPanel left = new JPanel(new BorderLayout(10,15));
        left.setPreferredSize(new Dimension(300,400));
        left.add(form,BorderLayout.CENTER);
        left.add(buttons,BorderLayout.SOUTH);
        add(left,BorderLayout.WEST);

        JTable table = new JTable(model);
        table.setRowHeight(28);
        add(new JScrollPane(table),BorderLayout.CENTER);

      

        delete.addActionListener(e -> {
            manager.deleteStudent(roll.getText());
          
            JOptionPane.showMessageDialog(this,"Student Deleted!");
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

   
}    

// 6. Main Class
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SportsManagementGUI());
    }
}