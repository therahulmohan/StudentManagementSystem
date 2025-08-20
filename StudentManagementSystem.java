import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

// Student class to represent student data
class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String course;
    private double gpa;
    
    public Student(int id, String name, String email, String phone, String course, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.gpa = gpa;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    
    public Object[] toArray() {
        return new Object[]{id, name, email, phone, course, gpa};
    }
}

// Main application class
public class StudentManagementSystem extends JFrame {
    private List<Student> students;
    private DefaultTableModel tableModel;
    private JTable studentTable;
    private JTextField idField, nameField, emailField, phoneField, courseField, gpaField;
    private JButton addBtn, updateBtn, deleteBtn, clearBtn, searchBtn;
    private JTextField searchField;
    private int nextId = 1;
    
    public StudentManagementSystem() {
        students = new ArrayList<>();
        initializeGUI();
        addSampleData();
    }
    
    private void initializeGUI() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create main panels
        JPanel topPanel = createInputPanel();
        JPanel centerPanel = createTablePanel();
        JPanel bottomPanel = createButtonPanel();
        
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        setSize(900, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        panel.setBackground(new Color(240, 248, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Create input fields
        idField = new JTextField(10);
        idField.setEditable(false);
        nameField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        courseField = new JTextField(15);
        gpaField = new JTextField(10);
        
        // Add labels and fields
        String[] labels = {"ID:", "Name:", "Email:", "Phone:", "Course:", "CGPA:"};
        JTextField[] fields = {idField, nameField, emailField, phoneField, courseField, gpaField};
        
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = (i % 3) * 2;
            gbc.gridy = i / 3;
            gbc.anchor = GridBagConstraints.EAST;
            panel.add(new JLabel(labels[i]), gbc);
            
            gbc.gridx++;
            gbc.anchor = GridBagConstraints.WEST;
            panel.add(fields[i], gbc);
        }
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Records"));
        
        // Create table
        String[] columns = {"ID", "Name", "Email", "Phone", "Course", "CGPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                populateFields();
            }
        });
        
        // Style the table
        studentTable.setRowHeight(25);
        studentTable.getTableHeader().setBackground(new Color(70, 130, 180));
        studentTable.getTableHeader().setForeground(Color.WHITE);
        studentTable.setGridColor(Color.LIGHT_GRAY);
        studentTable.setSelectionBackground(new Color(184, 207, 229));
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search by Name:"));
        searchField = new JTextField(20);
        searchBtn = new JButton("Search");
        searchBtn.setBackground(new Color(60, 179, 113));
        searchBtn.setForeground(Color.WHITE);
        
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBackground(new Color(245, 245, 245));
        
        addBtn = new JButton("Add Student");
        updateBtn = new JButton("Update Student");
        deleteBtn = new JButton("Delete Student");
        clearBtn = new JButton("Clear Fields");
        
        // Style buttons
        JButton[] buttons = {addBtn, updateBtn, deleteBtn, clearBtn};
        Color[] colors = {
            new Color(34, 139, 34),   // Green for Add
            new Color(255, 140, 0),   // Orange for Update
            new Color(220, 20, 60),   // Red for Delete
            new Color(70, 130, 180)   // Blue for Clear
        };
        
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBackground(colors[i]);
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setPreferredSize(new Dimension(120, 35));
            buttons[i].setFocusPainted(false);
            panel.add(buttons[i]);
        }
        
        // Add action listeners
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        clearBtn.addActionListener(e -> clearFields());
        searchBtn.addActionListener(e -> searchStudent());
        
        return panel;
    }
    
    private void addStudent() {
        if (validateInput()) {
            try {
                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                String course = courseField.getText().trim();
                double gpa = Double.parseDouble(gpaField.getText().trim());
                
                Student student = new Student(nextId++, name, email, phone, course, gpa);
                students.add(student);
                tableModel.addRow(student.toArray());
                
                clearFields();
                JOptionPane.showMessageDialog(this, "Student added successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid CGPA!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to update!", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (validateInput()) {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                String course = courseField.getText().trim();
                double gpa = Double.parseDouble(gpaField.getText().trim());
                
                // Find and update student
                for (Student student : students) {
                    if (student.getId() == id) {
                        student.setName(name);
                        student.setEmail(email);
                        student.setPhone(phone);
                        student.setCourse(course);
                        student.setGpa(gpa);
                        break;
                    }
                }
                
                // Update table
                Object[] rowData = {id, name, email, phone, course, gpa};
                for (int i = 0; i < tableModel.getColumnCount(); i++) {
                    tableModel.setValueAt(rowData[i], selectedRow, i);
                }
                
                clearFields();
                JOptionPane.showMessageDialog(this, "Student updated successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid CGPA!", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!", 
                "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this student?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            
            // Remove from list
            students.removeIf(student -> student.getId() == id);
            
            // Remove from table
            tableModel.removeRow(selectedRow);
            
            clearFields();
            JOptionPane.showMessageDialog(this, "Student deleted successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void searchStudent() {
        String searchName = searchField.getText().trim().toLowerCase();
        if (searchName.isEmpty()) {
            refreshTable();
            return;
        }
        
        tableModel.setRowCount(0);
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(searchName)) {
                tableModel.addRow(student.toArray());
            }
        }
        
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No students found with that name!", 
                "Search Result", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        }
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseField.setText("");
        gpaField.setText("");
        searchField.setText("");
        studentTable.clearSelection();
        refreshTable();
    }
    
    private void populateFields() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow != -1) {
            idField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
            emailField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            phoneField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            courseField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            gpaField.setText(tableModel.getValueAt(selectedRow, 5).toString());
        }
    }
    
    private boolean validateInput() {
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter student name!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (emailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email address!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (courseField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter course!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double gpa = Double.parseDouble(gpaField.getText().trim());
            if (gpa < 0.0 || gpa > 10.0) {
                JOptionPane.showMessageDialog(this, "CGPA must be between 0.0 and 10.0!", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid CGPA!", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student student : students) {
            tableModel.addRow(student.toArray());
        }
    }
    
    private void addSampleData() {
        // No default students - start with empty table
        refreshTable();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentManagementSystem();
        });
    }
}