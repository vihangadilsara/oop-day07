import java.util.*;
class Alarm{
	public void operateAlarm(int waterLevel){
		System.out.println(waterLevel>=50 ? "Alarm ON":"Alarm OFF");
	}
}
class Display{
	public void display(int waterLevel){
		System.out.println("WaterLevel : "+waterLevel);
	}
}
class SMSSender{
	public void send(int waterLevel){
		System.out.println("Sending water level : "+waterLevel);
	}
}
class ControlRoom{
	private Alarm alarm;
	private Display display;
	private SMSSender smsSender;
	private int waterLevel;
	
	public void addAlarm(Alarm alarm){
		this.alarm=alarm;
	}
	public void addDisplay(Display display){
		this.display=display;
	}
	public void addSMSSender(SMSSender smsSender){
		this.smsSender=smsSender;
	}
	public void setWaterLevel(int waterLevel){
		if(this.waterLevel!=waterLevel){
			this.waterLevel=waterLevel;
		}
		alarm.operateAlarm(waterLevel);
		display.display(waterLevel);
		smsSender.send(waterLevel);
	}
}
class Demo{	
	public static void main(String args[]){
		ControlRoom controlRoom=new ControlRoom();
		controlRoom.addAlarm(new Alarm());
		controlRoom.addDisplay(new Display());
		controlRoom.addSMSSender(new SMSSender());
		
		Random r=new Random();
		while(true){
			int waterLevel=r.nextInt(101); //0 to 100
			controlRoom.setWaterLevel(waterLevel);
			try{Thread.sleep(1000);}catch(Exception ex){}
		}	
	}
}
