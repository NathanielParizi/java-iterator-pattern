public class PatternTest extends IteratorExample {
    public static void main(String[] args) throws Exception {
        Playlist p = new Playlist("A", "B");
        java.util.Iterator<String> it = p.iterator();
        assert it.next().equals("A") && p.iterator().next().equals("A");
        assert it.next().equals("B") && !it.hasNext();
        try { it.next(); throw new AssertionError(); } catch (java.util.NoSuchElementException expected) {}
        System.out.println("Tests passed");
    }
}
