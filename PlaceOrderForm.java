import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PlaceOrderForm extends JFrame{
	private JLabel lblTitle;
	
	private JButton btnAdd;
	private JButton btnExit;
	private JButton btnCancel;
	private JButton btnHome;
	
	private JLabel lblOrderId;
	private JLabel lblCustomerId;
	private JLabel lblName;
	private JLabel lblStatus;
	private JLabel lblNetTotal;
	
	private JTextField txtOrderId;
	private JTextField txtCustomerId;
	private JTextField txtName;
	private JTextField txtQuantity;
	
	public static final Color Red=Color.RED;
	
	private CustomerCollection customerCollection;
	
	public PlaceOrderForm(CustomerCollection customerCollection){
		setSize(750,400);
		setTitle("Place Order");
		this.customerCollection=customerCollection;
		
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		
		////// Left Panel ///////
		JPanel leftPanel=new JPanel();
		leftPanel.setBackground(Color.WHITE);
		leftPanel.setPreferredSize(new Dimension(300,400));
		leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
		
		lblTitle=new JLabel("Place Order");
		lblTitle.setFont(new Font("",1,30));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBackground(new Color(220,76,100));
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		add("North",lblTitle);
		
		////// Right Panel ///////
		JPanel rightButtonPanel=new JPanel();
		rightButtonPanel.setLayout(new BoxLayout(rightButtonPanel, BoxLayout.Y_AXIS));
		rightButtonPanel.setBorder(BorderFactory.createEmptyBorder(50, 10, 50, 10)); // optional padding
		rightButtonPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
		
		btnAdd=new JButton("Place Order");
		btnAdd.setPreferredSize(new Dimension(250,30));
		btnAdd.setMaximumSize(new Dimension(180,30));
		btnAdd.setFont(new Font("",1,16));
		btnAdd.setBackground(new Color(20,164,77));
		btnAdd.setForeground(Color.WHITE);
		btnAdd.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				String orderId=customerCollection.generateOrderId();
				String customerId=txtCustomerId.getText().trim();
				String name=txtName.getText().trim();
				String quantityStr=txtQuantity.getText().trim();

				// Mobile number validation: must start with 07 and be exactly 10 digits
				if(!(customerId.startsWith("0") && customerId.length() == 10 && customerId.chars().allMatch(Character::isDigit))){
					JOptionPane.showMessageDialog(null,"Please enter a valid mobile number (10 digits starting with 0)");
					txtCustomerId.requestFocus();
					return;
				}

				// Name validation
				if(name.isEmpty()){
					JOptionPane.showMessageDialog(null, "Please enter the customer name.");
					txtName.requestFocus();
					return;
				}

				// Quantity validation
				if(quantityStr.isEmpty()){
					JOptionPane.showMessageDialog(null, "Please enter burger quantity.");
					txtQuantity.requestFocus();
					return;
				}
				
				int quantity;
				try{
					quantity = Integer.parseInt(quantityStr);
					if(quantity <= 0){
						JOptionPane.showMessageDialog(null, "Quantity must be a positive number.");
						txtQuantity.requestFocus();
						return;
					}
				}catch(NumberFormatException e){
					JOptionPane.showMessageDialog(null, "Please enter a valid numeric quantity.");
					txtQuantity.requestFocus();
					return;
				}
				
				orderId=customerCollection.generateOrderId();
				txtOrderId.setText(orderId);
				String status="PREPARING";
				Customer customer=new Customer(orderId,customerId,name,quantity,status);				
				boolean isAdded=customerCollection.addCustomer(customer);
				if(isAdded){
					double netTotal=customer.getTotal();
					lblNetTotal.setText("NET Total: "+String.format("%.2f",netTotal));
					JOptionPane.showMessageDialog(null,"Order Placed Successfully");
				}
				txtOrderId.setText(customerCollection.generateOrderId());
				txtCustomerId.setText("");	
				txtName.setText("");	
				txtName.requestFocus();
				txtQuantity.setText("");	
			}
		});
		rightButtonPanel.add(btnAdd);
		
		rightButtonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
		
		btnHome=new JButton("Back to Home Page");
		btnHome.setFont(new Font("",1,16));
		btnHome.setBackground(new Color(220,76,100));
		btnHome.setForeground(Color.WHITE); 
		btnHome.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				new SwingBurgerShop().setVisible(true);
			}
		});
		rightButtonPanel.add(btnHome);
		
		rightButtonPanel.add(Box.createRigidArea(new Dimension(0, 20)));
		btnCancel=new JButton("Cancel");
		btnCancel.setFont(new Font("",1,16));
		btnCancel.setMaximumSize(new Dimension(180, 30));
		btnCancel.setBackground(new Color(220,76,100));
		btnCancel.setForeground(Color.WHITE);
		btnCancel.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt){
				dispose();	
			}
		});
		rightButtonPanel.add(btnCancel);
		
		rightButtonPanel.add(Box.createRigidArea(new Dimension(0, 40)));
		
		lblNetTotal=new JLabel("NET Total:");
		lblNetTotal.setFont(new Font("",1,14)); 
		rightButtonPanel.add(lblNetTotal);
		
		add(rightButtonPanel, BorderLayout.EAST);
		
		///////////////////////////////
		JPanel labelPanel=new JPanel(new GridLayout(5,1));
		lblOrderId=new JLabel("Order Id:");
		lblOrderId.setFont(new Font("",1,14)); 
		labelPanel.add(lblOrderId);
		
		lblCustomerId=new JLabel("Customer Id:");
		lblCustomerId.setFont(new Font("",1,14)); 
		labelPanel.add(lblCustomerId);
		
		lblName=new JLabel("Customer Name:");
		lblName.setFont(new Font("",1,14)); 
		labelPanel.add(lblName);
		
		JLabel lblQuantity=new JLabel("Burger QTY:");
		lblQuantity.setFont(new Font("",1,14));
		labelPanel.add(lblQuantity);
		
		lblStatus=new JLabel("Order Status:");
		lblStatus.setFont(new Font("",1,14)); 
		labelPanel.add(lblStatus);
		
		add("West",labelPanel);
		
		rightButtonPanel.add(Box.createVerticalGlue());
		JPanel textPanel=new JPanel(new GridLayout(5,1));
		
		txtOrderId=new JTextField(6);
		txtOrderId.setFont(new Font("",1,14)); 
		txtOrderId.setEditable(false);
		String orderId=customerCollection.generateOrderId();
		txtOrderId.setText(orderId);
		JPanel orderIdTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		orderIdTextPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
		orderIdTextPanel.add(txtOrderId);
		textPanel.add(orderIdTextPanel);
		
		txtCustomerId=new JTextField(10);
		txtCustomerId.setFont(new Font("",1,14)); 
		JPanel idTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		idTextPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
		idTextPanel.add(txtCustomerId);
		textPanel.add(idTextPanel);
		
		txtName=new JTextField(15);
		txtName.setFont(new Font("",1,14)); 
		JPanel nameTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		nameTextPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
		nameTextPanel.add(txtName);
		textPanel.add(nameTextPanel);
		
		txtQuantity=new JTextField(10);
		txtQuantity.setFont(new Font("",1,14));
		JPanel quantityPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		quantityPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
		quantityPanel.add(txtQuantity);
		textPanel.add(quantityPanel);
		
		JLabel lblStatusPrepare=new JLabel("PREPARING");
		lblStatusPrepare.setFont(new Font("",1,14));
		textPanel.add(lblStatusPrepare);
		
		add("Center",textPanel);
	}
	public static void main(String args[]){

	}
}

