package collections;

import java.util.Stack;

public class Stackdynamic {

	public static void main(String[] args) {
		
		Stack<Integer> stack = new Stack<>();

        // 1. push() - Insert
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);

        // 2. peek() - View top element
        System.out.println(stack.peek());
        System.out.println(stack);

        // 3. pop() - Remove top element
        System.out.println(stack.pop());
        System.out.println(stack);

        System.out.println(stack);

        // 4. empty() - Check empty
        System.out.println(stack.empty());
        System.out.println(stack);

        // 5. search() - Search from top
        System.out.println(stack.search(10));
        System.out.println(stack);

        // 6. size()
        System.out.println(stack.size());
        System.out.println(stack);

        // 7. contains()
        System.out.println(stack.contains(20));
        System.out.println(stack);

        // 8. get()
        System.out.println(stack.get(0));
        System.out.println(stack);

        // 9. set()
        stack.set(0, 100);
        System.out.println(stack);

        // 10. remove()
        stack.remove(Integer.valueOf(20));
        System.out.println(stack);

        // 11. Iterate
        for (int value : stack) {
            System.out.println(value);
        }

        // 12. clear()
        stack.clear();
        
		// TODO Auto-generated method stub
//		Stack<Integer> datas=new Stack<>();
//		datas.push(10);
//		datas.push(15);
//		datas.push(20);
//		datas.push(30);
//		datas.pop();
//		datas.remove(1);
//		
//		System.out.println(datas);
//		System.out.println(datas.size());
//		System.out.println(datas);
//		System.out.println(datas.peek());
//		System.out.println(datas.size());//length
	}

}
