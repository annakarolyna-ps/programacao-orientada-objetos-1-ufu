package spriteframework;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class Sprite {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected boolean visible;
    protected Image image;

    public Sprite() {
        this.visible = true;
        this.width = 0;
        this.height = 0;
    }

    protected void loadImage(String imagePath) {
        try {
            BufferedImage rawImage = ImageIO.read(getClass().getResourceAsStream(imagePath));

            if (rawImage == null) {
                System.err.println("Imagem não encontrada: " + imagePath);
                return;
            }

            int newWidth = 64;
            int newHeight = (int) ((double) rawImage.getHeight() / rawImage.getWidth() * newWidth);
            image = rawImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);

            this.width = newWidth;
            this.height = newHeight;

        } catch (Exception e) {
            System.err.println("Erro ao carregar imagem: " + imagePath);
            e.printStackTrace();
        }
    }

    protected void getImageDimensions() {
        if (this.image != null) {
            this.width = Math.max(1, image.getWidth(null));
            this.height = Math.max(1, image.getHeight(null));
        } else {
            this.width = 1;
            this.height = 1;
        }
    }

    public Image getImage() { return image; }
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public int getWidth() {
        return Math.max(1, this.width);
    }

    public int getHeight() {
        return Math.max(1, this.height);
    }
}
