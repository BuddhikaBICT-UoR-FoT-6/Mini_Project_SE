/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mini_project_se;

import javax.swing.SwingUtilities;

/**
 *
 * @author ACER
 */
public class Mini_Project_SE {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Login_page().setVisible(true);
        });
    }
    
}
