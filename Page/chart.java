package Page;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class chart extends JPanel {
    List<Integer> values = new ArrayList<>();
    List<String> labels = new ArrayList<>();
    Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW, Color.ORANGE, Color.MAGENTA};
    int highlightedIndex = -1;

    public chart(List<Integer> values, List<String> labels) {
        this.values = values;
        this.labels = labels;
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                double angle = Math.atan2(y - 150, x - 150);
                if (angle < 0) angle += 2 * Math.PI;
                double totalAngle = 0;
                int total = values.stream().mapToInt(Integer::intValue).sum();
                for (int i = 0; i < values.size(); i++) {
                    double arcAngle = (values.get(i) * 360.0 / total) * Math.PI / 180;
                    if (angle >= totalAngle && angle < totalAngle + arcAngle) {
                        if (highlightedIndex != i) {
                            highlightedIndex = i;
                            repaint();
                        }
                        return;
                    }
                    totalAngle += arcAngle;
                }
                if (highlightedIndex != -1) {
                    highlightedIndex = -1;
                    repaint();
                }
            }
        });
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        int total = values.stream().mapToInt(Integer::intValue).sum();
        int startAngle = 0;

        for (int i = 0; i < values.size(); i++) {
            int arcAngle = (int) Math.round((values.get(i) * 360.0 / total));
            g2d.setColor(colors[i % colors.length]);

            if (i == highlightedIndex) {
                g2d.fill(new Arc2D.Double(30, 30, 240, 240, startAngle, arcAngle, Arc2D.PIE));
            } else {
                g2d.fill(new Arc2D.Double(50, 50, 200, 200, startAngle, arcAngle, Arc2D.PIE));
            }

            // Calculate the label position
            double angle = Math.toRadians(startAngle + arcAngle / 2.0);
            int x = (int) (150 + 130 * Math.cos(angle));
            int y = (int) (150 + 130 * Math.sin(angle));
            g2d.setColor(Color.BLACK);

            if (i == highlightedIndex) {
                g2d.drawString(labels.get(i) + ": " + values.get(i), x, y);
            }

            startAngle += arcAngle;
        }
    }

    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        // Example values and labels
        values.add(56);
        values.add(78);
        values.add(34);
        labels.add("A");
        labels.add("B");
        labels.add("C");
        labels.add("D");

        JFrame frame = new JFrame();
        chart pieChart = new chart(values, labels);
        frame.add(pieChart);
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
