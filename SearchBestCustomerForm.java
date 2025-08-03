import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
public class SearchBestCustomerForm extends JFrame{
	
	private JLabel lblTitle;
	
	private JButton btnBack;

	private JLabel lblIcet;
	
	private JTable table;
    private DefaultTableModel tableModel;
	private CustomerCollection customerCollection;
	
	public SearchBestCustomerForm(CustomerCollection customerCollection){
		setSize(750,400);
		setTitle("Deliver Order");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		this.customerCollection=customerCollection;
		
		lblTitle=new JLabel("Search Best Customers");
		lblTitle.setFont(new Font("",1,26));
		lblTitle.setForeground(Color.WHITE);
		lblTitle.setBackground(new Color(220,76,100));
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(JLabel.CENTER);
		
		JPanel titlePanel = new JPanel(new BorderLayout());
		titlePanel.add(lblTitle, BorderLayout.CENTER);
		titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
		
		add(titlePanel, BorderLayout.NORTH);
		
		//Add table
		String[] columnNames = {"Customer ID", "Name", "Total"};

		Customer[] sortedCustomers=customerCollection.getBestCustomer();
		Object[][] data=new Object[sortedCustomers.length][3];

		for(int i=0; i<sortedCustomers.length; i++){
			data[i][0] = sortedCustomers[i].getCustomerId();
			data[i][1] = sortedCustomers[i].getName();
			data[i][2] = String.format("%.2f", sortedCustomers[i].getTotal());
		}

		tableModel=new DefaultTableModel(data, columnNames){
			public boolean isCellEditable(int row, int column){
				return false;
			}
		};

        table=new JTable(tableModel);
        JScrollPane scrollPane=new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
		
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
	
	}
	
	public static void main(String args[]){
		CustomerCollection customerCollection=new CustomerCollection();
		new SearchBestCustomerForm(customerCollection).setVisible(true);
	}
}
