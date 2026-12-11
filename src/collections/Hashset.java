package collections;

import java.util.HashSet;

public class Hashset {

	public static void main(String args[]) {
	 
	HashSet<Integer> rollno=new HashSet<>();
	rollno.add(100);
	rollno.add(200);
	rollno.add(300);
	rollno.add(400);
	
	rollno.remove(300);
	
	System.out.println(rollno.isEmpty());
	System.out.println(rollno.contains(300));
	System.out.println(rollno);
	
	for(Integer result:rollno) {
		if(result==400) {
		System.out.println(result);
		

        HashSet<Integer> set = new HashSet<>();

        // 1. add()
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate ignored

        System.out.println(set);

        // 2. addAll()
        HashSet<Integer> another = new HashSet<>();
        another.add(40);
        another.add(50);

        set.addAll(another);

        // 3. contains()
        System.out.println(set.contains(20));

        // 4. remove()
        set.remove(10);

        // 5. size()
        System.out.println(set.size());

        // 6. isEmpty()
        System.out.println(set.isEmpty());

        // 7. Iterate
        for (int value : set) {
            System.out.println(value);
        }

        // 8. Iterator
        var itr = set.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 9. Convert to array
        Object[] arr = set.toArray();

        // 10. Retain common elements
        HashSet<Integer> common = new HashSet<>();
        common.add(20);
        common.add(50);

        set.retainAll(common);

        System.out.println(set);

        // 11. Remove multiple elements
        set.removeAll(common);

        // 12. clear()
        set.clear();
		}
	}	
}
}
