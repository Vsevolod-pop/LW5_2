import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

public class SimpleGraphBuilder {
    private static final Color[] COLORS = {Color.BLUE, Color.RED, Color.GREEN};
    private static final String[] ALGORITHMS = {"linear", "linearWithBarrier", "binary"};

    public static void buildCharts() throws IOException {
        Map<String, List<Point>> timeData = new HashMap<>();
        Map<String, List<Point>> compData = new HashMap<>();

        for (String algo : ALGORITHMS) {
            timeData.put(algo, new ArrayList<>());
            compData.put(algo, new ArrayList<>());
        }

        // Читаем CSV-файл
        try (BufferedReader br = new BufferedReader(new FileReader("results.csv"))) {
            String line;
            br.readLine(); // Пропускаем заголовок
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int size = Integer.parseInt(parts[0]);
                String algo = parts[1];
                double time = Double.parseDouble(parts[2]);
                int comparisons = (int) Math.round(Double.parseDouble(parts[3]));

                timeData.get(algo).add(new Point(size, (int) time));
                compData.get(algo).add(new Point(size, comparisons));
            }
        }

        // Создаём и отображаем графики
        createAndShowGraph("Время выполнения", "Размер массива", "Время (нс)", timeData, "time_graph.png");
        createAndShowGraph("Количество сравнений", "Размер массива", "Сравнения", compData, "comparisons_graph.png");
    }

    private static void createAndShowGraph(String title, String xLabel, String yLabel,
                                          Map<String, List<Point>> data, String filename) throws IOException {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        GraphPanel panel = new GraphPanel(data, title, xLabel, yLabel);
        frame.add(panel);
        frame.setSize(900, 600); // Увеличен размер для размещения легенды
        frame.setVisible(true);

        // Сохраняем в файл
        saveGraphToFile(panel, filename);
    }

    private static void saveGraphToFile(GraphPanel panel, String filename) throws IOException {
        BufferedImage image = new BufferedImage(panel.getWidth(), panel.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        panel.paint(g2d);
        g2d.dispose();
        ImageIO.write(image, "png", new File(filename));
    }

    static class GraphPanel extends JPanel {
        private final Map<String, List<Point>> data;
        private final String title, xLabel, yLabel;

        public GraphPanel(Map<String, List<Point>> data, String title, String xLabel, String yLabel) {
            this.data = data;
            this.title = title;
            this.xLabel = xLabel;
            this.yLabel = yLabel;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Font font = new Font("Arial", Font.PLAIN, 12);
            g2d.setFont(font);

            int margin = 50;
            int width = getWidth() - 2 * margin;
            int height = getHeight() - 2 * margin;

            // Находим min/max для осей
            double xMin = Double.MAX_VALUE, xMax = Double.MIN_VALUE;
            double yMin = Double.MAX_VALUE, yMax = Double.MIN_VALUE;
            for (List<Point> points : data.values()) {
                for (Point p : points) {
                    xMin = Math.min(xMin, p.x);
                    xMax = Math.max(xMax, p.x);
                    yMin = Math.min(yMin, p.y);
                    yMax = Math.max(yMax, p.y);
                }
            }

            // Рисуем заголовок
            g2d.drawString(title, width / 2 - 50, 20);

            // Рисуем оси
            g2d.drawLine(margin, getHeight() - margin, margin + width, getHeight() - margin); // X
            g2d.drawLine(margin, margin, margin, getHeight() - margin); // Y

            // Подписи осей
            g2d.drawString(xLabel, margin + width / 2, getHeight() - 10);
            g2d.rotate(-Math.PI / 2);
            g2d.drawString(yLabel, -getHeight() / 2, 10);
            g2d.rotate(Math.PI / 2);

            // Рисуем легенду
            int legendX = margin + width + 10; // Позиция легенды
            int legendY = margin;
            int legendGap = 20; // Расстояние между строками легенды
            for (int i = 0; i < ALGORITHMS.length; i++) {
                g2d.setColor(COLORS[i % COLORS.length]);
                g2d.fillOval(legendX - 15, legendY + i * legendGap - 3, 6, 6); // Точка-образец
                g2d.setColor(Color.BLACK);
                g2d.drawString(ALGORITHMS[i], legendX, legendY + i * legendGap); // Подпись
            }

            // Рисуем линии графиков и точки
            int colorIndex = 0;
            for (String algo : data.keySet()) {
                List<Point> points = data.get(algo);
                g2d.setColor(COLORS[colorIndex % COLORS.length]);
                for (int i = 0; i < points.size() - 1; i++) {
                    Point p1 = points.get(i);
                    Point p2 = points.get(i + 1);
                    int x1 = margin + (int) ((p1.x - xMin) / (xMax - xMin) * width);
                    int y1 = getHeight() - margin - (int) ((p1.y - yMin) / (yMax - yMin) * height);
                    int x2 = margin + (int) ((p2.x - xMin) / (xMax - xMin) * width);
                    int y2 = getHeight() - margin - (int) ((p2.y - yMin) / (yMax - yMin) * height);

                    g2d.drawLine(x1, y1, x2, y2); // Рисуем линию

                    // Рисуем точки на графике
                    g2d.fillOval(x1 - 3, y1 - 3, 6, 6);
                    g2d.fillOval(x2 - 3, y2 - 3, 6, 6);

                    // Отображаем значения рядом с точками (опционально)
                    g2d.drawString(String.valueOf(p1.y), x1 + 5, y1 - 5);
                }
                colorIndex++;
            }
        }
    }
}
