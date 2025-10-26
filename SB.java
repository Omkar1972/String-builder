
public class SB {

	public static void main(String[] args) {
		
		 StringBuilder sb = new StringBuilder("Hello");

	        sb.append(" World");
	        sb.append("!");
	        sb.insert(6, "Java ");
	        sb.reverse();

	        System.out.println(sb); // 
	}

}
