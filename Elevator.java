public class Elevator {
	
	private int CurrentFloor, FloorsTravelled, topFloor;
	
	public Elevator(int topFloor) {
		this.topFloor = topFloor;
		CurrentFloor = 1;
		FloorsTravelled = 0;
	}
	public int getCurrentFloor() {
		return CurrentFloor;
	}
	public int getFloorsTravelled() {
		return FloorsTravelled;
	}
	public boolean goTo(int Floor) {
		if (Floor >= 1 && Floor <= topFloor && Floor != CurrentFloor) {
			FloorsTravelled += Math.abs(Floor - CurrentFloor); 
			CurrentFloor = Floor;
			return true;
		} else {
			return false;
	}
	}
	public String toString() {
		return "Floor " + CurrentFloor + " of " + topFloor;
	}
	
	
}
