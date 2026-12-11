package collections;

import java.util.TreeSet;

public class Treedynamic {

	public static void main(String args[]) {
		
		TreeSet<Integer> data=new TreeSet<>();
		
		data.add(500);
		data.add(200);
		data.add(300);
		data.add(400);
		
		data.remove(200);
		System.out.println(data.size());
		System.out.println(data.first());
		System.out.println(data.isEmpty());
		System.out.println(data.contains(400));
		
		System.out.println(data);
		
		TreeSet<Integer> set = new TreeSet<>();

        // 1. add()
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);
        set.add(10);

        // Automatically sorted
        System.out.println(set);

        // 2. first()
        System.out.println(set.first());

        // 3. last()
        System.out.println(set.last());

        // 4. higher() - Greater than given value
        System.out.println(set.higher(20));

        // 5. lower() - Less than given value
        System.out.println(set.lower(20));

        // 6. ceiling() - Greater than or equal
        System.out.println(set.ceiling(20));

        // 7. floor() - Less than or equal
        System.out.println(set.floor(20));

        // 8. pollFirst()
        System.out.println(set.pollFirst());

        // 9. pollLast()
        System.out.println(set.pollLast());

        // 10. contains()
        System.out.println(set.contains(30));

        // 11. remove()
        set.remove(20);

        // 12. size()
        System.out.println(set.size());

        // 13. descendingSet()
        System.out.println(set.descendingSet());

        // 14. headSet()
        System.out.println(set.headSet(40));

        // 15. tailSet()
        System.out.println(set.tailSet(30));

        // 16. subSet()
        System.out.println(set.subSet(10, 40));

        // 17. Iterate
        for (int value : set) {
            System.out.println(value);
        }

        // 18. clear()
        set.clear();
		
		
	}
}
