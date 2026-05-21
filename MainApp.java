import javax.swing.*;
import java.awt.event.*;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginForm();
        });
    }
}

class LoginForm extends JFrame {
    public LoginForm() {
        setTitle("Login Form");
        setSize(350, 220);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblUser = new JLabel("User Name:");
        lblUser.setBounds(30, 30, 100, 25);
        add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(120, 30, 160, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 70, 100, 25);
        add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(120, 70, 160, 25);
        add(txtPass);

        JButton btnConnect = new JButton("Connect");
        btnConnect.setBounds(40, 120, 100, 30);
        add(btnConnect);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(180, 120, 100, 30);
        add(btnExit);

        btnConnect.addActionListener(e -> {
            String username = txtUser.getText();
            String password = new String(txtPass.getPassword());

            if (username.equals("Teta") && password.equals("1234k")) {
                this.dispose(); 
                new MainWindow(); 
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}

class MainWindow extends JFrame {
    public MainWindow() {
        setTitle("Assignment - Main System");
        setSize(600, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menuFile = new JMenu("File");
        menuBar.add(menuFile);

        JMenu openMenu = new JMenu("Open");
        menuFile.add(openMenu);

        JMenuItem clientFormItem = new JMenuItem("Client Form");
        JMenuItem productFormItem = new JMenuItem("Product Form");
        JMenuItem supplyFormItem = new JMenuItem("Supply Form");
        openMenu.add(clientFormItem);
        openMenu.add(productFormItem);
        openMenu.add(supplyFormItem);

        JMenuItem exitItem = new JMenuItem("Exit");
        menuFile.add(exitItem);

        JMenu menuHelp = new JMenu("Help");
        menuBar.add(menuHelp);
        JMenuItem aboutHelp = new JMenuItem("About Help");
        menuHelp.add(aboutHelp);

        clientFormItem.addActionListener(e -> new ClientForm());
        productFormItem.addActionListener(e -> new ProductForm());
        supplyFormItem.addActionListener(e -> new SupplyWindow());
        exitItem.addActionListener(e -> System.exit(0));
        
        aboutHelp.addActionListener(e -> 
            JOptionPane.showMessageDialog(this, "Help Content: Use File -> Open to navigate forms.", "Help", JOptionPane.INFORMATION_MESSAGE)
        );

        setVisible(true);
    }
}

class ClientForm extends JFrame {
    public ClientForm() {
        setTitle("Client Form");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblFName = new JLabel("First Name:");
        lblFName.setBounds(30, 30, 100, 25);
        add(lblFName);
        JTextField txtFName = new JTextField();
        txtFName.setBounds(140, 30, 180, 25);
        add(txtFName);

        JLabel lblLName = new JLabel("Last Name:");
        lblLName.setBounds(30, 70, 100, 25);
        add(lblLName);
        JTextField txtLName = new JTextField();
        txtLName.setBounds(140, 70, 180, 25);
        add(txtLName);

        JLabel lblSex = new JLabel("Sex:");
        lblSex.setBounds(30, 110, 100, 25);
        add(lblSex);
        
        String[] genders = {"Male", "Female"};
        JComboBox<String> cbSex = new JComboBox<>(genders);
        cbSex.setBounds(140, 110, 180, 25);
        add(cbSex);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(20, 200, 75, 30);
        add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(105, 200, 75, 30);
        add(btnDelete);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(190, 200, 80, 30);
        add(btnUpdate);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(280, 200, 75, 30);
        add(btnExit);

        btnExit.addActionListener(e -> dispose());
        btnSave.addActionListener(e -> JOptionPane.showMessageDialog(this, "Client Saved Successfully!"));

        setVisible(true);
    }
}

class ProductForm extends JFrame {
    public ProductForm() {
        setTitle("Form Product");
        setSize(450, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblItemId = new JLabel("Item ID:");
        lblItemId.setBounds(30, 30, 100, 25);
        add(lblItemId);

        JTextField txtItemId = new JTextField();
        txtItemId.setBounds(150, 30, 180, 25);
        add(txtItemId);

        JLabel lblDesignation = new JLabel("Designation:");
        lblDesignation.setBounds(30, 70, 100, 25);
        add(lblDesignation);
        JTextField txtDesignation = new JTextField();
        txtDesignation.setBounds(150, 70, 180, 25);
        add(txtDesignation);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(30, 110, 100, 25);
        add(lblQuantity);

        JTextField txtQuantity = new JTextField();
        txtQuantity.setBounds(150, 110, 180, 25);
        add(txtQuantity);

        JLabel lblUnitPrice = new JLabel("Unit Price:");
        lblUnitPrice.setBounds(30, 150, 100, 25);
        add(lblUnitPrice);

        JTextField txtUnitPrice = new JTextField();
        txtUnitPrice.setBounds(150, 150, 180, 25);
        add(txtUnitPrice);

        JLabel lblTotalPrice = new JLabel("Total Price:");
        lblTotalPrice.setBounds(30, 190, 100, 25);
        add(lblTotalPrice);

        JTextField txtTotalPrice = new JTextField();
        txtTotalPrice.setBounds(150, 190, 180, 25);
        txtTotalPrice.setEditable(true);
        add(txtTotalPrice);

        JButton btnCalculate = new JButton("Calculate");
        btnCalculate.setBounds(15, 260, 95, 30);
        add(btnCalculate);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(120, 260, 70, 30);
        add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(200, 260, 75, 30);
        add(btnDelete);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(285, 260, 80, 30);
        add(btnUpdate);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(375, 260, 65, 30);
        add(btnExit);

        btnCalculate.addActionListener(e -> {
            try {
                int qty = Integer.parseInt(txtQuantity.getText());
                double price = Double.parseDouble(txtUnitPrice.getText());
                txtTotalPrice.setText(String.valueOf(qty * price));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnExit.addActionListener(e -> dispose());
        btnSave.addActionListener(e -> JOptionPane.showMessageDialog(this, "Product Saved!"));

        setVisible(true);
    }
}

class SupplyWindow extends JFrame {
    public SupplyWindow() {
        setTitle("Supply Form");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblSupplyId = new JLabel("Supply ID:");
        lblSupplyId.setBounds(30, 30, 100, 25);
        add(lblSupplyId);

        JTextField txtSupplyId = new JTextField();
        txtSupplyId.setBounds(140, 30, 180, 25);
        add(txtSupplyId);

        JLabel lblSupplierName = new JLabel("Supplier Name:");
        lblSupplierName.setBounds(30, 70, 100, 25);
        add(lblSupplierName);

        JTextField txtSupplierName = new JTextField();
        txtSupplierName.setBounds(140, 70, 180, 25);
        add(txtSupplierName);

        JLabel lblItemSupplied = new JLabel("Item Supplied:");
        lblItemSupplied.setBounds(30, 110, 100, 25);
        add(lblItemSupplied);

        JTextField txtItemSupplied = new JTextField();
        txtItemSupplied.setBounds(140, 110, 180, 25);
        add(txtItemSupplied);

        JLabel lblDate = new JLabel("Supply Date:");
        lblDate.setBounds(30, 150, 100, 25);
        add(lblDate);

        JTextField txtDate = new JTextField("YYYY-MM-DD");
        txtDate.setBounds(140, 150, 180, 25);
        add(txtDate);

        JButton btnSave = new JButton("Save");
        btnSave.setBounds(20, 220, 75, 30);
        add(btnSave);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(105, 220, 75, 30);
        add(btnDelete);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(190, 220, 80, 30);
        add(btnUpdate);

        JButton btnExit = new JButton("Exit");
        btnExit.setBounds(280, 220, 75, 30);
        add(btnExit);

        btnExit.addActionListener(e -> dispose());
        btnSave.addActionListener(e -> JOptionPane.showMessageDialog(this, "Supply Entry Recorded Successfully!"));

        setVisible(true);
    }
}