package SerializationEx;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Deperisist {
	public static void main(String args[]) {
		try {
			// Creating stream to read the object
			FileInputStream fis = new FileInputStream("C:\\Users\\E015705\\Documents\\mydata.txt");
			ObjectInputStream in = new ObjectInputStream(fis);
			Object obj = in.readObject();
			Student s = (Student) obj;
			// printing the data of the serialized object
			System.out.println(s.id + " " + s.name);
			// closing the stream
			in.close();
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
