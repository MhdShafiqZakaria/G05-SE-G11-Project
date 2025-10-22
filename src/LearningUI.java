/**LearningUI.java
 * GUI implementation for Learning Module.
 * @author MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529*/
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import java.awt.*;
import javax.swing.*;
public class LearningUI
{
    public JFrame frame;
    public JPanel centerPanel, btnPanel;
    public JLabel textLabel, imageLabel;
    public JButton nextBtn, prevBtn;

    public LearningUI()
    {
        //set up frames to fit in smartphone pixels dimension
        frame = new JFrame("Education Content");
        frame.setSize(360, 740);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(true);
        frame.setLayout(new BorderLayout());

        //Set up the area for image and the title position within the frame
        textLabel = new JLabel();
        imageLabel =new JLabel();
        textLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //adding the JLabel into the panel
        centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(textLabel, BorderLayout.NORTH);
        centerPanel.add(imageLabel, BorderLayout.CENTER);

        // set up scrollable pages in case the images are too large
        JScrollPane sp = new JScrollPane(centerPanel,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        // Configure the scroll speed
        sp.getVerticalScrollBar().setUnitIncrement(16);
        sp.getHorizontalScrollBar().setUnitIncrement(16);

        // Smooth scrolling
        sp.getVerticalScrollBar().setBlockIncrement(50);
        sp.getHorizontalScrollBar().setBlockIncrement(50);

        //Button declaration
        prevBtn = new JButton("Previous");
        prevBtn.setFocusable(false);
        prevBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        prevBtn.setBackground(Color.white);
        nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        nextBtn.setBackground(Color.white);
        nextBtn.setFocusable(false);

        //buttons for navigation
        btnPanel = new JPanel(new FlowLayout());
        btnPanel.add(prevBtn);
        btnPanel.add(nextBtn);


        btnPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        //adding both the button and scroll pane into the frame
        frame.add(sp,BorderLayout.CENTER);
        frame.add(btnPanel,BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}