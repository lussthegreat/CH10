public class Duration {
	
	private int hours, minutes, seconds;
	
	public Duration(int hours, int minutes, int seconds) {
		int total = hours * 3600 + minutes * 60 + seconds;
		this.hours = total / 3600;
		this.minutes = total % 3600 / 60;
		this.seconds = total % 3600 % 60;
	}
	public Duration(int totalSeconds) {
		hours = 0;
		minutes = 0;
		seconds = totalSeconds;
	}
	public int getHours() {
		return hours;
	}
	public int getMinutes() {
		return minutes;
	}
	public int getSeconds() {
		return seconds;
	}
	public int getTotalSeconds() {
		return hours * 3600 + minutes * 60 + seconds;
	}
	//public static Duration add(Duration other) {
		
	//}
	
	
}
