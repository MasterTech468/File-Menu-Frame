
package MenuFrameGUIClass;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

public class MenuFrameGUI extends JFrame{
    private JMenuBar MenuBar;
    private JMenu FileMenu;
    private JMenuItem NewProjectItem;
    private JMenuItem NewFileItem;
    private JMenuItem OpenProjectItem;
    private JMenuItem OpenRecentProjectItem;
    private JMenuItem CloseAllProjectItem;
    
    private JMenu EditMenu;
    
    private JMenu ViewMenu;
    
    private JPanel TextPnl;
    private JLabel TextLbl;
    
    
    public MenuFrameGUI(){
        setTitle("Menu Frame");
        setSize(500,550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        TextPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        TextLbl = new JLabel("Hello There ");
        TextLbl.setForeground(Color.PINK);
        TextLbl.setFont(new Font(Font.SANS_SERIF,Font.ITALIC+Font.BOLD,35));
        TextPnl.add(TextLbl);
        
        MenuBar = new JMenuBar();
        FileMenu = new JMenu("File");
       
        NewProjectItem = new JMenuItem("New Project...");
        NewFileItem = new JMenuItem("New File...");
        OpenProjectItem = new JMenuItem("Open Project...");
        OpenRecentProjectItem = new JMenuItem("Open Recent Projects");
        CloseAllProjectItem = new JMenuItem("Close All Project");
        
        FileMenu.add(NewProjectItem);
        FileMenu.add(NewFileItem);
        FileMenu.addSeparator();
        FileMenu.add(OpenProjectItem);
        FileMenu.add(OpenRecentProjectItem);
        FileMenu.add(CloseAllProjectItem);
        
        EditMenu = new JMenu("Edit ");
        
        ViewMenu = new JMenu("View ");
        
        MenuBar.add(FileMenu);
        MenuBar.add(EditMenu);
        MenuBar.add(ViewMenu);
        
        TextPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        TextLbl = new JLabel("Hello There ");
        TextLbl.setForeground(Color.PINK);
        TextLbl.setFont(new Font(Font.SANS_SERIF,Font.ITALIC+Font.BOLD,35));
        TextPnl.add(TextLbl);
        
        setJMenuBar(MenuBar);
        add(TextPnl);
        setVisible(true);
    }
}
