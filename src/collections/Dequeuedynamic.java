package collections;

import java.util.ArrayDeque;
import java.util.Deque;
//import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class Dequeuedynamic {

	public void dequeue() {
		Deque<Integer> info= new ArrayDeque<>();
		info.addFirst(10);
		info.addLast(20);
		info.add(10);
		info.add(10);
		info.removeFirst();
		info.removeLast();
		
		System.out.println(info);
	}
	public void blockDeque() {
		try {
		BlockingDeque<Integer> data= new LinkedBlockingDeque<>(2);
		data.offer(1);
		System.out.println(data.offer(2));
		System.out.println(data.offer(3));
		data.offerFirst(3);
		data.offerLast(30);
		data.offer(40);
//		data.removeFirst();
//		data.removeLast();
		System.out.println(data);
		System.out.println(data.peek());
		}
		catch (IllegalStateException e) {
			System.out.println(e);
			// TODO: handle exception
		}
	}
	
	// blocked =>5  data String(course) =>offer and then add
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Dequeuedynamic dequeuedynamic= new Dequeuedynamic();
		dequeuedynamic.blockDeque();
		
		Deque<Integer> deque = new ArrayDeque<>();

        // 1. addFirst()
        deque.addFirst(20);

        // 2. addLast()
        deque.addLast(30);

        // 3. offerFirst()
        deque.offerFirst(10);

        // 4. offerLast()
        deque.offerLast(40);

        System.out.println(deque);

        // 5. getFirst()
        System.out.println(deque.getFirst());

        // 6. getLast()
        System.out.println(deque.getLast());

        // 7. peekFirst()
        System.out.println(deque.peekFirst());

        // 8. peekLast()
        System.out.println(deque.peekLast());

        // 9. removeFirst()
        deque.removeFirst();

        // 10. removeLast()
        deque.removeLast();

        // 11. pollFirst()
        deque.pollFirst();

        // 12. pollLast()
        deque.pollLast();

        // 13. add()
        deque.add(50);

        // 14. offer()
        deque.offer(60);

        // 15. peek()
        System.out.println(deque.peek());

        // 16. poll()
        System.out.println(deque.poll());

        // 17. push() - Stack-style insertion
        deque.push(100);

        // 18. pop() - Stack-style removal
        System.out.println(deque.pop());

        // 19. contains()
        System.out.println(deque.contains(50));

        // 20. size()
        System.out.println(deque.size());

        // 21. Iterate
        for (int value : deque) {
            System.out.println(value);
        }

        // 22. clear()
        deque.clear();

	}
}