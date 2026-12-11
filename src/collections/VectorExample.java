package collections;

import java.util.Vector;
import java.util.Enumeration;
import java.util.Collections;

public class VectorExample {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        // 1. add()
        v.add(10);
        v.add(20);
        v.add(30);

        // 2. addElement()
        v.addElement(40);
        
        System.out.println(v);

        // 3. insertElementAt()
        v.insertElementAt(15, 1);

        System.out.println(v);
        // 4. get()
        System.out.println(v.get(0));

        // 5. elementAt()
        System.out.println(v.elementAt(2));

        // 6. firstElement()
        System.out.println(v.firstElement());

        // 7. lastElement()
        System.out.println(v.lastElement());

        // 8. set()
        v.set(0, 100);

        // 9. setElementAt()
        v.setElementAt(200, 1);

        // 10. remove()
        v.remove(2);

        // 11. removeElement()
        v.removeElement(Integer.valueOf(30));

        // 12. removeElementAt()
        v.removeElementAt(0);

        // 13. contains()
        System.out.println(v.contains(40));

        // 14. size()
        System.out.println(v.size());

        // 15. capacity()
        System.out.println(v.capacity());

        // 16. isEmpty()
        System.out.println(v.isEmpty());

        // 17. Enumeration
        Enumeration<Integer> e = v.elements();

        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }
        // 18. Sort
        Collections.sort(v);

        // 19. clear()
        v.clear();
    }
}

