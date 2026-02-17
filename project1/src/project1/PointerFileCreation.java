package project1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.Vector;
import java.util.ArrayList;

public class PointerFileCreation {
	private DoubleLinkedList list;
	private String delims = "\\P{Alpha}+";
	private String[] value;
	private ArrayList<Pair> pairs = new ArrayList<Pair>();
	private int line;
	private int minWord = 4;
	private int maxWord = 20; 
	private int pageSize=128;
	private int pagesNumber=0;
	private String ndxFile1= null;
	
	public PointerFileCreation(DoubleLinkedList list) {
		super();
		this.list = list;
	}

	public void  insert() throws FileNotFoundException {
		Node tmp = list.getHead();
		line=0;
		
		while(tmp!=null && tmp.string!= null) {
			
			value = tmp.string.split(delims);
			tmp=tmp.next;
			line++;
			
			for (int x=0; x<value.length; x++) {
					if(value[x].length() > minWord) {
						if(value[x].length() > maxWord) {
							value[x]= value[x].substring(0, maxWord);
						}
						Pair p = new Pair(value[x], line);
						pairs.add(p);
					}	
			}		
		}	
		
		Collections.sort(pairs);
		
				
	}
	
	
	
	public void createNdxFile() {
		
		RandomAccessFile folder = null;
		int countElem=0;
		int bufferSize=pageSize/(maxWord+4);
		byte zero=0;
		
		System.out.println("Type the new file's ndx name:");
		Scanner r = new Scanner(System.in);
		ndxFile1 = r.next();
		//Collections.sort(pairs);
		java.nio.ByteBuffer bb = java.nio.ByteBuffer.allocate(pageSize);
		
		try {
			folder = new RandomAccessFile( ndxFile1, "rw");
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		for(int x=0 ; x < pairs.size(); x++) {
			
			pairs.get(x);
			String str = pairs.get(x).getString();
			int ln = pairs.get(x).getLine();
			
			bb.put(str.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
			
			int count = 0; 
			
			if(str.length() < maxWord) {
				count = (maxWord - str.length());
			}
			
			for(int i =0; i<count; i++) {
				bb.put(zero);
			}
			
			
			if(ln != 13) {
				bb.putInt(ln);
			}else {
				ln = ln +1;
				bb.putInt(ln);
			}
			
			
			countElem++;
			
			if(countElem==bufferSize || x==pairs.size()-1 ){
				byte byteArray[] = bb.array();
				bb = java.nio.ByteBuffer.allocate(pageSize);
				
				try {
					folder.write(byteArray);
					folder.writeChars("\n");
					pagesNumber++;
					
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				countElem=0;	
			}	
			
		}
		System.out.println("Pages number:"+pagesNumber);	
	}
	
	
	public void printIndexFile(){
		RandomAccessFile ndxPrint = null;
		byte[] buffer = null;
		
		
		try {
			ndxPrint =  new RandomAccessFile(ndxFile1 , "r");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			ndxPrint.seek(0);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		
		for(int i = 0 ; i<pagesNumber; i++) {
			
			try {
				
				buffer = ndxPrint.readLine().getBytes();
			} catch (IOException e) {
				// TODO Auto-generated catch block
					e.printStackTrace();
				}	
		
			ByteBuffer bb = ByteBuffer.wrap(buffer);
			byte[] byteArray = new byte[20];
			
			if(byteArray != null) {
				for(int x=0;x<5; x++) {
					bb.get(byteArray, 0, 20); 
					String someString = new String(byteArray,java.nio.charset.StandardCharsets.US_ASCII);	
					int someInt = bb.getInt();
					int i2 = someInt & 0xFF;
						
						System.out.print(someString+i2);
				}
				
			System.out.println("\n");
		}
		}
	}
	
	
	
	public void srlSearch() throws IOException {
		RandomAccessFile srl = null;
		int countDisk = 0;
		byte[] buffer = null;
		Vector<Integer> v = new Vector();
		boolean b = false;
		String someString = null;
		
		System.out.println("Give me word to search:");
		Scanner s = new Scanner(System.in);
		String serialSrc = s.nextLine();

		
		srl = new RandomAccessFile( ndxFile1 , "r");
		srl.seek(0);
		
		for(int i=0 ; i<pagesNumber ; i++) {
			
			countDisk++;
			buffer = srl.readLine().getBytes();
			
			ByteBuffer bb = ByteBuffer.wrap(buffer);
			byte[] byteArray = new byte[20];
			
			
			if(byteArray != null) {
				for(int x=0;x<5; x++) {
					bb.get(byteArray, 0, 20); 
					
					someString = new String(byteArray,java.nio.charset.StandardCharsets.US_ASCII);
					int someInt = bb.getInt();

					if(serialSrc.equals(someString.substring(0, serialSrc.length()))) {
						v.add(someInt);
						
				}
					
					if(v.size()>0 && (serialSrc.compareToIgnoreCase(someString.substring(0, serialSrc.length())) != 0)) {
						b = true;
						break;
					}
						
					
				}

			}
			if(b == true)
				break;
		}
		if(v.size()==0){
			System.out.print(serialSrc +"..not found!");
		}else {
			System.out.println(serialSrc +" found in lines:" + v );
			System.out.println("disk accesses:" +countDisk);
		}
		
	}
}