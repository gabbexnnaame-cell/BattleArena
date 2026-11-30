package BattleArena.components;

import javax.swing.*;
import java.awt.*;

public class GameButton extends JButton {

    // Regular text button
    public GameButton(String text) {
        super(text);

        setFont(new Font("Serif", Font.BOLD, 22));
        setForeground(Color.WHITE);
        setBackground(new Color(40, 40, 60));

        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Image button
    public GameButton(String imagePath, int width, int height) {

        setIcon(loadImage(imagePath, width, height));

        onHover(imagePath, width, height);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setBorder(null);
        setMargin(new Insets(0, 0, 0, 0));

        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);

        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);

        setIconTextGap(0);

        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // find hover image
    private void onHover(String imagePath, int width, int height) {

        String hoverPath = imagePath.replace(".png", "_hover.png");

        if (getClass().getResource(hoverPath) != null) {
            setRolloverIcon(loadImage(hoverPath, width, height));
            setRolloverEnabled(true);
        }
    }

    public void setButtonImage(String imagePath, int width, int height) {

        setIcon(loadImage(imagePath, width, height));

        setRolloverIcon(null);
        onHover(imagePath, width, height);

        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.CENTER);

        setForeground(Color.WHITE);
        setFont(new Font("Serif", Font.BOLD, 22));
    }

    // Load and resize image
    private ImageIcon loadImage(String path, int width, int height) {

        ImageIcon icon = new ImageIcon(
                getClass().getResource(path)
        );

        Image scaledImage = icon.getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);

        return new ImageIcon(scaledImage);
    }
}