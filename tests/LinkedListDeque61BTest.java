import jh61b.utils.Reflection;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    @Test
    /** In this test, we have three different assert statements that verify that addFirst works correctly. */
    public void addFirstTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addFirst("back"); // after this call we expect: ["back"]
        assertThat(lld1.toList()).containsExactly("back").inOrder();

        lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
        assertThat(lld1.toList()).containsExactly("middle", "back").inOrder();

        lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();

        /* Note: The first two assertThat statements aren't really necessary. For example, it's hard
           to imagine a bug in your code that would lead to ["front"] and ["front", "middle"] failing,
           but not ["front", "middle", "back"].
         */
    }

    @Test
    /** In this test, we use only one assertThat statement. IMO this test is just as good as addFirstTestBasic.
     *  In other words, the tedious work of adding the extra assertThat statements isn't worth it. */
    public void addLastTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addLast("front"); // after this call we expect: ["front"]
        lld1.addLast("middle"); // after this call we expect: ["front", "middle"]
        lld1.addLast("back"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    /** This test performs interspersed addFirst and addLast calls. */
    public void addFirstAndAddLastTest() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();

        /* I've decided to add in comments the state after each call for the convenience of the
           person reading this test. Some programmers might consider this excessively verbose. */
        lld1.addLast(0);   // [0]
        lld1.addLast(1);   // [0, 1]
        lld1.addFirst(-1); // [-1, 0, 1]
        lld1.addLast(2);   // [-1, 0, 1, 2]
        lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

        assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
    }

    // Below, you'll write your own tests for LinkedListDeque61B.
    @Test
    public void toListEmptyTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        assertThat(lld1.toList()).isEmpty();
    }

    @Test
    public void isEmptyTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        assertThat(lld1.isEmpty()).isTrue();
        lld1.addFirst(0);
        assertThat(lld1.isEmpty()).isFalse();
    }

    @Test
    public void sizeTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        assertThat(lld1.size()).isEqualTo(0);
        lld1.addFirst(123);
        assertThat(lld1.size()).isEqualTo(1);
        lld1.addFirst(-123);
        assertThat(lld1.size()).isEqualTo(2);
        lld1.addLast(678980);
        assertThat(lld1.size()).isEqualTo(3);
        lld1.removeFirst();
        lld1.removeFirst();
        lld1.removeFirst();
        assertThat(lld1.size()).isEqualTo(0);
        lld1.removeFirst();
        assertThat(lld1.size()).isEqualTo(0);
    }

    @Test
    public void getTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        assertThat(lld1.get(0)).isEqualTo(null);
        lld1.addLast(1);
        assertThat(lld1.get(0)).isEqualTo(1);
        lld1.addLast(2);
        assertThat(lld1.get(1)).isEqualTo(2);
        lld1.addLast(3);
        assertThat(lld1.get(2)).isEqualTo(3);
        assertThat(lld1.get(0)).isEqualTo(1);
        assertThat(lld1.get(1)).isEqualTo(2);
        assertThat(lld1.get(3)).isEqualTo(null);
        assertThat(lld1.get(-1)).isEqualTo(null);
    }

    @Test
    public void getRecursiveTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        assertThat(lld1.getRecursive(0)).isEqualTo(null);
        lld1.addLast(1);
        assertThat(lld1.getRecursive(0)).isEqualTo(1);
        lld1.addLast(2);
        assertThat(lld1.getRecursive(1)).isEqualTo(2);
        lld1.addLast(3);
        assertThat(lld1.getRecursive(2)).isEqualTo(3);
        assertThat(lld1.getRecursive(0)).isEqualTo(1);
        assertThat(lld1.getRecursive(1)).isEqualTo(2);
        assertThat(lld1.getRecursive(3)).isEqualTo(null);
        assertThat(lld1.getRecursive(-1)).isEqualTo(null);
    }

    @Test
    public void removeFirstTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.addLast(4);
        lld1.addLast(5);
        int one=lld1.removeFirst();
        assertThat(lld1.toList()).containsExactly(2,3,4,5).inOrder();
        int two=lld1.removeFirst();
        assertThat(lld1.toList()).containsExactly(3,4,5).inOrder();
        int three=lld1.removeFirst();
        assertThat(lld1.toList()).containsExactly(4,5).inOrder();
        int four=lld1.removeFirst();
        assertThat(lld1.toList()).containsExactly(5).inOrder();
        int five=lld1.removeFirst();
        assertThat(lld1.toList()).containsExactly().inOrder();
        assertThat(one).isEqualTo(1);
        assertThat(two).isEqualTo(2);
        assertThat(three).isEqualTo(3);
        assertThat(four).isEqualTo(4);
        assertThat(five).isEqualTo(5);
        assertThat(lld1.removeFirst()).isEqualTo(null);
    }

    @Test
    public void removeLastTest(){
        Deque61B<Integer> lld1=new LinkedListDeque61B<>();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.addLast(4);
        lld1.addLast(5);
        int five=lld1.removeLast();
        assertThat(lld1.toList()).containsExactly(1,2,3,4).inOrder();
        int four=lld1.removeLast();
        assertThat(lld1.toList()).containsExactly(1,2,3).inOrder();
        int three=lld1.removeLast();
        assertThat(lld1.toList()).containsExactly(1,2).inOrder();
        int two=lld1.removeLast();
        assertThat(lld1.toList()).containsExactly(1).inOrder();
        int one=lld1.removeLast();
        assertThat(lld1.toList()).containsExactly().inOrder();
        assertThat(one).isEqualTo(1);
        assertThat(two).isEqualTo(2);
        assertThat(three).isEqualTo(3);
        assertThat(four).isEqualTo(4);
        assertThat(five).isEqualTo(5);
        assertThat(lld1.removeLast()).isEqualTo(null);
    }

    @Test
    public void iterableTest(){
        LinkedListDeque61B<Integer> lld1=new LinkedListDeque61B<>();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.addLast(4);
        lld1.addLast(5);
        int expected=1;
        for(int i:lld1){
            assertThat(i).isEqualTo(expected);
            expected++;
        }
    }

    @Test
    public void equalTest(){
        LinkedListDeque61B<Integer> lld1=new LinkedListDeque61B<>();
        LinkedListDeque61B<Integer> lld2=new LinkedListDeque61B<>();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.addLast(4);
        lld1.addLast(5);
        lld2.addLast(1);
        lld2.addLast(2);
        lld2.addLast(3);
        lld2.addLast(4);
        lld2.addLast(5);
        assertThat(lld1.equals(lld2)).isTrue();
        LinkedListDeque61B<Integer> lld3=new LinkedListDeque61B<>();
        lld3.addLast(5);
        lld3.addLast(1);
        lld3.addLast(2);
        lld3.addLast(3);
        lld3.addLast(4);
        assertThat(lld1.equals(lld3)).isFalse();
        LinkedListDeque61B<Integer> lld4=new LinkedListDeque61B<>();
        lld4.addLast(1);
        lld4.addLast(2);
        lld4.addLast(3);
        lld4.addLast(4);
        assertThat(lld1.equals(lld4)).isFalse();
        LinkedListDeque61B<Integer> lld5=new LinkedListDeque61B<>();
        assertThat(lld1.equals(lld5)).isFalse();
        assertThat(lld1.equals(null)).isFalse();
        assertThat(lld1.equals(1)).isFalse();
    }

    @Test
    public void toStringTest(){
        LinkedListDeque61B<Integer> lld1=new LinkedListDeque61B<>();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.addLast(-4);
        lld1.addLast(5);
        assertThat(lld1.toString()).isEqualTo("1, 2, 3, -4, 5");
    }
}