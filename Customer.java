public class Customer{
	private String orderId;
	private String customerId;
	private String name;
	private int quantity;
	private double total;
	private String status;
	private int orderCounter=5;

	private static final int BURGER_PRICE = 500;
	
	public Customer(){
	
	}
	public Customer(String orderId, String customerId, String name, int quantity, String status){
		setOrderId(orderId);
		setCustomerId(customerId);
		setName(name);
		setQuantity(quantity);
		setOrderStatus(status);
		setTotal(quantity*BURGER_PRICE);
	}
	public void setOrderId(String orderId){
		this.orderId=orderId;
	}
	public void setCustomerId(String customerId){
		this.customerId=customerId;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setQuantity(int quantity){
		this.quantity=quantity;
	}
	public void setTotal(double total){
		this.total=total;
	}
	public void setOrderStatus(String orderStatus){
        if(orderStatus != null && (orderStatus.equals("PREPARING") || orderStatus.equals("DELIVERED") || orderStatus.equals("CANCELLED"))){
            this.status=orderStatus;
        }else{
            this.status="PREPARING";
        }
    }
    public String getOrderId(){
		return orderId;
	}
	public String getCustomerId(){
		return customerId;
	}
	public int getQuantity(){
		return quantity;
	}		
	public String getName(){
		return name;
	}		
	public double getTotal(){
		return quantity*BURGER_PRICE;
	}
	public String getOrderStatus(){
        return status;
    }
	public boolean equals(Customer customer){
		return this.customerId.equalsIgnoreCase(customer.customerId);
	}
}	
