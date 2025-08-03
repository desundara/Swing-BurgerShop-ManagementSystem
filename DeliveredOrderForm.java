import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
public class DeliveredOrderForm extends JFrame{
	
	private JLabel lblTitle;
	
	private JButton btnSelect;
	private JButton btnBack;
	
	private JLabel lblOrderId;
	private JLabel lblCustId;
	private JLabel lblName;
	private JLabel lblQuantity;
	private JLabel lblTotal;
	private JLabel lblIcet;
	
	private JTable table;
    private DefaultTableModel tableModel;
	private CustomerCollection customerCollection;
	
	public DeliveredOrderForm(CustomerCollection customerCollection){
		setSize(750,400);
		setTitle("Deliver Order");
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.customerCollection=customerCollection;
		setLocationRelativeTo(null);
		
		lblTitle=new JLabel("Delivered Orders");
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
		String[] columnNames = {"Order ID", "Customer ID", "Name", "Order QTY", "Total"};

        Customer[] allCustomers=customerCollection.getAllCustomers();
        int count=0;
		for(int i = 0; i < allCustomers.length; i++){
			if("DELIVERED".equalsIgnoreCase(allCustomers[i].getOrderStatus())){
				count++;
			}
		}

        Object[][] data = new Object[count][5];
		int index = 0;
		for(int i = 0; i < allCustomers.length; i++){
			if ("DELIVERED".equalsIgnoreCase(allCustomers[i].getOrderStatus())){
				data[index][0] = allCustomers[i].getOrderId();
				data[index][1] = allCustomers[i].getCustomerId();
				data[index][2] = allCustomers[i].getName();
				data[index][3] = allCustomers[i].getQuantity();
				data[index][4] = String.format("%.2f", allCustomers[i].getTotal());
				index++;
			}
		}

        // Create DefaultTableModel with override to disable cell editing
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
		
		btnSelect=new JButton("Select And Update Order Details");
		btnSelect.setFont(new Font("",1,20));
		btnSelect.setBackground(new Color(20,164,77));
		btnSelect.setForeground(Color.WHITE);
		btnSelect.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				// Clear existing table data
				tableModel.setRowCount(0); // removes all rows

				// Reload delivered orders
				Customer[] allCustomers = customerCollection.getAllCustomers();
				for(int i = 0; i < allCustomers.length; i++){
					if("DELIVERED".equalsIgnoreCase(allCustomers[i].getOrderStatus())){
						Object[] row = new Object[5];
						row[0] = allCustomers[i].getOrderId();
						row[1] = allCustomers[i].getCustomerId();
						row[2] = allCustomers[i].getName();
						row[3] = allCustomers[i].getQuantity();
						row[4] = String.format("%.2f",allCustomers[i].getTotal());
						tableModel.addRow(row);
					}
				}
			}
		});
			
		buttonPanel.add(btnSelect);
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
	
	}
	
	public static void main(String args[]){
		
	}
}
