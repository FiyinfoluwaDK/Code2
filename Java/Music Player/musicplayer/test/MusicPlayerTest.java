import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MusicPlayerTest {

    @Test
    public void testPlayStartsFirstSong() {
        MusicPlayer player = new MusicPlayer();
        player.addSong("Song A");


        player.play();

        assertEquals("Song A", player.getCurrentSong());
        assertTrue(player.isPlaying());
    }

    @Test
    public void testNextAndPreviousMoveThroughPlaylist() {
        MusicPlayer player = new MusicPlayer();
        player.addSong("Song A");
        player.addSong("Song B");
        player.addSong("Song C");

        player.play();

        player.next();
        assertEquals("Song B", player.getCurrentSong());

        player.next();
        player.previous();

        assertEquals("Song B", player.getCurrentSong());

        player.previous();
        player.previous();

        assertEquals("Song A", player.getCurrentSong());
    }

    @Test
    public void testPlaybackStopsAtLastSong() {
        MusicPlayer player = new MusicPlayer();
        player.addSong("Song A");
        player.addSong("Song B");
        player.addSong("Song C");

        player.play();
        player.next();
        player.next();

        assertEquals("Song C", player.getCurrentSong());
        assertTrue(player.isPlaying());


        player.next();

        assertEquals("Song C", player.getCurrentSong());
        assertFalse(player.isPlaying());
    }

    @Test
    public void testShuffleKeepsAllSongsAndCurrentSong() {
        MusicPlayer player = new MusicPlayer();
        player.addSong("Song A");
        player.addSong("Song B");
        player.addSong("Song C");

        player.play();
        player.next();

        player.shuffle();

        assertEquals("Song B", player.getCurrentSong());

        ArrayList<String> expected = new ArrayList<>(
                Arrays.asList("Song A", "Song B", "Song C"));

        ArrayList<String> actual = player.getSongs();

        Collections.sort(expected);
        Collections.sort(actual);

        assertEquals(expected, actual);

        assertTrue(player.isPlaying());
    }

    @Test
    public void testEmptyPlaylistDoesNotPlay() {
        MusicPlayer player = new MusicPlayer();

        player.play();
        player.next();
        player.previous();
        player.shuffle();

        assertNull(player.getCurrentSong());
        assertFalse(player.isPlaying());
    }

    @Test
    public void testRejectsEmptySongTitle() {
        MusicPlayer player = new MusicPlayer();

        assertThrows(IllegalArgumentException.class, () -> {
            player.addSong("  ");
        });
    }
}