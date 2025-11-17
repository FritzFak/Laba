import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class Pidr {
    public static void main(String[] args) {
        // основной фрейм
        JFrame frame = new JFrame("Вопрос");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(658, 677);
        frame.setLayout(null); // абсолютное расположение

        // изображение для фона
        try {
            BufferedImage backgroundImage = ImageIO.read(new File("D://IDEAPROJECT//Pidr//Pidr/pidr2.jpg")); // путь к картинке
            JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage));
            backgroundLabel.setLayout(new FlowLayout());
            backgroundLabel.setBounds(0, 0, 800, 600);
            frame.setContentPane(backgroundLabel);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Не удалось загрузить изображение: " + e.getMessage());
            e.printStackTrace();
        }

        // метка с текстом
        JLabel questionLabel = new JLabel("Ты пидр?");
        questionLabel.setForeground(Color.PINK); // цвет текста
        questionLabel.setFont(new Font("Arial", Font.BOLD, 88));
        questionLabel.setBounds(50, 190, 600, 180); // Изменено положение метки
        frame.add(questionLabel);

        // кнопка "Да!"
        JButton yesButton = new JButton("Да!");
        yesButton.setBounds(420, 400, 150, 50); // Изменено положение кнопки
        yesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Я так и знал, чамар пидорский!");
            }
        });
        frame.add(yesButton);

        // кнопка "Нет!"
        JButton noButton = new JButton("Нет!");
        noButton.setBounds(420, 460, 150, 50); // Изменено положение кнопки
        noButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Пидора ответ!!!АЗАЗА");
            }
        });
        frame.add(noButton);

        // видимый фрейм
        frame.setVisible(true);
    }
}