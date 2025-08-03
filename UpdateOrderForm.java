import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class UpdateOrderForm extends JFrame{
	private JButton btnUpdate;
	private JButton btnBack;
	
	private JLabel lblTitle;
	private JLabel lblStatus;
	private JLabel lblOrderId;
	private JLabel lblName;
	private JLabel lblQuantity;
	private JLabel lblTotal;
	private JLabel lblCustId;
	private JLabel lblIcet;
	private JLabel lblCannotUpdateMessage;
	
	private JTextField txtOrderId;
	private JTextField txtCustId;
	private JTextField txtName;
	private JTextField txtQuantity;
	private JTextField txtTotal;
	private JTextField txtStatus;
	
	private JComboBox<String> cmbOrderStatus;
	
	private CustomerCollection customerCollection;
	public UpdateOrderForm(CustomerCollection customerCollection){
		setSize(750,400);
		setTitle("Update Order");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		this.customerCollection=customerCollection;
		
		lblTitle=new JLabel("Update Order");
		lblTitle.setFont(new Font("",1,30));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBackground(new Color(220,76,100));
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		add("North",lblTitle);
		
		JPanel labelPanel=new JPanel(new GridLayout(6,1));
		lblStatus=new JLabel("Order Status");
		lblStatus.setFont(new Font("",1,14)); 
		lblStatus.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblStatus);
		
		lblOrderId=new JLabel("Order ID ");
		lblOrderId.setFont(new Font("",1,14)); 
		lblOrderId.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblOrderId);
		
		lblCustId=new JLabel("Customer ID ");
		lblCustId.setFont(new Font("",1,14)); 
		lblCustId.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblCustId);
		
		lblName=new JLabel("Name ");
		lblName.setFont(new Font("",1,14)); 
		lblName.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblName);
		
		lblQuantity=new JLabel("Order QTY ");
		lblQuantity.setFont(new Font("",1,14));
		lblQuantity.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblQuantity);
		
		lblTotal=new JLabel("Total ");
		lblTotal.setFont(new Font("",1,14));
		lblTotal.setBorder(BorderFactory.createEmptyBorder(10,80,10,10));
		labelPanel.add(lblTotal);
		
		add("West",labelPanel);
		
		JPanel buttonPanel=new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
		buttonPanel.add(Box.createHorizontalStrut(10));
		
		lblIcet=new JLabel("@iCET");
		lblIcet.setFont(new Font("",1,14));
		lblIcet.setForeground(Color.GRAY);
		lblIcet.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttonPanel.add(lblIcet);
		buttonPanel.add(Box.createHorizontalStrut(10));
		buttonPanel.add(Box.createHorizontalGlue());
		
		btnUpdate=new JButton("Update Order");
		btnUpdate.setFont(new Font("",1,20));
		btnUpdate.setBackground(new Color(20,164,77));
		btnUpdate.setForeground(Color.WHITE);
		btnUpdate.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String orderId=txtOrderId.getText().trim();
				if(orderId.isEmpty()){
					JOptionPane.showMessageDialog(null, "Enter a valid Order ID", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				String custId = txtCustId.getText().trim();
				String name = txtName.getText().trim();
				String qtyStr = txtQuantity.getText().trim();
				String totalStr = txtTotal.getText().trim();
				String status = (String) cmbOrderStatus.getSelectedItem();
				
				int quantity;
				double total;
				try {
					quantity = Integer.parseInt(qtyStr);
					total = Double.parseDouble(totalStr);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Quantity and Total must be valid numbers", "Input Error", JOptionPane.ERROR_MESSAGE);
					return;
				}	
				Customer customer=customerCollection.searchOrder(orderId);
				if(customer != null){
					if(!customer.getOrderStatus().equalsIgnoreCase("PREPARING")){
						JOptionPane.showMessageDialog(null, 
							"This order is not in PREPARING state, cannot update.", 
							"Update Failed", 
							JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					// Update values
					customer.setCustomerId(custId);
					customer.setName(name);
					customer.setQuantity(quantity);
					customer.setTotal(total);
					customer.setOrderStatus(status);
					
					customerCollection.updateCustomer(customer);


					JOptionPane.showMessageDialog(null, 
						"Order updated successfully", 
						"Success", 
						JOptionPane.INFORMATION_MESSAGE);
				}else{
					JOptionPane.showMessageDialog(null, "Order not found", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		buttonPanel.add(btnUpdate);
		buttonPanel.add(Box.createHorizontalStrut(20));
		
		btnBack=new JButton("Back");
		btnBack.setFont(new Font("",1,20)); 
		btnBack.setBackground(new Color(220,76,100));
		btnBack.setForeground(Color.WHITE);
		btnBack.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				dispose();
			}
		});	
		buttonPanel.add(btnBack);
		buttonPanel.add(Box.createHorizontalStrut(20));
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(0,0,10,10));
		
		add("South",buttonPanel);
		
		JPanel textPanel=new JPanel(new GridLayout(6,1));
		
		// Create ComboBox instead
		String[] orderStatuses = {"PREPARING", "DELIVERED", "CANCEL"};
		cmbOrderStatus=new JComboBox<>(orderStatuses);
		cmbOrderStatus.setFont(new Font("", Font.BOLD, 14));

		// Add combo box to the layout instead of text field
		JPanel statusComboPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		statusComboPanel.add(cmbOrderStatus);
		statusComboPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
		textPanel.add(statusComboPanel);
		
		lblCannotUpdateMessage = new JLabel("");
		lblCannotUpdateMessage.setForeground(Color.RED);
		statusComboPanel.add(lblCannotUpdateMessage);
		
		txtOrderId=new JTextField(8);
		txtOrderId.setFont(new Font("",1,14));
		txtOrderId.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				String orderId=txtOrderId.getText().trim();
				if(orderId.isEmpty()) return;

				Customer customer=customerCollection.searchOrder(orderId);
				if(customer != null){
					String status = customer.getOrderStatus().toUpperCase();
					if(status.equals("PREPARING")) {
						lblCannotUpdateMessage.setText("");
						txtCustId.setText(customer.getCustomerId());
						txtName.setText(customer.getName());
						txtQuantity.setText(String.valueOf(customer.getQuantity()));
						txtTotal.setText(String.valueOf(customer.getTotal()));
						cmbOrderStatus.setSelectedItem("PREPARING");
					} else {
						lblCannotUpdateMessage.setText("This order has been " + status.toLowerCase() + ", sorry you can not update this order");
						txtCustId.setText("");
						txtName.setText("");
						txtQuantity.setText("");
						txtTotal.setText("");
					}
				}else{
					JOptionPane.showMessageDialog(null, 
						"Order not found", 
						"Invalid Order", 
						JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		
		JPanel idTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		idTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		idTextPanel.add(txtOrderId);
		textPanel.add(idTextPanel);
		
		txtCustId=new JTextField(8);
		txtCustId.setFont(new Font("",1,14)); 
		JPanel custIdTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		custIdTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		custIdTextPanel.add(txtCustId);
		textPanel.add(custIdTextPanel);
		
		txtName=new JTextField(15);
		txtName.setFont(new Font("",1,14)); 
		JPanel nameTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		nameTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		nameTextPanel.add(txtName);
		textPanel.add(nameTextPanel);
		
		txtQuantity=new JTextField(8);
		txtQuantity.setFont(new Font("",1,14)); 
		JPanel quantityTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		quantityTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		quantityTextPanel.add(txtQuantity);
		textPanel.add(quantityTextPanel);
		
		txtTotal=new JTextField(15);
		txtTotal.setFont(new Font("",1,14)); 
		JPanel totalTextPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
		totalTextPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
		totalTextPanel.add(txtTotal);
		textPanel.add(totalTextPanel);

		add("Center",textPanel);
		
	}
	
	public static void main(String args[]){

	}
}
