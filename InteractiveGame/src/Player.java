/*
* Player.java
* Author: Anthony Copeland
* Statement of Academic Honesty:
*
* The following code represents my own work. I have neither
* received nor given inappropriate assistance. I have not copied
* or modified code from anywhere other than the authorized
* sources. I recognize that any unauthorized sharing, assistance,
* or plagiarism will be handled in accordance with both the
* University of Georgia's Academic Honesty Policy and the
* policies of this course. I recognize that my work is based on
* an assignment created by the School of Computing
* at the University of Georgia. Any publishing or posting
* of source code at any time for this project is prohibited. */

public class Player {
	
	
	private int x;
	private int y;
	private Lamp lamp;
	private Key chestKey;
	
	//method sets player position at X
	public void setX(int x) {
		this.x = x;
	}
	
	//method sets player position at Y
	public void setY(int y) {
		this.y = y;
	}
	
	//method gets player position at X
	public int getX() {
		return x;
	}

	//method gets player position at Y
	public int getY() {
		return y;
	}
	
	//method sets lamp
	public void setLamp(Lamp lamp) {
		this.lamp = lamp;
	}
	
	//method gets lamp
	public Lamp getLamp() {
		return lamp;
	}
	
	//method sets key 
	public void setKey(Key key) {
		chestKey = key;
	}
	
	//method gets key 
	public Key getKey() {
		return chestKey;
	}
	
	
	
	
	
	


}
