import java.util.*;

public class IteratorExample {
    static class Playlist implements Iterable<String> {
        private final String[] tracks;
        Playlist(String... tracks) { this.tracks = tracks.clone(); }

        public Iterator<String> iterator() {
            return new Iterator<String>() {
                private int position;
                public boolean hasNext() { return position < tracks.length; }
                public String next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return tracks[position++];
                }
            };
        }
    }

    public static void main(String[] args) throws Exception {
        for (String track : new Playlist("Intro", "Finale")) System.out.println(track);
    }
}
