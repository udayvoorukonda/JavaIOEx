package com.src.mn;

import java.io.FileOutputStream;
import java.io.FileInputStream;

import java.io.IOException;


public class FileOutputInputStreamEx {

	public static void main(String[] args) {
		String str = "Hello World";
		
		try {
			FileOutputStream fos = new FileOutputStream("some.txt");
			byte b[] = str.getBytes();
			fos.write(b);
			System.out.println("data written to the file");
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		try {
			FileInputStream fis = new FileInputStream("some.txt");
			int n=0;
			while((n=fis.read())!=-1)
			{
				System.out.print((char)n);
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}

}
