
public class Test {

	public static void main(String[] args) {
		
		 StringBuilder builder = new StringBuilder("Java");
		 
		      long startTime, endTime;

	        startTime = System.currentTimeMillis();
	        for (int i = 0; i < 100000; i++) {
	            builder.append(" Programming");
	        }
	        endTime = System.currentTimeMillis();
	        System.out.println("StringBuilder Time: " + (endTime - startTime) + " ms");

	}

}
