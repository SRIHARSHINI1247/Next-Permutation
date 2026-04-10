import javax.swing.*;
import java.awt.*;
import java.util.*;

public class NextPermutationVisualizer extends JPanel {

    int[] nums;
    int highlight1 = -1, highlight2 = -1;
    JTextArea logArea = new JTextArea();

    public NextPermutationVisualizer(int[] input) {
        this.nums = input;

        setLayout(new BorderLayout());

        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(logArea);

        add(scroll, BorderLayout.SOUTH);

        new Thread(this::runAlgorithm).start();
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
        try { Thread.sleep(700); } catch (Exception e) {}
    }

    private void runAlgorithm() {
        int n = nums.length;
        int idx = -1;

        log("Input Array: " + Arrays.toString(nums));

        // Step 1: Find breakpoint
        log("Step 1: Finding breakpoint...");
        for (int i = n - 2; i >= 0; i--) {
            highlight1 = i;
            repaint();
            log("Checking nums[" + i + "] < nums[" + (i + 1) + "]");

            if (nums[i] < nums[i + 1]) {
                idx = i;
                log("Breakpoint found at index: " + idx);
                break;
            }
        }

        if (idx == -1) {
            log("No breakpoint → reversing entire array");
        }

        // Step 2: Swap
        if (idx != -1) {
            log("Step 2: Finding element to swap...");
            for (int i = n - 1; i > idx; i--) {
                highlight1 = idx;
                highlight2 = i;
                repaint();

                log("Comparing nums[" + i + "] > nums[" + idx + "]");

                if (nums[i] > nums[idx]) {
                    log("Swapping " + nums[idx] + " and " + nums[i]);
                    swap(i, idx);
                    repaint();
                    break;
                }
            }
        }

        log("After Swap: " + Arrays.toString(nums));

        // Step 3: Reverse
        log("Step 3: Reversing suffix...");
        int start = idx + 1, end = n - 1;

        while (start < end) {
            highlight1 = start;
            highlight2 = end;
            repaint();

            log("Swapping " + nums[start] + " and " + nums[end]);
            swap(start, end);

            start++;
            end--;
        }

        highlight1 = highlight2 = -1;
        repaint();

        log("Final Output: " + Arrays.toString(nums));
    }

    private void swap(int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int x = 80, y = 100, size = 60;

        for (int i = 0; i < nums.length; i++) {
            if (i == highlight1)
                g.setColor(Color.RED);
            else if (i == highlight2)
                g.setColor(Color.BLUE);
            else
                g.setColor(Color.LIGHT_GRAY);

            g.fillRect(x + i * 80, y, size, size);

            g.setColor(Color.BLACK);
            g.drawRect(x + i * 80, y, size, size);

            g.drawString(String.valueOf(nums[i]), x + i * 80 + 25, y + 35);
        }

        g.drawString("Next Permutation Visualizer", 120, 40);
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        String[] options = {"Manual Input", "Random Input"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose Input Type",
                "Input Selection",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        int[] nums;

        if (choice == 0) {
            // ✅ Manual Input (FIXED)
            String input = JOptionPane.showInputDialog(
                    "Enter numbers (space or comma separated):");

            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Invalid input!");
                return;
            }

            // 🔥 Supports BOTH space & comma
            String[] parts = input.trim().split("[,\\s]+");

            nums = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                nums[i] = Integer.parseInt(parts[i]);
            }

        } else {
            // ✅ Random Input
            Random rand = new Random();
            int n = rand.nextInt(5) + 3; // size 3–7
            nums = new int[n];

            for (int i = 0; i < n; i++) {
                nums[i] = rand.nextInt(9) + 1;
            }
        }

        JFrame frame = new JFrame("Code Visualizer");
        NextPermutationVisualizer panel = new NextPermutationVisualizer(nums);

        frame.add(panel);
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}