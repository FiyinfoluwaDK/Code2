import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        MusicPlayer player = new MusicPlayer();

        String choice = "";

        while (!choice.equals("7")) {

            System.out.println("""
            ===== MUSIC PLAYER =====
            1. Play
            2. Add a song
            3. Stop
            4. Next
            5. Previous
            6. Shuffle
            7. Turn off the player

            Enter your choice: """);
            choice = input.nextLine();

            switch (choice) {

                case "1":
                    player.play();

                    if (player.isPlaying()) {
                        System.out.println("Now playing: " + player.getCurrentSong());
                    } else {
                        System.out.println("Playlist is empty.");
                    }
                    break;

                case "2":
                    System.out.print("Enter song title: ");
                    String song = input.nextLine();

                    try {
                        player.addSong(song);
                        System.out.println(song + " added to playlist.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "3":
                    player.stop();
                    System.out.println("Music stopped.");
                    break;

                case "4":
                    player.next();

                    if (player.isPlaying()) {
                        System.out.println("Now playing: " + player.getCurrentSong());
                    } else {
                        System.out.println("Reached the end of the playlist.");
                    }
                    break;

                case "5":
                    player.previous();

                    if (player.getCurrentSong() != null) {
                        System.out.println("Now playing: " + player.getCurrentSong());
                    } else {
                        System.out.println("No song selected.");
                    }
                    break;

                case "6":
                    player.shuffle();
                    System.out.println("Playlist shuffled.");

                    if (player.getCurrentSong() != null) {
                        System.out.println("Current song: " + player.getCurrentSong());
                    }
                    break;

                case "7":
                    System.out.println("Turning off Music Player...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
        System.out.println("Music Player turned off.");
    }
}