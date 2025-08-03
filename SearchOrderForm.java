import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class SearchOrderForm extends JFrame{

	private JButton btnSearch;
	private JButton btnExit;
	
	private JLabel lblTitle;
	private JLabel lblOrderId;
	private JLabel lblName;
	private JLabel lblQuantity;
	private JLabel lblTotal;
	private JLabel lblCustId;
	private JLabel lblStatus;
	private JLabel lblIcet;
	
	private JTextField txtOrderId;
	private JTextField txtCustId;
	private JTextField txtName;
	private JTextField txtQuantity;
	private JTextField txtTotal;
	private JTextField txtStatus;
	
	private CustomerCollection customerCollection;
	public SearchOrderForm(CustomerCollection customerCollection){
		setSize(750,400);
		setTitle("Search Order");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		this.customerCollection=customerCollection;
		
		lblTitle=new JLabel("Search Order Details");
		lblTitle.setFont(new Font("",1,28));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBackground(new Color(220,76,100));
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		add("North",lblTitle);
		
		JPanel buttonPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnSearch=new JButton("Search");
		btnSearch.setFont(new Font("",1,14));
		btnSearch.setBackground(new Color(220,76,100));
		btnSearch.setForeground(Color.WHITE);

		btnSearch.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				try{
					String orderId=txtOrderId.getText().trim();
					Customer customer = customerCollection.searchOrder(orderId);
					if (customer == null){
						JOptionPane.showMessageDialog(null,"Customer not found..");
					}else{
						txtCustId.setText(customer.getCustomerId());
						txtName.setText(customer.getName());
						txtQuantity.setText(String.valueOf(customer.getQuantity()));
						txtTotal.setText(String.format("%.2f",customer.getTotal()));
						txtStatus.setText(customer.getOrderStatus());
					}
				}catch (NumberFormatException ex){
					JOptionPane.showMessageDialog(null, "Invalid Order ID. Please enter a number.");
				}
			}
		});

		buttonPanel.add(btnSearch);
		
		btnExit=new JButton("Exit");
		btnExit.setFont(new Font("",1,14));
		btnExit.setBackground(new Color(220,76,100));
		btnExit.setForeground(Color.WHITE);
		btnExit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
			}
		});
		buttonPanel.add(btnExit);
		add("South",buttonPanel);
		
		JPanel labelPanel=new JPanel(new GridLayout(7,1));
		lblOrderId=new JLabel("Enter OrderID: ");
		lblOrderId.setFont(new Font("",1,14)); 
		lblOrderId.setBorder(BorderFactory.createEmptyBorder(10,40,10,10));
		labelPanel.add(lblOrderId);
		
		lblCustId=new JLabel("Customer ID: ");
		lblCustId.setFont(new Font("",1,14)); 
		lblCustId.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblCustId);
		
		lblName=new JLabel("Name: ");
		lblName.setFont(new Font("",1,14)); 
		lblName.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblName);
		
		lblQuantity=new JLabel("QTY: ");
		lblQuantity.setFont(new Font("",1,14));
		lblQuantity.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblQuantity);
		
		lblTotal=new JLabel("Total: ");
		lblTotal.setFont(new Font("",1,14));
		lblTotal.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblTotal);
		
		lblStatus=new JLabel("Order Status: ");
		lblStatus.setFont(new Font("",1,14));
		lblStatus.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblStatus);
		
		lblIcet=new JLabel("@iCET");
		lblIcet.setFont(new Font("",1,14));
		lblIcet.setForeground(Color.GRAY);
		lblIcet.setAlignmentX(Component.CENTER_ALIGNMENT);
		labelPanel.add(lblIcet);
		
		add("West",labelPanel);
		
		JPanel textPanel=new JPanel(new GridLayout(7,1));
		txtOrderId=new JTextField(8);
		txtOrderId.setFont(new Font("",1,14)); 

		JPanel idTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		idTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		idTextPanel.add(txtOrderId);
		textPanel.add(idTextPanel);
		
		txtCustId=new JTextField(8);
		txtCustId.setFont(new Font("",1,14)); 
		JPanel custIdTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		custIdTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		custIdTextPanel.add(txtCustId);
		textPanel.add(custIdTextPanel);
		
		txtName=new JTextField(15);
		txtName.setFont(new Font("",1,14)); 
		JPanel nameTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		nameTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		nameTextPanel.add(txtName);
		textPanel.add(nameTextPanel);
		
		txtQuantity=new JTextField(8);
		txtQuantity.setFont(new Font("",1,14)); 
		JPanel quantityTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		quantityTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		quantityTextPanel.add(txtQuantity);
		textPanel.add(quantityTextPanel);
		
		txtTotal=new JTextField(15);
		txtTotal.setFont(new Font("",1,14)); 
		JPanel totalTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		totalTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		totalTextPanel.add(txtTotal);
		textPanel.add(totalTextPanel);
		
		txtStatus=new JTextField(15);
		txtStatus.setFont(new Font("",1,14)); 
		JPanel statusTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		statusTextPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 10, 0));
		statusTextPanel.add(txtStatus);
		textPanel.add(statusTextPanel);
		
		add("Center",textPanel);
	}
	
	public static void main(String args[]){
		CustomerCollection customerCollection=new CustomerCollection();
		new SearchOrderForm(customerCollection).setVisible(true);
	}
}

