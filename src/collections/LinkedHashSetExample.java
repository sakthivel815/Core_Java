package collections;

import java.util.LinkedHashSet;

public class LinkedHashSetExample {
    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        // 1. add()
        set.add(30);
        set.add(10);
        set.add(20);
        set.add(10);

        // Maintains insertion order
        System.out.println(set);

        // 2. addAll()
        LinkedHashSet<Integer> another = new LinkedHashSet<>();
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

        // 9. retainAll()
        LinkedHashSet<Integer> common = new LinkedHashSet<>();
        common.add(20);
        common.add(40);

        set.retainAll(common);

        // 10. removeAll()
        set.removeAll(common);

        // 11. clear()
        set.clear();
    }
}

