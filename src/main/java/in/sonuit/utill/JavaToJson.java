package in.sonuit.utill;

import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;

import in.sonuit.bindings.Student;
//Convert java obj to json by using gson api
public class JavaToJson {

	public static void main(String[] args) {
		Student st = new Student();
		st.setName("Sonu");
		st.setAge(22);
		st.setCity("KDP");
		
		Gson gson = new Gson();
//		String json = gson.toJson(st);
        try (FileWriter writer = new FileWriter("student.json")) {  
            gson.toJson(st, writer);   // ✅ writes directly to file
            System.out.println("JSON file created successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
		System.out.println("Done");
	}

}
