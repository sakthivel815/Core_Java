package collections;

import java.util.LinkedList;
import java.util.Collections;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        // 1. add()
        list.add(10);
        list.add(20);
        list.add(30);

        // 2. addFirst()
        list.addFirst(5);

        // 3. addLast()
        list.addLast(40);

        System.out.println(list);

        // 4. get()
        System.out.println(list.get(2));

        // 5. getFirst()
        System.out.println(list.getFirst());

        // 6. getLast()
        System.out.println(list.getLast());

        // 7. set()
        list.set(1, 15);

        // 8. remove(index)
        list.remove(2);

        // 9. removeFirst()
        list.removeFirst();

        // 10. removeLast()
        list.removeLast();

        // 11. offer()
        list.offer(50);

        // 12. offerFirst()
        list.offerFirst(1);

        // 13. offerLast()
        list.offerLast(60);

        // 14. peek()
        System.out.println(list.peek());

        // 15. peekFirst()
        System.out.println(list.peekFirst());

        // 16. peekLast()
        System.out.println(list.peekLast());

        // 17. poll()
        System.out.println(list.poll());

        // 18. pollFirst()
        System.out.println(list.pollFirst());

        // 19. pollLast()
        System.out.println(list.pollLast());

        // 20. contains()
        System.out.println(list.contains(50));

        // 21. size()
        System.out.println(list.size());

        // 22. Sort
        Collections.sort(list);

        // 23. Reverse
        Collections.reverse(list);

        // 24. Iterate
        for (int value : list) {
            System.out.println(value);
        }

        // 25. clear()
        list.clear();
    }
}
