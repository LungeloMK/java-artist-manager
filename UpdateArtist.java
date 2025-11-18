import javax.swing.JOptionPane;
import java.util.ArrayList;

public class UpdateArtist {

    public static void main(String[] args) {
        ArrayList<String> artistNames = new ArrayList<>();
        artistNames.add("Khethelo");
        artistNames.add("Lungelo");
        artistNames.add("Ayanda");

        String prompt = "Please enter the index from the range [ 0 to " 
                        + (artistNames.size() - 1) + " ]";

        int ul = Integer.parseInt(JOptionPane.showInputDialog(prompt));

        while (ul < 0 || ul >= artistNames.size()) {
            ul = Integer.parseInt(JOptionPane.showInputDialog(prompt));
        }

        String upda = JOptionPane.showInputDialog("Enter a new artist name to update");
        String oldName = artistNames.get(ul);
        artistNames.set(ul, upda);

        JOptionPane.showMessageDialog(
            null,
            "Old name is " + oldName + " and the new name is " + artistNames.get(ul)
        );
    }
}