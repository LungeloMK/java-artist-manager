import javax.swing.JOptionPane;
import java.util.ArrayList;

public class AddArtist {

    public static void main(String[] args) {
        ArrayList<Artist> artists = new ArrayList<>();

        String name = JOptionPane.showInputDialog("Enter artist name:");
        char category = JOptionPane
                .showInputDialog("Enter artist category (single letter):")
                .charAt(0);
        int score = Integer.parseInt(
                JOptionPane.showInputDialog("Enter artist score (e.g. 90):"));
        boolean active = Boolean.parseBoolean(
                JOptionPane.showInputDialog("Is the artist active? (true/false):"));

        artists.add(new Artist(name, category, score, active));

        JOptionPane.showMessageDialog(null, "Artist added: " + artists.get(0));
    }

    // Simple Artist class so this file can compile on its own
    static class Artist {
        String name;
        char category;
        int score;
        boolean active;

        Artist(String name, char category, int score, boolean active) {
            this.name = name;
            this.category = category;
            this.score = score;
            this.active = active;
        }

        @Override
        public String toString() {
            return name + " (" + category + ", " + score + ", active=" + active + ")";
        }
    }
}
