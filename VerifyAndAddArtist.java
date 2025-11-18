import javax.swing.JOptionPane;
import java.util.ArrayList;

public class VerifyAndAddArtist {

    public static void main(String[] args) {
        ArrayList<String> artistNames = new ArrayList<>();
        artistNames.add("Khethelo");
        artistNames.add("Lungelo");

        String name = JOptionPane.showInputDialog("Enter the artist name:");

        boolean isContained = artistNames.contains(name);

        if (isContained) {
            JOptionPane.showMessageDialog(null, "Artist is already there");
        } else {
            artistNames.add(name);
            JOptionPane.showMessageDialog(null, "Artist is added");
        }
    }
}