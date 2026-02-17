package project1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;


public class Console {
	private static DoubleLinkedList list = null;
	private static boolean test = true;
	private static boolean test0 = true;
	private static PointerFileCreation pfc;
	public static String fileName1=null;
	public static String fileName2=null;
	public static BufferedReader b = null;
	private static String value=null;
	private static String str="";
	

	public static void main(String[] args) throws IOException {
		
		if(args.length == 0) {
				System.out.println("No loading file....");
				System.out.println("Press 'w' to write new file or m to load file or g to quit");
				Scanner c1 = new Scanner(System.in);
				char choise0 = c1.next().charAt(0);
			
				switch(choise0) {
				case 'w':
					fileName1=writeNewFile1();
					loadList(fileName1);
					break;
				case 'm':
					System.out.println("Give me file name (+path)");
					Scanner ch = new Scanner(System.in);
					String fileChoise = ch.next();
					loadList(fileChoise);
					break;
				case 'g':
					System.exit(0);
				break;
			default:
				test0 = false;
				}
			
			
		}else {
			fileName2 = args[0];
			loadList(fileName2);
		}
		
		
	while(test == true) {
		System.out.println("what do you want to do with the list?");
		menu();
		Scanner s = new Scanner(System.in);
		char choise = s.next().charAt(0);
		switch(choise) {
		case '-':
			list.traverseBackward();
			break;
		case '+':
     		list.traverseForward();
			break;
		case 'p':
    		list.printLine();
			break;
		case '^':
			list.goFirstLine();
			break;
		case '$':
			list.goLastLine();
			break;
		case 'a':
			System.out.println("type the new line:");
			Scanner a = new Scanner(System.in);
			String ak = a.nextLine();
			list.addUserNodeAfter(ak);
			break;
		case 't':
			System.out.println("Type the new line:");
			Scanner b = new Scanner(System.in);
			String bk = b.nextLine();
			list.addUserNodeBefore(bk);
			break;
		case 'd':
			list.deleteCurrentLine();
			break;
		case 'l':
    		list.printAllLines();
			break;
		case 'n':
    		list.toggle();
			break;
		case 'x':
			list.quitWithSave();
			test = false; 
			break;
		case '=':
			list.printLineNumber();
			break;
		case '#':
			list.printLinesAndChars();
			break;
		case 'w':
			list.writeNewFile();
			break;
		case 'c':
			pfc = new PointerFileCreation(list);
			pfc.insert();
			pfc.createNdxFile();
			break;
		case 'v':
			pfc.printIndexFile();
			break;
		case 's':
			pfc.srlSearch();
			break;
		default:
			test = false;
			System.out.println("GoodBye!");
			
		}
	}
	System.exit(0);
}
	
	public static void menu() {
		System.out.println("Press '^' to to the first line.");
		System.out.println("Press '$' to to the last line.");
		System.out.println("Press '-' to go up one line.");
		System.out.println("Press '+' to go down one line.");
		System.out.println("Press 'a' to add new line after current line.");
		System.out.println("Press 't' to add new line before current line.");
		System.out.println("Press 'd' to delete current line.");
		System.out.println("Press 'l' to print all lines.");
		System.out.println("Press 'n' to toggle whether line numbers are displayed when printing all lines (l command)");
		System.out.println("Press 'p' to print current line.");
		System.out.println("Press 'q' to quit without save.");
		System.out.println("Press 'w' to write file to disk.");
		System.out.println("Press 'x' to exit with save.");
		System.out.println("Press '=' to print current line number.");
		System.out.println("Press '#' to print line of numbers and characters.");
		System.out.println("Press 'c' to print number of pages.");
		System.out.println("Press 'v' to print index file.");
		System.out.println("Press 's' to serial searching.");
		System.out.println("Press 'b' to binary searching.");
		
	}
	
	public static String writeNewFile1() {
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
	
	public static void loadList(String fileName){
		try {
			b = new BufferedReader(new FileReader(fileName));
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}	
		
		
		try {
			 value = b.readLine();
			 list = new DoubleLinkedList(value);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		while (value != null) {
			try {
				value = b.readLine();
				list.addNode(value);
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
	}
}
