import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class SearchCustomerForm extends JFrame {

    private JButton btnSearch;
    private JButton btnExit;

    private JLabel lblCustId;
    private JLabel lblName;
    private JLabel lblIcet;

    private JTextField txtCustId;
    private JTextField txtName;

    private JTable orderTable;
    private DefaultTableModel tableModel;

    private CustomerCollection customerCollection;

    public SearchCustomerForm(CustomerCollection customerCollection) {
        setSize(750, 500);
        setTitle("Search Customer");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        this.customerCollection = customerCollection;

        JLabel lblTitle = new JLabel("Search Customer", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBackground(new Color(220, 76, 100));
        lblTitle.setOpaque(true);
        lblTitle.setPreferredSize(new Dimension(700, 50));
        add(lblTitle, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("", Font.BOLD, 14));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setBackground(new Color(220, 76, 100));

        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String custId = txtCustId.getText().trim();
                    Customer customer = customerCollection.searchCustomer(custId);
                    if (customer == null) {
                        JOptionPane.showMessageDialog(null, "Customer not found..");
                        txtName.setText("");
                        tableModel.setRowCount(0);
                    } else {
                        txtName.setText(customer.getName());
                        tableModel.setRowCount(0);
                        tableModel.addRow(new Object[]{customer.getOrderId(), customer.getQuantity(), customer.getTotal()});
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid Customer ID. Please enter a number.");
                }
            }
        });

        buttonPanel.add(btnSearch);

        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("", Font.BOLD, 14));
        btnExit.setForeground(Color.WHITE);
        btnExit.setBackground(new Color(220, 76, 100));
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        buttonPanel.add(btnExit);
        add("South", buttonPanel);

		JPanel inputPanel = new JPanel(new GridBagLayout());
		inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 10, 10));
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5,5,5,5);
		gbc.anchor = GridBagConstraints.WEST;

		lblCustId = new JLabel("Enter Customer ID: ");
		lblCustId.setFont(new Font("", Font.BOLD, 14));
		gbc.gridx = 0;
		gbc.gridy = 0;
		inputPanel.add(lblCustId, gbc);

		txtCustId = new JTextField(10);
		txtCustId.setFont(new Font("", Font.BOLD, 14));
		gbc.gridx = 1;
		gbc.gridy = 0;
		inputPanel.add(txtCustId, gbc);

		lblName = new JLabel("Name: ");
		lblName.setFont(new Font("", Font.BOLD, 14));
		gbc.gridx = 0;
		gbc.gridy = 1;
		inputPanel.add(lblName, gbc);

		txtName = new JTextField(15);
		txtName.setFont(new Font("", Font.BOLD, 14));
		gbc.gridx = 1;
		gbc.gridy = 1;
		inputPanel.add(txtName, gbc);

		String[] columnNames = {"Order ID", "Order QTY", "Total"};
		tableModel = new DefaultTableModel(columnNames, 0);
		orderTable = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(orderTable);
		scrollPane.setPreferredSize(new Dimension(400, 120));
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.gridwidth = 2;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		inputPanel.add(scrollPane, gbc);

		add("West", inputPanel);
	}

    public static void main(String args[]){

    }
}
