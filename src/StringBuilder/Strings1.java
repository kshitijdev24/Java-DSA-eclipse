package StringBuilder;

public class Strings1 {
	public static void main(String[]args) {
		StringBuilder sb = new StringBuilder("Kshitij");
		System.out.println(sb);
		
		System.out.println(sb.charAt(0));
		
		sb.setCharAt(0, 'P');
		System.out.println(sb);
		
		sb.insert(2,'n');
		System.out.println(sb);
		
		sb.delete(2, 3);
		System.out.println(sb);
		
		
		StringBuilder sb1 = new StringBuilder("T");
		sb1.append("i");
		sb1.append("s");
		sb1.append("h");
		sb1.append("y");
		sb1.append("a");
		
		System.out.println(sb1.length());
		
		
	}

}
