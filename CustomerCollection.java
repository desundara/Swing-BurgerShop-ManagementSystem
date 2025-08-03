public class CustomerCollection{
	private Customer[] customerArray={	new Customer("B0001","0771234567","Amali",1,"PREPARING"),
										new Customer("B0002","0711234561","Ruwan",2,"DELIVERED"),
										new Customer("B0003","0741234798","Shehan",3,"CANCELLED"),
										new Customer("B0004","0761234563","Hemal",4,"PREPARING"),
							 		 };
	
	public boolean addCustomer(Customer customer){
		if(customer!=null){
			expandCustomerArray();
			customerArray[customerArray.length-1]=customer;
			return true;
		}
		return false;
	}
	private void expandCustomerArray(){
		Customer[] tempCustomerArray=new Customer[customerArray.length+1];
		for (int i = 0; i < customerArray.length; i++){
			tempCustomerArray[i]=customerArray[i];
		}
		customerArray=tempCustomerArray;
	}
	public Customer[] getAllCustomers(){
		return customerArray;
	}
	
	public String generateOrderId(){
		if(customerArray.length==0){
			return "B0001";
		}else{
			String lastId=customerArray[customerArray.length-1].getOrderId();
			int num = Integer.parseInt(lastId.substring(1));
			num++;
			return String.format("B%04d", num);
		}
	}	
	
	public Customer searchOrder(String orderId){
		for(int i=0; i<customerArray.length; i++){
			if(customerArray[i].getOrderId().equals(orderId)){
				return customerArray[i];
			}
		}
		return null;
	}
	
	public Customer searchCustomer(String customerId) {
	for (int i = 0; i < customerArray.length; i++) {
		if (customerArray[i].getCustomerId().equalsIgnoreCase(customerId)) {
			return customerArray[i];
		}
	}
	return null;
	}
	public boolean deleteCustomer(String customerId){
		int index=indexOf(customerId);
		if(index==-1){
			return false;
		}else{
			for(int i = index; i < customerArray.length-1; i++){
				customerArray[i]=customerArray[i+1];
			}
			Customer[] tempCustomerArray=new Customer[customerArray.length-1];
			for(int i = 0; i < tempCustomerArray.length; i++){
				tempCustomerArray[i]=customerArray[i];
			}
			customerArray=tempCustomerArray;
			return true;
		}
	}
	public int indexOf(String customerId){
		for(int i = 0; i < customerArray.length; i++){
			if(customerId.equals(customerArray[i].getCustomerId())){
				return i;
			}
		}
		return -1;
	}
	public boolean updateCustomer(Customer customer){
		int index=indexOf(customer.getCustomerId());
		if(index==-1){
			return false;
		}else{
			customerArray[index]=customer;
			return true;
		}
	}
	public Customer[] getBestCustomer(){
	Customer[] copiedArray = new Customer[customerArray.length];
	for (int i = 0; i < customerArray.length; i++){
		copiedArray[i] = customerArray[i];
	}
	
	// Sorting
	for(int i=0; i<copiedArray.length-1; i++){
		for(int j=0; j<copiedArray.length-i-1; j++){
			if(copiedArray[j].getTotal() < copiedArray[j+1].getTotal()){
				Customer temp=copiedArray[j];
				copiedArray[j]=copiedArray[j+1];
				copiedArray[j+1]=temp;
			}
		}
	}
	return copiedArray;
	}
}
