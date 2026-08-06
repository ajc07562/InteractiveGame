/*
* Adventure.java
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

import java.util.Scanner;

public class Adventure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner keyboard = new Scanner(System.in);
		
		Player player = new Player();
		Lamp lamp = new Lamp();
		Chest chest = new Chest();
		Map map = new Map();
		
		
		String userMove;
		
		Room room = map.getRoom(0, 0);
		boolean quit = false;
		boolean win = false;
		
		
		System.out.println("Welcome to UGA Adventures: Episode I\nThe Adventure of the Cave of Redundancy Adventure\nBy: Anthony Copeland\n");
		
		System.out.println(room.getDescription());		
		
		//if the user hasn't won and is alive, the program continues 
		while (win != true && quit != true) {
			userMove = keyboard.nextLine();
			
			//user gets the lamp
			if (userMove.equalsIgnoreCase("get lamp")) {
				
				if (room.getLamp() == null) { //room has no lamp
					System.out.println("No lamp");
				}
				else { //room has the lamp
					player.setLamp(lamp);
					room.clearLamp();
					System.out.println("OK");
					
				}
			}
			
			//user lights the lamp
			else if (userMove.equalsIgnoreCase("light lamp")) {
				
				if (player.getLamp() == null) {	//user has no lamp
					System.out.println("You don't have the lamp to light");
				}
				else {	//user has the lamp
					lamp.setLightIsLit(true);
					System.out.println("OK");
				}
			}
			
			//user goes north
			else if (userMove.equalsIgnoreCase("north")) { 
				if (room.isDark() == true && (player.getLamp() == null || player.getLamp() != null && lamp.getLightIsLit() == false)) {
					System.out.println("You have stumbled into a passing grue, and have been eaten");
					quit = true;	//the user died
				}
				else {
					if (room.canGoNorth() == true) {	//user can continue in that direction
						player.setX(player.getX() - 1);	//reevaluates the user's location
						room = map.getRoom(player.getX(), player.getY());
						
						if (room.isDark() == true && (player.getLamp() == null || (player.getLamp() != null && lamp.getLightIsLit() == false))) {
							System.out.println("It is pitch black, you can't see anything. You may be eaten by a grue!");
						}
						else {
							room = map.getRoom(player.getX(), player.getY());	//updates room
							System.out.println(room.getDescription());	//room description
						}
					}
					else {	//user can't continue in that direction
						System.out.println("Can't go that way");
					}
				}
			}
			
			//user goes south
			else if (userMove.equalsIgnoreCase("south")) {
				if (room.isDark() == true && (player.getLamp() == null || player.getLamp() != null && lamp.getLightIsLit() == false)) {
					System.out.println("You have stumbled into a passing grue, and have been eaten");
					quit = true;
				}
				else {
					if (room.canGoSouth() == true) {
						player.setX(player.getX() + 1);
						room = map.getRoom(player.getX(), player.getY());
						
						if (room.isDark() == true && (player.getLamp() == null || (player.getLamp() != null && lamp.getLightIsLit() == false))) {
							System.out.println("It is pitch black, you can't see anything. You may be eaten by a grue!");
						}
						else {
							room = map.getRoom(player.getX(), player.getY());
							System.out.println(room.getDescription());
						}
					}
					else {
						System.out.println("Can't go that way");	
					}
				}
			}
			
			//user goes east 
			else if (userMove.equalsIgnoreCase("east")) {
				if (room.isDark() == true && (player.getLamp() == null || player.getLamp() != null && lamp.getLightIsLit() == false)) {
					System.out.println("You have stumbled into a passing grue, and have been eaten");
					quit = true;
				}
				else {
					if (room.canGoEast() == true) {
						player.setY(player.getY() + 1);
						room = map.getRoom(player.getX(), player.getY());
						
						if (room.isDark() == true && (player.getLamp() == null || (player.getLamp() != null && lamp.getLightIsLit() == false))) {
							System.out.println("It is pitch black, you can't see anything. You may be eaten by a grue!");
						}
						else {
							room = map.getRoom(player.getX(), player.getY());
							System.out.println(room.getDescription());
						}
					}
					else {
						System.out.println("Can't go that way");	
					}
				}
			}
			
			//user goes west 
			else if (userMove.equalsIgnoreCase("west")) {
				if (room.isDark() == true && (player.getLamp() == null || player.getLamp() != null && lamp.getLightIsLit() == false)) {
					System.out.println("You have stumbled into a passing grue, and have been eaten");
					quit = true;
				}
				else {
					if (room.canGoWest() == true) {
						player.setY(player.getY() - 1);
						room = map.getRoom(player.getX(), player.getY());
						
						if (room.isDark() == true && (player.getLamp() == null || (player.getLamp() != null && lamp.getLightIsLit() == false))) {
							System.out.println("It is pitch black, you can't see anything. You may be eaten by a grue!");
						}
						else {
							room = map.getRoom(player.getX(), player.getY());
							System.out.println(room.getDescription());
						}
					}
					else {
						System.out.println("Can't go that way");	
					}
				}
			}
			
			//user looks
			else if (userMove.equalsIgnoreCase("look")) {
				if (room.isDark() == true && (player.getLamp() == null || (player.getLamp() != null && lamp.getLightIsLit() == false))) {
					System.out.println("It is pitch black, you can't see anything. You may be eaten by a grue!");
				}
				
				// room's description
				else {
					System.out.println(room.getDescription());
					
					if (room.getLamp() != null) {
						System.out.println("There is an old oil lamp that was made long ago here.");
					}
					
					if (room.getKey() != null) {
						System.out.println("You see the outline of a key on a dusty shelf that's covered in dust.");
					}
					
					if (room.getChest() != null) {
						System.out.println("There is a large, wooden, massive, oaken chest here with the word \"CHEST\" carved into it");
					}
					
					// shows the exits of rooms 
					System.out.print("Exits are: ");
					
					if (room.canGoNorth() == true) {
						System.out.println("north"); 
					}
					
					if (room.canGoSouth() == true) {
						System.out.println("south");
					}
					
					if (room.canGoWest() == true) {
						System.out.println("west");
					}
					
					if (room.canGoEast() == true) {
						System.out.println("east");
					}
				}
			}
			
			//user gets key 
			else if (userMove.equalsIgnoreCase("get key")) {
				if (room.getKey() == null) {	//room has no key 
					System.out.println("No key present");
				}
				else {	// room has key 
					player.setKey(map.getRoom(player.getX(), player.getY()).getKey());
					room.clearKey();	//user has the key 
					System.out.println("OK");
				}
			}
			
			//user opens chest 
			else if (userMove.equalsIgnoreCase("open chest")) {
				if (room.getChest() != null && !(map.getRoom(player.getX(), player.getX()).getChest().isLocked())) {
					System.out.println(room.getChest().getContents());
					win = true;	//user wins when chest opens 
				}
				else if (chest.isLocked() == true) {
					System.out.println("The chest is locked");
				}
				else if (room.getChest() == null) {
					System.out.println("No chest present");
				}
				
			}
			
			//user unlocks chest 
			else if (userMove.equalsIgnoreCase("unlock chest")) {
				if (room.getChest() != null && player.getKey() != null) {
					player.getKey().use(map.getRoom(player.getX(), player.getY()).getChest());
					System.out.println("OK");	//user can unlock chest with key 
				}
				else if (player.getKey() == null) {	//user has no key 
					System.out.println("Need a key to do any unlocking!");
				}
				else if (room.getChest() == null) {	//room has no chest 
					System.out.println("No chest to unlock");
				}
			}
			else {
				System.out.println("I'm sorry I don't know how to do that.");
			}
		
		}
		keyboard.close();
	}
}
