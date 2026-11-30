package BattleArena.entities;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Random;

public class ComputerEntity extends JLabel {

    private static final int IMAGE_WIDTH = 300;
    private static final int IMAGE_HEIGHT = 300;

    private String character;

    private ImageIcon idleImage;
    private ImageIcon attackImage;
    private ImageIcon blockImage;
    private ImageIcon healImage;

    private Timer animationTimer;

    public ComputerEntity() {
        this(getRandomCharacter());
    }

    public ComputerEntity(String character) {
        setBounds(0, 70, 350, 500);
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);

        chosenCharacter(character);
    }

    private static String getRandomCharacter() {

        String[] characters = {
                "Mage",
                "Assassin",
                "Knight",
                "Berserker"
        };

        Random random = new Random();

        return characters[random.nextInt(characters.length)];
    }

    public void chosenCharacter(String character) {
        this.character = character;

        String prefix;

        switch (character.toLowerCase()) {
            case "mage":
                prefix = "Mage";
                break;

            case "assassin":
                prefix = "Assassin";
                break;

            case "knight":
                prefix = "Knight";
                break;

            case "berserker":
                prefix = "Berserker";
                break;

            default:
                throw new IllegalArgumentException(
                        "Unknown character: " + character
                );
        }

        idleImage = loadImage(prefix + " idle.png");
        attackImage = loadImage(prefix + " attack.png");
        blockImage = loadImage(prefix + " block.png");
        healImage = loadImage(prefix + " heal.png");

        showImage(idleImage);
    }

    private ImageIcon loadImage(String fileName) {
        String path = "/BattleArena/characterPictures/" + fileName;

        URL imageURL = getClass().getResource(path);

        if (imageURL == null) {
            throw new IllegalStateException(
                    "Could not find image: " + path
            );
        }

        return new ImageIcon(imageURL);
    }

    private void showImage(ImageIcon image) {
        if (image == null) {
            return;
        }

        BufferedImage flippedImage = new BufferedImage(
                IMAGE_WIDTH,
                IMAGE_HEIGHT,
                BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g2d = flippedImage.createGraphics();

        Image originalImage = image.getImage();

        g2d.drawImage(
                originalImage,
                IMAGE_WIDTH, 0,
                -IMAGE_WIDTH, IMAGE_HEIGHT,
                null
        );

        g2d.dispose();

        setIcon(new ImageIcon(flippedImage));
    }

    public void attack() {
        playAnimation(attackImage, 500);
    }

    public void shield() {
        playAnimation(blockImage, 2000);
    }

    public void heal() {
        playAnimation(healImage, 1000);
    }

    private void playAnimation(ImageIcon image, int duration) {
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }

        showImage(image);

        animationTimer = new Timer(duration, e -> showImage(idleImage));
        animationTimer.setRepeats(false);
        animationTimer.start();
    }

    public String getCharacter() {
        return character;
    }
}