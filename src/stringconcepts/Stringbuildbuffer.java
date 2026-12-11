package stringconcepts;

public class Stringbuildbuffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String string="hello";// 100=>hello
		string= string.concat("word"); // hello word
		 System.out.println(string);
		  
		  // String immutable => unchange,String builder,String buffer=> mutable=>change
         StringBuilder check= new StringBuilder("java full stack");
		 StringBuilder builder= new StringBuilder("java full stack");
		 
		  System.out.println(check);
		  System.out.println(builder);
		
		  System.out.println(builder);
		  System.out.println(builder.compareTo(check));
		  System.out.println("-----------------");
		  builder.append(" "+"stack");
		  System.out.println(builder.length());
		  System.out.println(builder.charAt(2));
		  System.out.println(builder.codePointAt(1));
		  System.out.println(builder.insert(3, "hello"));
		  System.out.println(builder.indexOf("a"));
		  System.out.println(builder.lastIndexOf("a"));
		  System.out.println(builder.isEmpty());
		  System.out.println(builder.repeat("hello", 3));// => add new String => repeat
		  System.out.println(builder.replace(3, 8, "---")); // start and end , value=>--- 
		  System.out.println("check delete "+builder.delete(2, 5));
		  System.out.println(builder.reverse());
		  System.out.println(builder.equals(builder));
		  StringBuffer buffer= new StringBuffer("find");
		  System.out.println(buffer.indexOf("a"));
		  System.out.println(buffer.lastIndexOf("a"));
		 
		  System.out.println(buffer.insert(4, "data"));
		  System.out.println(buffer.delete(3, 4));
		  System.out.println(buffer.reverse());
		  
		  System.out.println(buffer.equals(builder));// object.equal(object)=>same rturn true otherwise 
	}

}