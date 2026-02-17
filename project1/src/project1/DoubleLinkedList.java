package project1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class DoubleLinkedList {

	private Node head;
	private Node current;
	private Node tail;
	private Node helpPointer;
	private int count1 = 1;
	private boolean n; 
	private String delims = "\\s+";
	private String str="";
	private int len = 0;

	public DoubleLinkedList(String s)
	{
	    head = new Node(s);
	    current = head;
	    tail = head;
	}
	
	public void traverseForward(){
	    if (current.next.next == null)
	   		System.out.println("End of list, cant move any further");
	    else {
	    	current = current.next;
	    }
	    	
	}
	public void traverseBackward(){
	    if(current == head)
	    	System.out.println("Start of list, cant move backwards");
	    else {
	        current = current.prev;
	    }
	}
	
	public void addNode(String s) {
		
			current.next = new Node(s , null , current);
				current = current.next;
				tail= tail.next;
			if(current.string==null)
				current=current.prev;
			
		}
	
	public void printLine() {
			System.out.println(current.string);
	}
	
	public void goFirstLine() {
		current = head;
	}
	
	public void goLastLine() {
		current = tail.prev;
	}
	
	public void addUserNodeAfter(String s) {
		helpPointer = new Node(s , current.next , current);
		current.next = helpPointer;
		helpPointer.next.prev = helpPointer;
		
	}
	
	public void addUserNodeBefore(String s) {
		if(current==head) {
			helpPointer = new Node(s,current,null);
			current.prev = helpPointer;
			head = helpPointer;
		}
		else {
		helpPointer = new Node(s,current,current.prev);
		current.prev = helpPointer;
		helpPointer.prev.next = helpPointer;
		}
	}
	
	public void deleteCurrentLine() {
		if(current==head) {
			head=current.next;
			current=current.next;
			head.prev = null;
			
		}
		else if(current.next == null) {
			current=current.prev;
			current.next=null;
		}
		else {
		helpPointer = current.next;
		current = current.prev;
		current.next = helpPointer;
		helpPointer.prev = current;
		}
	}
	
	public void printAllLines() {
		Node tmp = head;
		int numbers = 1;
		
		if(n == true){
			while(tmp!=null && tmp.string!= null) {
				System.out.println(numbers+ ". " + tmp.string);
				tmp=tmp.next;
				numbers++;
				}
		}else {
			while(tmp!=null && tmp.string!= null) {
				System.out.println(tmp.string);
				tmp=tmp.next;
		}
		}

	}
	
	public void toggle() {
		
		
		if(count1 % 2 == 0) {
			count1++;
			n = false; 
		}else {
			count1++;
			n = true;
		}
	}
	
	// setters and getters for variable head, that using in the class PointerFileCreation. 
	public Node getHead() {
		return head;
	}

	public void setHead(Node head) {
		this.head = head;
	}
	
	
	public void quitWithSave() {
		Node tmp = head;  
		
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("C:\\eclipse-workspace\\project1\\"+Console.fileName));
			 writer.write(tmp.string);
			 tmp = tmp.next;
			 
			 while(tmp != null && tmp.string != null) {
				 writer.append('\n');
				 writer.append(tmp.string);
				 tmp = tmp.next;
			 }
			 writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void printLineNumber() {
		Node tmp = head;
		int count = 1;
		
		while(tmp != current) {
			tmp = tmp.next;
			count++;
		}
		System.out.println("Current line:" +count);
	}
	
	public void printLinesAndChars() {
		Node tmp = head;
		int lineCount = 0; 
		int charCount = 0;
		String[] word;
		
		while(tmp.next != null ) {
			
			word = tmp.string.split(delims);
			
			tmp= tmp.next; 
			lineCount++;
			
			for(int x=0; x<word.length; x++ ) {
				charCount += word[x].length();
			}
		}
		System.out.println("Number of lines:" +lineCount);
		System.out.println("Number of chars:" +charCount);
	}
	
	@SuppressWarnings("null")
	public String writeNewFile() {
		String newFile;
		char choise;
		
		System.out.println("Give me new file name: (full path)");
		Scanner file = new Scanner(System.in);
		newFile = file.next();		  
			
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter(newFile));
			String newLine;
			
			do {
				newLine = null;
				
				System.out.println("Press w to write or x to exit:");
				Scanner c = new Scanner(System.in);
				choise = c.next().charAt(0);	
				
				 if(choise == 'w') {
					System.out.println("Type the new line:");
					Scanner nl = new Scanner(System.in);
					newLine = nl.nextLine();
					
					if((newLine.length()+str.length()) <80) {
					writer.write(newLine);
					writer.append('\n');
					
					}else {
						if(str.length()==0) {
							str = "";
							writer.write(newLine.substring(0, 80));
							writer.append('\n');
							
							str = newLine.substring(80);
							writer.write(newLine.substring(80));
						
						}else {
						writer.write(newLine.substring(0, 80-str.length()));
						writer.append('\n');
						
						str = newLine.substring(newLine.length()- str.length());
						writer.write(newLine.substring(newLine.length()- str.length()));
						}
						
					}
					
				 }else if (choise == 'x') {
					writer.close();
					break;
				}else {
					System.out.println("Wrong input. Please try again!");
				}
			}while(choise != 'x');	
			 	
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return newFile;
	}
	
}