package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Arraylist {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        // 1. add() - Insert elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);

        System.out.println(list);

        // 2. add(index, element)
        list.add(1, 15);
        System.out.println(list);

        // 3. addAll() - Add multiple elements
        ArrayList<Integer> another = new ArrayList<>();
        another.add(40);
        another.add(50);

        list.addAll(another);
        System.out.println(list);

        // 4. get() - Retrieve using index
        System.out.println(list.get(2));

        // 5. set() - Update an element
        list.set(0, 100);
        System.out.println(list);

        // 6. remove(index)
        list.remove(1);
        System.out.println(list);

        // 7. remove(Object)
        list.remove(Integer.valueOf(20));
        System.out.println(list);

        // 8. contains()
        System.out.println(list.contains(30));

        // 9. indexOf()
        System.out.println(list.indexOf(30));

        // 10. lastIndexOf()
        System.out.println(list.lastIndexOf(20));

        // 11. size()
        System.out.println(list.size());

        // 12. isEmpty()
        System.out.println(list.isEmpty());

        // 13. Iteration using for-each
        for (int value : list) {
            System.out.println(value);
        }

        // 14. Iterator
        Iterator<Integer> itr = list.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 15. Sorting
        Collections.sort(list);
        System.out.println(list);

        // 16. Reverse
        Collections.reverse(list);
        System.out.println(list);

        // 17. Convert to array
        Object[] arr = list.toArray();

        // 18. clear()
        list.clear();
        System.out.println(list);
    }
}

		
//		
//		ArrayList<String> array=new ArrayList<>();
//		array.add("s");
//		array.add("a");
//		array.add("k");
//		array.add("t");
//		array.add("h");
//		array.add("i");
//		array.set(2, "k");
//		array.remove(1);
//		
//		System.out.println(array.get(2));
//		System.out.println(array.size());
//		System.out.println(array.isEmpty());
//		array.clear();
		


