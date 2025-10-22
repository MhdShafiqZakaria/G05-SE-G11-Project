/**LearningModule.java
 * class for display infographic  for Cyberbully Awareness App.
 * @author MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529*/
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
import javax.swing.*;
import java.util.ArrayList;


public class LearningModule extends LearningUI implements Page
{
    private int currentPage = 0;
    ArrayList<String> text = new ArrayList<>();
    ArrayList<String> descriptions = new ArrayList<String>();
    ArrayList<ImageIcon> images = new ArrayList<>();

    /* Constructor for the main logic,getting the images from files, displaying pages onto the screen */
    public LearningModule()
    {
        super();

        //titles for each images
        text.add("Types of Online Harassment");
        text.add("The Rise of Social Cyberbullying");
        text.add("Is Your Child Affected by Cyberbullying?");
        text.add("Cyberbullying: Report or Hype?");
        text.add("Cyberbullying Statistics and Demographics");
        text.add("How Bullies Have Moved from Playground to Web");
        text.add("The Truth About Cyberbullying");
        text.add("Cyberbullying  Awareness Prevention");
        text.add("Cyberbullying Effects in 2021");
        text.add("Cyberbullying Never Rests");



        //For Loop to display each images and its title
        for(int i = 1; i <=10; i++ )
        {
            // try and catch statement in case images are not found
            try
            {
                ImageIcon oriIcon = new ImageIcon("resources/info" + i + ".png");
                if(oriIcon.getIconWidth() > 0)
                {
                    images.add(oriIcon);
                }
                else
                {
                    images.add(new ImageIcon());
                }

            } catch (Exception e)
            {
                images.add(new ImageIcon());
            }
        }

        // Descriptions
        descriptions.add("Explains 7 types of online harassment like cyberstalking and trolling, and what to do about them.");
        descriptions.add("Shows how common cyberbullying is, how teens react, and why they often don't report it.");
        descriptions.add("Highlights the serious impact of cyberbullying on youth, including links to self-harm, and explains different types and warning signs.");
        descriptions.add("Defines cyberbullying, provides statistics on who is affected, and lists its emotional consequences.");
        descriptions.add("Details cyberbullying rates among teens by gender and race, and its connection to suicide attempts and seeking help.");
        descriptions.add("Illustrates teens' online habits and widespread cyberbullying, showing its impact on school.");
        descriptions.add("Reveals key facts about cyberbullying, like how easily it happens online and how rarely kids tell their parents.");
        descriptions.add("Presents cyberbullying statistics, its negative effects on victims, and tips for parents to help.");
        descriptions.add("Shows 2021 data on cyberbullying and its effects, such as increased anxiety and depression in kids.");
        descriptions.add("An article discussing how cyberbullying can happen all year round, not just during school.");



        // Action listener for navigation buttons
        prevBtn.addActionListener(e -> showPage(currentPage - 1));
        nextBtn.addActionListener(e -> showPage(currentPage + 1));

        showPage(0);

    }

    /* Methods to show the images, scaling the images as needed,implement JScrollPane for image scrolling*/
    public void showPage(int j) {
        if (j >= 0 && j < text.size()) {
            currentPage = j;

            // Update text: combine title and description
            String title = text.get(currentPage);
            String description =  descriptions.get(currentPage);
            textLabel.setText("<html><h2>" + title + "</h2><p>" + description + "</p></html>");

// Update image
            ImageIcon image = images.get(currentPage);
            if (image != null) {
                imageLabel.setIcon(image);
            }

            // Reset scroll position when changing pages
            SwingUtilities.invokeLater(() -> {
                JScrollPane sp = (JScrollPane) SwingUtilities.getAncestorOfClass(JScrollPane.class,imageLabel);
                if (sp !=null){
                    sp.getVerticalScrollBar().setValue(0);
                    sp.getHorizontalScrollBar().setValue(0);
                }
            });

            // Update button states
            prevBtn.setEnabled(currentPage > 0);
            nextBtn.setEnabled(currentPage < text.size() - 1);
        }
    }


    @Override
    public void displayPage()
    {
        showPage(currentPage);
    }
}







