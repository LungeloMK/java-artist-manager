import javax.swing.JOptionPane;
import java.util.ArrayList;

public class RemoveArtist {

    public static void main(String[] args) {
        ArrayList<String> artistNames = new ArrayList<>();
        artistNames.add("Khethelo");
        artistNames.add("Lungelo");

        if (artistNames.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nothing to remove as the list is empty");
        } else {
            artistNames.clear();
            JOptionPane.showMessageDialog(null, "Artist(s) removed");
        }
    }
}