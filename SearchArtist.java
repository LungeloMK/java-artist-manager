import javax.swing.JOptionPane;
import java.util.ArrayList;

public class SearchArtist {

    public static void main(String[] args) {
        ArrayList<String> artistNames = new ArrayList<>();
        artistNames.add("Khethelo");
        artistNames.add("Lungelo");
        artistNames.add("Ayanda");

        String searchName = JOptionPane.showInputDialog(
                "Enter the artist name you want to search");

        boolean isFound = false;
        int index = -1;

        for (String an : artistNames) {
            if (an.equalsIgnoreCase(searchName)) {
                index = artistNames.indexOf(an);
                isFound = true;
                break;
            }
        }

        if (isFound) {
            JOptionPane.showMessageDialog(
                    null,
                    "Artist " + searchName + " is present and on index " + index
            );
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "Artist " + searchName + " is not in the list"
            );
        }
    }
}
