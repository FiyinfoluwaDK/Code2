import java.util.ArrayList;

public class MusicPlayer {

    private ArrayList<String> songs = new ArrayList<>();
    private int currentSong = -1;
    private boolean playing = false;

    public void addSong(String song) {
        if (song == null || song.trim().isEmpty()) {
            throw new IllegalArgumentException("Song title cannot be empty.");
        }

        songs.add(song);
    }

    public void play() {
        if (songs.size() == 0) {
            return;
        }

        if (currentSong == -1) {
            currentSong = 0;
        }

        playing = true;
    }


    public void next() {
        if (currentSong == -1) {
            return;
        }

        if (currentSong < songs.size() - 1) {
            currentSong++;
        } else {
            playing = false;
        }
    }


    public void previous() {
        if (currentSong > 0) {
            currentSong--;
        }
    }


    public void shuffle() {
        if (songs.size() > 1) {
            String song = songs.get(currentSong);

            java.util.Collections.shuffle(songs);

            currentSong = songs.indexOf(song);
        }
    }


    public void stop() {
        playing = false;
    }


    public String getCurrentSong() {
        if (currentSong == -1) {
            return null;
        }

        return songs.get(currentSong);
    }


    public boolean isPlaying() {
        return playing;
    }


    public ArrayList<String> getSongs() {
        return new ArrayList<>(songs);
    }
}