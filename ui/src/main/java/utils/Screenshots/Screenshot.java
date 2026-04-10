package utils.Screenshots;


import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Base64;
import java.util.HashSet;
import java.util.Set;

public class Screenshot implements Serializable {
    private static final long serialVersionUID = 1241241256734156872L;

    private transient BufferedImage image;
    private Set<Coords> ignoredAreas = new HashSet<>();
    private Coords originShift = new Coords(0, 0);


    public Screenshot(BufferedImage image) {
        this.image = image;
    }

    public BufferedImage getImage() {
        return image;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        ImageIO.write(image, "png", out);
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        image = ImageIO.read(in);
    }

    public String convertToBase64() {
        byte[] imageBytes = new byte[0];
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            ImageIO.write(getImage(), "png", bos);
            imageBytes = Base64.getEncoder().encode(bos.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return new String(imageBytes);
    }

}
