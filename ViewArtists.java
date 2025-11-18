import javax.swing.JOptionPane;
import java.util.ArrayList;

public class ViewArtists {

    public static void main(String[] args) {
        ArrayList<String> artistNames = new ArrayList<>();
        artistNames.add("Khethelo");
        artistNames.add("Lungelo");
        artistNames.add("Ayanda");

        if (artistNames.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "There are currently no artists to display"
            );
        } else {
            String output = "";
            for (String artistName : artistNames) {
                output += artistName + "\n";
            }
            JOptionPane.showMessageDialog(null, output);
        }
    }
}
