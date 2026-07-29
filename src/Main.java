import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.sound.sampled.Clip;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Path NAME_FILE = Path.of("res", "list.txt");

    private static final ImageIcon IDLE_ICON =
            new ImageIcon(Main.class.getResource("/oia-uia.png"));

    private static final ImageIcon LOOP_ICON =
            new ImageIcon(Main.class.getResource("/oia-uia-loop.gif"));

    private final JPanel bottomPanel =
            new JPanel(new FlowLayout(FlowLayout.CENTER, 85, 85));

    private final JLabel imageLabel =
            new JLabel(IDLE_ICON);

    private final List<String> allNames = new ArrayList<>();
    private final Set<String> pickedNames = new HashSet<>();

    private final SoundAdapter sound = new SoundAdapter();

    private int numberToPick = 1;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main frame = new Main();
            frame.setVisible(true);
        });
    }

    public Main() {
        super("Random Name Picker");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(content);

        content.add(createCenterPanel(), BorderLayout.CENTER);
        content.add(bottomPanel, BorderLayout.SOUTH);

        loadNames();
    }

    private JPanel createCenterPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.add(imageLabel);

        imageLabel.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                startAnimation();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                stopAnimation();
                pickRandomNames();
            }
        });

        return panel;
    }

    private void startAnimation() {

        imageLabel.setIcon(LOOP_ICON);

        try {
            sound.load("res/oiauia.wav");
            sound.play();
            sound.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        bottomPanel.removeAll();
        bottomPanel.revalidate();
        bottomPanel.repaint();
    }

    private void stopAnimation() {

        imageLabel.setIcon(IDLE_ICON);

        sound.stop();
        sound.close();
    }

    private void loadNames() {

        try {
            Files.readAllLines(NAME_FILE)
                    .stream()
                    .map(String::trim)
                    .filter(name -> !name.isEmpty())
                    .forEach(allNames::add);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load " + NAME_FILE,
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void pickRandomNames() {

        List<String> available = new ArrayList<>();

        for (String name : allNames) {
            if (!pickedNames.contains(name)) {
                available.add(name);
            }
        }

        if (available.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No more names to pick.",
                    "Finished",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Collections.shuffle(available);

        List<String> selected =
                available.subList(0, Math.min(numberToPick, available.size()));

        pickedNames.addAll(selected);

        showNames(selected);
    }

    private void showNames(List<String> names) {

        bottomPanel.removeAll();

        for (String name : names) {

            JLabel label = new JLabel(name, SwingConstants.CENTER);
            label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 25));

            bottomPanel.add(label);
        }

        bottomPanel.revalidate();
        bottomPanel.repaint();
    }
}