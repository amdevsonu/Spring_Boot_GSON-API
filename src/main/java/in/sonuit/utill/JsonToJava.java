package in.sonuit.utill;

import com.google.gson.Gson;
import java.io.FileReader;
import in.sonuit.bindings.Student;

public class JsonToJava {

	public static void main(String[] args) throws Exception {
		Gson gson = new Gson();
		Student s = gson.fromJson(new FileReader("student.json"), Student.class);
		System.out.println(s);
	}

}
