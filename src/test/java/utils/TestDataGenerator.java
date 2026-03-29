package utils;
import java.util.UUID;

public class TestDataGenerator {
	
	public static  String generalEmail()
	{
		String unique = UUID.randomUUID().toString().substring(0,5);
		return "Ravi"+ unique + "@gmail.com";
	}

}
