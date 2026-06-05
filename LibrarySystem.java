import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
 
class EmptyFieldException extends Exception {
    public EmptyFieldException(String message) {
        super(message);
    }
}
 
class InvalidRollNumberException extends Exception {
    public InvalidRollNumberException(String message) {
        super(message);
    }
}
 
class InvalidDateException extends Exception {
    public InvalidDateException(String message) {
        super(message);
    }
}
 
class NullSelectionException extends Exception {
    public NullSelectionException(String message) {
        super(message);
    }
}
 
class BookAlreadyIssuedException extends Exception {
    public BookAlreadyIssuedException(String message) {
        super(message);
    }
}
 
public class LibrarySystem extends JFrame implements ActionListener {
 
    JLabel lblName, lblRoll, lblBookTitle, lblCategory, lblIssueDate, lblReturnDate, lblRemarks, lblEdition;
    JTextField txtName, txtRoll, txtBookTitle;
    JTextArea txtRemarks;
    JComboBox<String> cmbCategory;
    JRadioButton rbNew, rbOld;
    ButtonGroup bgEdition;
    JButton btnIssue, btnReset, btnExit;
    JLabel lblIssueDateVal, lblReturnDateVal;
 
    public LibrarySystem() {
        setTitle("Library Book Issue System");
        setSize(520, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
 
        JLabel lblHeading = new JLabel("LIBRARY BOOK ISSUE SYSTEM");
        lblHeading.setBounds(100, 15, 320, 30);
        add(lblHeading);
 
        lblName = new JLabel("Student Name:");
        lblName.setBounds(40, 65, 130, 25);
        add(lblName);
 
        lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(40, 105, 130, 25);
        add(lblRoll);
 
        lblBookTitle = new JLabel("Book Title:");
        lblBookTitle.setBounds(40, 145, 130, 25);
        add(lblBookTitle);
 
        lblCategory = new JLabel("Book Category:");
        lblCategory.setBounds(40, 185, 130, 25);
        add(lblCategory);
 
        lblEdition = new JLabel("Book Type:");
        lblEdition.setBounds(40, 225, 130, 25);
        add(lblEdition);
 
        lblIssueDate = new JLabel("Issue Date:");
        lblIssueDate.setBounds(40, 265, 130, 25);
        add(lblIssueDate);
 
        lblReturnDate = new JLabel("Return Date:");
        lblReturnDate.setBounds(40, 305, 130, 25);
        add(lblReturnDate);
 
        lblRemarks = new JLabel("Remarks:");
        lblRemarks.setBounds(40, 345, 130, 25);
        add(lblRemarks);
 
        txtName = new JTextField();
        txtName.setBounds(180, 65, 200, 25);
        add(txtName);
 
        txtRoll = new JTextField();
        txtRoll.setBounds(180, 105, 200, 25);
        add(txtRoll);
 
        txtBookTitle = new JTextField();
        txtBookTitle.setBounds(180, 145, 200, 25);
        add(txtBookTitle);
 
        String[] categories = { "Select Category", "Programming", "Artificial Intelligence", "Databases", "Networking" };
        cmbCategory = new JComboBox<>(categories);
        cmbCategory.setBounds(180, 185, 200, 25);
        add(cmbCategory);
 
        rbNew = new JRadioButton("New Edition");
        rbNew.setBounds(180, 225, 110, 25);
        rbNew.setSelected(true);
 
        rbOld = new JRadioButton("Old Edition");
        rbOld.setBounds(300, 225, 110, 25);
 
        bgEdition = new ButtonGroup();
        bgEdition.add(rbNew);
        bgEdition.add(rbOld);
        add(rbNew);
        add(rbOld);
 
        lblIssueDateVal = new JLabel("14/05/2025");
        lblIssueDateVal.setBounds(180, 265, 200, 25);
        add(lblIssueDateVal);
 
        lblReturnDateVal = new JLabel("28/05/2025");
        lblReturnDateVal.setBounds(180, 305, 200, 25);
        add(lblReturnDateVal);
 
        txtRemarks = new JTextArea();
        JScrollPane scrollRemarks = new JScrollPane(txtRemarks);
        scrollRemarks.setBounds(180, 345, 200, 60);
        add(scrollRemarks);
 
        btnIssue = new JButton("Issue Book");
        btnIssue.setBounds(60, 440, 120, 35);
        btnIssue.addActionListener(this);
        add(btnIssue);
 
        btnReset = new JButton("Reset");
        btnReset.setBounds(195, 440, 120, 35);
        btnReset.addActionListener(this);
        add(btnReset);
 
        btnExit = new JButton("Exit");
        btnExit.setBounds(330, 440, 120, 35);
        btnExit.addActionListener(this);
        add(btnExit);
 
        setVisible(true);
        setLocationRelativeTo(null);
    }
 
    public void actionPerformed(ActionEvent e) {
 
        if (e.getSource() == btnIssue) {
 
            try {
                String name = txtName.getText().trim();
                String roll = txtRoll.getText().trim();
                String bookTitle = txtBookTitle.getText().trim();
 
                // EmptyFieldException
                if (name.isEmpty() || roll.isEmpty() || bookTitle.isEmpty()) {
                    throw new EmptyFieldException("All fields must be filled.");
                }
 
                // InvalidRollNumberException
                if (!roll.matches("L\\dF\\d{2}[A-Z]+\\d{4}")) {
                    throw new InvalidRollNumberException("Invalid roll number. Example: L1F23BSSE0095");
                }
 
                // NullSelectionException
                if (cmbCategory.getSelectedIndex() == 0) {
                    throw new NullSelectionException("Please select a book category.");
                }
 
                // NumberFormatException
                String digits = roll.substring(roll.length() - 4);
                int rollNum = Integer.parseInt(digits);
 
                // InvalidDateException
                int issueDay = Integer.parseInt(lblIssueDateVal.getText().substring(0, 2));
                int returnDay = Integer.parseInt(lblReturnDateVal.getText().substring(0, 2));
                if (returnDay < issueDay) {
                    throw new InvalidDateException("Return date cannot be before issue date.");
                }
 
                // BookAlreadyIssuedException (custom)
                if (rollNum == 0) {
                    throw new BookAlreadyIssuedException("This book is already issued to another student.");
                }
 
                JOptionPane.showMessageDialog(this,
                    "Book issued successfully!\nStudent: " + name + "\nRoll No: " + roll,
                    "Success", JOptionPane.INFORMATION_MESSAGE);
 
            } catch (EmptyFieldException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Empty Field", JOptionPane.ERROR_MESSAGE);
 
            } catch (InvalidRollNumberException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Roll Number", JOptionPane.ERROR_MESSAGE);
 
            } catch (NullSelectionException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "No Category Selected", JOptionPane.ERROR_MESSAGE);
 
            } catch (InvalidDateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Date", JOptionPane.ERROR_MESSAGE);
 
            } catch (BookAlreadyIssuedException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Book Unavailable", JOptionPane.ERROR_MESSAGE);
 
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Roll number must end with digits.", "Format Error", JOptionPane.ERROR_MESSAGE);
 
            } finally {
                JOptionPane.showMessageDialog(this, "Operation Completed.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
 
        } else if (e.getSource() == btnReset) {
            txtName.setText("");
            txtRoll.setText("");
            txtBookTitle.setText("");
            txtRemarks.setText("");
            cmbCategory.setSelectedIndex(0);
            rbNew.setSelected(true);
 
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }
 
    public static void main(String[] args) {
        new LibrarySystem();
    }
}
