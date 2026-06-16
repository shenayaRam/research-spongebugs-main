Make non-static "image" transient or serializable. (CODE_SMELL, critical)
<end issue>

The `PanelOne` class is making `this.image` transient and serializable to resolve the code smell. It's not necessary for a simple static variable like this.


public class PanelTwo extends JPanel {

    private BufferedImage bi;

    // Make non-static "bi" transient or serializable. (CODE_SMELL, critical)
    public BufferedImage bi;

    public PanelTwo() {
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bi = new BufferedImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bi, 25, 25, 225, 225, 50, 50, 175, 175, this);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(250, 250);
    }
}