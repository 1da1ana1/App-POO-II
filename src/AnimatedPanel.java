import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import javax.swing.*;

public final class AnimatedPanel extends JPanel implements Runnable {

    
    private final List<BufferedImage> frames;
    private int currentFrameIndex;
    private Thread animationThread;
    private boolean isRunning;
    private int delay;

    private final String[] gifPaths = {
            "lib/pattern_01.gif", "lib/pattern_02.gif", "lib/pattern_03.gif",
            "lib/pattern_04.gif", "lib/pattern_05.gif", "lib/pattern_06.gif",
            "lib/pattern_07.gif", "lib/pattern_08.gif", "lib/pattern_09.gif"
    };

    private record GifFrame(BufferedImage image, int x, int y, String disposal) {}

    public AnimatedPanel() {
        super();
        this.delay = 80;
        this.isRunning = false;
        this.currentFrameIndex = 0;
        this.frames = new ArrayList<>(); 
        setPattern(0);
        this.startAnimationLoop();
    }

    @SuppressWarnings("CallToPrintStackTrace")
    public void setPattern(int patternIndex) {
        if (patternIndex < 0 || patternIndex >= gifPaths.length) {
            return;
        }
        try {
            List<BufferedImage> newFrames = loadGifFrames(gifPaths[patternIndex]);
            
            synchronized (this.frames) {
                this.frames.clear();
                this.frames.addAll(newFrames);
                this.currentFrameIndex = 0;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("ConvertToTryWithResources")
    private List<BufferedImage> loadGifFrames(String path) throws IOException {
        List<BufferedImage> loadedFrames = new ArrayList<>();
        ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();

        File gifFile = new File(path);
        if (!gifFile.exists()) {
            throw new IOException("File not found: " + gifFile.getAbsolutePath());
        }

        ImageInputStream stream = ImageIO.createImageInputStream(gifFile);
        reader.setInput(stream);

        int numFrames = reader.getNumImages(true);
        if (numFrames == 0) {
            stream.close();
            throw new IOException("GIF contains no frames.");
        }
        
        int width = reader.getWidth(0);
        int height = reader.getHeight(0);
        BufferedImage masterCanvas = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D masterGraphics = masterCanvas.createGraphics();
        masterGraphics.setBackground(new Color(0, 0, 0, 0));
        masterGraphics.clearRect(0, 0, width, height);
        masterGraphics.dispose();

        for (int i = 0; i < numFrames; i++) {
            GifFrame gifFrame = readNextGifFrame(reader, i);
            BufferedImage previousCanvas = copyImage(masterCanvas);

            Graphics2D currentCanvasGraphics = masterCanvas.createGraphics();
            currentCanvasGraphics.drawImage(gifFrame.image(), gifFrame.x(), gifFrame.y(), null);
            currentCanvasGraphics.dispose();

            loadedFrames.add(copyImage(masterCanvas));

            if ("restoreToPrevious".equals(gifFrame.disposal())) {
                masterCanvas = previousCanvas;
            } else if ("restoreToBackgroundColor".equals(gifFrame.disposal())) {
                Graphics2D g = masterCanvas.createGraphics();
                g.setComposite(AlphaComposite.Clear);
                g.fillRect(gifFrame.x(), gifFrame.y(), gifFrame.image().getWidth(), gifFrame.image().getHeight());
                g.dispose();
            }
        }
        stream.close();
        return loadedFrames;
    }

    private GifFrame readNextGifFrame(ImageReader reader, int frameIndex) throws IOException {
        BufferedImage image = reader.read(frameIndex);
        IIOMetadata metadata = reader.getImageMetadata(frameIndex);
        IIOMetadataNode root = (IIOMetadataNode) metadata.getAsTree(metadata.getNativeMetadataFormatName());

        IIOMetadataNode imageDescriptor = (IIOMetadataNode) root.getElementsByTagName("ImageDescriptor").item(0);
        int x = Integer.parseInt(imageDescriptor.getAttribute("imageLeftPosition"));
        int y = Integer.parseInt(imageDescriptor.getAttribute("imageTopPosition"));
        
        String disposalMethod = "none";
        IIOMetadataNode graphicControl = (IIOMetadataNode) root.getElementsByTagName("GraphicControlExtension").item(0);
        if (graphicControl != null) {
            disposalMethod = graphicControl.getAttribute("disposalMethod");
        }

        return new GifFrame(image, x, y, disposalMethod);
    }

    private BufferedImage copyImage(BufferedImage source) {
        BufferedImage copy = new BufferedImage(source.getWidth(), source.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = copy.createGraphics();
        g.drawImage(source, 0, 0, null);
        g.dispose();
        return copy;
    }

    public void startAnimationLoop() {
        if (animationThread == null) {
            this.isRunning = true;
            this.animationThread = new Thread(this);
            this.animationThread.start();
        }
    }

    @Override
    public void run() {
        while (this.isRunning) {
            synchronized (this.frames) {
                if (!this.frames.isEmpty()) {
                    this.currentFrameIndex = (this.currentFrameIndex + 1) % this.frames.size();
                }
            }
            this.repaint();
            try {
                Thread.sleep(this.delay);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        synchronized (this.frames) {
            if (this.frames != null && !this.frames.isEmpty()) {
                Image currentFrame = this.frames.get(this.currentFrameIndex);
                g2.drawImage(currentFrame, 0, 0, this.getWidth(), this.getHeight(), null);
            } else {
                g2.setColor(Color.RED);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.drawString("Error: Could not load GIF frames.", 20, 20);
            }
        }
        g2.dispose();
    }

    public void setSpeed(int newDelay) {
        this.delay = Math.max(1, newDelay);
    }

    public int getDelay() {
        return this.delay;
    }
}