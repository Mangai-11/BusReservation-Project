package busreservation;

public class Bus {
	private int busNo;
	 private boolean ac;
	 private int capacity;
	
	Bus(int no, boolean ac,int cap){
		this.busNo=no;
		this.ac=ac;
		this.capacity=cap;
	}
	
	public int getcapacity(){ //accessor
		return capacity;
	}
	
	public void setCapacity(int cap) { //mutator
		capacity=cap;
	}
	
	public int getBusno(){ //accessor
		return busNo;
	}
	
	
	
	public boolean isAc(){ //accessor
		return ac;
	}
	
	public void setAc(boolean val) { //mutator
		ac=val;
	}

 public void  displayBusInfo(){
	  System.out.println("Bus No : "+ busNo + " AC "+ ac + " Total Capacity " + capacity);
	   
  }
}
	


