package com.fileio;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileInputOutput {

	public static void main(String[] args) throws IOException {
		// File IO allows programs to reand data from files and write date to files
		// stored on the program.
		// Key classes prvided in Java
		/*
		 * Input(Reading) -- File,FileReader, BufferedReader[Character
		 * read],FileInputStream[Bytes Read] Output(Writing) -- FileWriter,
		 * BufferedWriter, PrintWriter, FileOutputStream
		 * 
		 */
		FileInputOutput f = new FileInputOutput();
		f.readDataFromFile();
		System.out.println(".............");
		f.writeToDataFile();
		f.readDataFromFile();

		//
		FileInputOutput.fileInputStreamReadExample();

	}

	// How to Read from a File
	public void readDataFromFile() throws IOException {
		String path = "C:\\Users\\brajolla\\eclipse-workspace\\MyProject1\\src\\main\\java\\com\\fileio\\data.txt";
		FileReader fileReader;
		BufferedReader br=null;
		try {
			fileReader = new FileReader(path);
			 br=new BufferedReader(fileReader);

			String line;
			while ((line = br.readLine()) != null) {
				System.out.print(line);

			}
			System.out.println();
		} catch (FileNotFoundException e) {
			System.out.println("File Not FOUND in the path " + path);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception ex) {

		} finally {
			// file close
			br.close();

		}

	}

	public void writeToDataFile() {
		String path = "C:\\Users\\brajolla\\eclipse-workspace\\MyProject1\\src\\main\\java\\com\\fileio\\data.txt";
		FileWriter fileWriter;
		// TO Write Into Text file without changing the old content then provide true
		try {
			fileWriter = new FileWriter(path, true);
			BufferedWriter bw = new BufferedWriter(fileWriter);
			bw.write(" this is newly added ");
			bw.close();

		} catch (Exception ex) {

		}

	}

	public static void fileInputStreamReadExample() throws FileNotFoundException, IOException {
		String path = "C:\\\\Users\\\\brajolla\\\\eclipse-workspace\\\\MyProject1\\\\src\\\\main\\\\java\\\\com\\\\fileio\\\\data.txt";
		FileInputStream fis = new FileInputStream(path);
		int data;
		while ((data = fis.read()) != -1) {
			System.out.print((char) data);
		}
		System.out.println();
		fis.close();

	}

}
