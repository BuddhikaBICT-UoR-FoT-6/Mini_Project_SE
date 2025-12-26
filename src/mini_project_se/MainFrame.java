/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mini_project_se;

 
import java.sql.Blob;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.util.Set;
import javax.swing.RowFilter;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;



 //* @author ACER
public class MainFrame extends javax.swing.JFrame {

    /**
     * Creates new form MainFrame
     */
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    
    String path2;
    
    String uname;
    
    //Login_page lp = new Login_page();
 

    public MainFrame() {
        initComponents();
        date(); //method call for date
        Time(); //method call for time
        
        
        conn = MyConnection.getConnection();
        initInventoryTabs();
        loadDashboardCounts();
        notice();
        attendance();
        setShape(new RoundRectangle2D.Double(0,0, getWidth(), getHeight(), 20, 20));
    }
    
    public MainFrame(String name, String uname){
        initComponents();
        setShape(new RoundRectangle2D.Double(0,0, getWidth(), getHeight(), 20, 20));
        date(); //method call for date
        Time(); //method call for time
        conn = MyConnection.getConnection();
        initInventoryTabs();
        loadDashboardCounts();
        notice();
        this.uname = uname;
        setStuDetails(uname);
        uname = name;
        name_label.setText("Welcome "+ name);
        setProfilePicture(); //method call for set dashboard profile 
        attendance();  //method call for attendance
        finalMarks(); //method call for final marks table
        getSGPA(); //method call for get SGPA 
        medical();
        getcourseDetails();
        loadComboBox();
    }
    
    public MainFrame(String name){
        initComponents();
        date(); //method call for date
        Time(); //method call for time
        conn = MyConnection.getConnection();
        initInventoryTabs();
        loadDashboardCounts();
        notice();
        setShape(new RoundRectangle2D.Double(0,0, getWidth(), getHeight(), 20, 20));
        uname = name;
        setStuDetails(name);
        name_label.setText("Welcome "+ " Mr. " + " " + name);
        loadComboBox();
    }

    private void initInventoryTabs() {
        // Products
        Tab2.removeAll();
        Tab2.setLayout(new BorderLayout());
        Tab2.add(new DbTablePanel("Products", "SELECT * FROM products"), BorderLayout.CENTER);

        // Users (hide password)
        Tab3.removeAll();
        Tab3.setLayout(new BorderLayout());
        Tab3.add(new DbTablePanel("Users", "SELECT * FROM users", Set.of("password")), BorderLayout.CENTER);

        // Customers
        Tab4.removeAll();
        Tab4.setLayout(new BorderLayout());
        Tab4.add(new DbTablePanel("Customers", "SELECT * FROM customers"), BorderLayout.CENTER);

        // Suppliers
        Tab5.removeAll();
        Tab5.setLayout(new BorderLayout());
        Tab5.add(new DbTablePanel("Suppliers", "SELECT * FROM suppliers"), BorderLayout.CENTER);

        // Sales
        Tab6.removeAll();
        Tab6.setLayout(new BorderLayout());
        Tab6.add(new DbTablePanel("Sales", "SELECT * FROM salesinfo"), BorderLayout.CENTER);

        // Purchase
        Tab7.removeAll();
        Tab7.setLayout(new BorderLayout());
        Tab7.add(new DbTablePanel("Purchase", "SELECT * FROM purchaseinfo"), BorderLayout.CENTER);

        // Reports (in-dashboard)
        Tab8.removeAll();
        Tab8.setLayout(new BorderLayout());
        Tab8.add(new ReportsPanel(), BorderLayout.CENTER);

        Tab2.revalidate();
        Tab3.revalidate();
        Tab4.revalidate();
        Tab5.revalidate();
        Tab6.revalidate();
        Tab7.revalidate();
        Tab8.revalidate();
    }

    private void loadDashboardCounts() {
        if (conn == null) {
            return;
        }
        try {
            jLabel1.setText(String.valueOf(count("users")));
            jLabel5.setText(String.valueOf(count("suppliers")));
            jLabel7.setText(String.valueOf(count("customers")));
        } catch (Exception ignored) {
            // Keep dashboard usable even if counts fail.
        }
    }

    private int count(String table) throws SQLException {
        String sql = "SELECT COUNT(*) AS c FROM " + table;
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rsLocal = pst.executeQuery()) {
            return rsLocal.next() ? rsLocal.getInt("c") : 0;
        }
    }
    
    //my profile data set
    public void setStuDetails(String username){
        // NOTE: The current .form does not declare the profile widgets this method expects
        // (e.g., profilePic/name1/etc). Keep as a no-op so the project compiles standalone.
    }
    
    
    
    //set Date
    public void date(){
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy");
        
        String date = sdf.format(d);
        Date_label.setText("Today is " + date);
    }
    
    //Set Time
    Timer t;
    SimpleDateFormat st;
        
    public void Time(){
        
        
        t = new Timer(0, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                
                Date dt = new Date();
                st =new SimpleDateFormat("hh:mm:ss a");
                
                String time = st.format(dt);
                Time_label.setText(time);
            }
        });
        t.start();
    }
    
    //method for notice table
    public void notice(){
        // NOTE: The current .form does not declare notice_table.
    }
    
    //method for attendance table
    public void attendance(){
        // NOTE: The current .form does not declare attendance_table.
    }
    
    //method for final marks table
     public void finalMarks(){
        // NOTE: The current .form does not declare final_result_table.
    }
    
    public void getSGPA(){
        // NOTE: The current .form does not declare sgpa_label/cgpa_label.
    }
    
    //method for get medical details
      public void medical(){
        // NOTE: The current .form does not declare medical_table.
    }
    
    public void getcourseDetails(){
        // NOTE: The current .form does not declare course_table.
    }
    
    public void loadComboBox(){
        // NOTE: The current .form does not declare materialCombo_box.

    }
      
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    
    //mehods for menu panl click color
    private void onclick(JPanel panel){
        panel.setBackground(new Color(0,51,255));
    }
    
    private void onLeaveclick(JPanel panel){
        panel.setBackground(new Color(255,0,0));
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainPanel = new javax.swing.JPanel();
        Center_panel = new javax.swing.JPanel();
        Tab1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        name_label = new javax.swing.JLabel();
        Date_label = new javax.swing.JLabel();
        Time_label = new javax.swing.JLabel();
        imageAvatar1 = new mini_project_se.ImageAvatar();
        Tab2 = new javax.swing.JPanel();
        Tab3 = new javax.swing.JPanel();
        Tab4 = new javax.swing.JPanel();
        Tab5 = new javax.swing.JPanel();
        Tab6 = new javax.swing.JPanel();
        Tab7 = new javax.swing.JPanel();
        Tab8 = new javax.swing.JPanel();
        Tab9 = new javax.swing.JPanel();
        Menu_panel = new javax.swing.JPanel();
        LogOut_panel = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btn1 = new javax.swing.JPanel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        btn2 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        btn3 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        btn4 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        btn5 = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        btn6 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        btn7 = new javax.swing.JPanel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        btn8 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        Header_panel = new javax.swing.JPanel();
        SMS_Label = new javax.swing.JLabel();
        maximize_btn2 = new javax.swing.JLabel();
        minimize_btn1 = new javax.swing.JLabel();
        close_btn3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        MainPanel.setBackground(new java.awt.Color(255, 255, 255));

        Center_panel.setLayout(new java.awt.CardLayout());

        Tab1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(0, 0, 102));
        jPanel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel3MouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Employees");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("No");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addContainerGap(85, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));
        jPanel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Sales");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/sales1.png"))); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel12)
                .addContainerGap(18, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(63, 63, 63))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addContainerGap())
        );

        jPanel6.setBackground(new java.awt.Color(0, 102, 0));
        jPanel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Suppliers");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("No");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(95, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(15, 15, 15)
                .addComponent(jLabel5)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 0, 0));
        jPanel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel5MouseClicked(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Customers");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("No");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(85, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(15, 15, 15)
                .addComponent(jLabel7)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 153, 0));
        jPanel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel8MouseClicked(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Purchase");

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/purchase1.png"))); // NOI18N

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel14))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(jLabel13)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel13)
                .addContainerGap())
        );

        jPanel9.setBackground(new java.awt.Color(153, 153, 255));
        jPanel9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel9MouseClicked(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Reports");

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/result_manage.png"))); // NOI18N

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel16))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jLabel15)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(133, 149, 203));

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        jLabel11.setText("Dashboard /");

        jLabel32.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("Log Out");
        jLabel32.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel32.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel32MouseClicked(evt);
            }
        });

        name_label.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_label.setText("Welcome, Name");

        Date_label.setBackground(new java.awt.Color(204, 204, 204));
        Date_label.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Date_label.setForeground(new java.awt.Color(255, 255, 255));
        Date_label.setText("Date");

        Time_label.setBackground(new java.awt.Color(102, 102, 102));
        Time_label.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Time_label.setForeground(new java.awt.Color(255, 255, 255));
        Time_label.setText("Time");

        imageAvatar1.setBorderColor(new java.awt.Color(255, 255, 255));
        imageAvatar1.setBorderSize(0);
        imageAvatar1.setImage(new javax.swing.ImageIcon(getClass().getResource("/Images/default_profile_icon.png"))); // NOI18N

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(imageAvatar1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Date_label, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Time_label, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(name_label, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel32)))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel32)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(name_label, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Date_label)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Time_label)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(imageAvatar1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())))))
        );

        javax.swing.GroupLayout Tab1Layout = new javax.swing.GroupLayout(Tab1);
        Tab1.setLayout(Tab1Layout);
        Tab1Layout.setHorizontalGroup(
            Tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Tab1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(Tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(Tab1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Tab1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(19, Short.MAX_VALUE))
            .addGroup(Tab1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        Tab1Layout.setVerticalGroup(
            Tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Tab1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(Tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(Tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53))
        );

        Center_panel.add(Tab1, "card2");

        Tab2.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab2Layout = new javax.swing.GroupLayout(Tab2);
        Tab2.setLayout(Tab2Layout);
        Tab2Layout.setHorizontalGroup(
            Tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab2Layout.setVerticalGroup(
            Tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab2, "card3");

        Tab3.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab3Layout = new javax.swing.GroupLayout(Tab3);
        Tab3.setLayout(Tab3Layout);
        Tab3Layout.setHorizontalGroup(
            Tab3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab3Layout.setVerticalGroup(
            Tab3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab3, "card4");

        Tab4.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab4Layout = new javax.swing.GroupLayout(Tab4);
        Tab4.setLayout(Tab4Layout);
        Tab4Layout.setHorizontalGroup(
            Tab4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab4Layout.setVerticalGroup(
            Tab4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab4, "card5");

        Tab5.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab5Layout = new javax.swing.GroupLayout(Tab5);
        Tab5.setLayout(Tab5Layout);
        Tab5Layout.setHorizontalGroup(
            Tab5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab5Layout.setVerticalGroup(
            Tab5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab5, "card6");

        Tab6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab6Layout = new javax.swing.GroupLayout(Tab6);
        Tab6.setLayout(Tab6Layout);
        Tab6Layout.setHorizontalGroup(
            Tab6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab6Layout.setVerticalGroup(
            Tab6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab6, "card7");

        Tab7.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab7Layout = new javax.swing.GroupLayout(Tab7);
        Tab7.setLayout(Tab7Layout);
        Tab7Layout.setHorizontalGroup(
            Tab7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab7Layout.setVerticalGroup(
            Tab7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab7, "card8");

        Tab8.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab8Layout = new javax.swing.GroupLayout(Tab8);
        Tab8.setLayout(Tab8Layout);
        Tab8Layout.setHorizontalGroup(
            Tab8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab8Layout.setVerticalGroup(
            Tab8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab8, "card9");

        Tab9.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Tab9Layout = new javax.swing.GroupLayout(Tab9);
        Tab9.setLayout(Tab9Layout);
        Tab9Layout.setHorizontalGroup(
            Tab9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 564, Short.MAX_VALUE)
        );
        Tab9Layout.setVerticalGroup(
            Tab9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        Center_panel.add(Tab9, "card10");

        Menu_panel.setBackground(new java.awt.Color(0, 0, 0));
        Menu_panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LogOut_panel.setBackground(new java.awt.Color(0, 0, 0));
        LogOut_panel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LogOut_panel.setMinimumSize(new java.awt.Dimension(163, 41));
        LogOut_panel.setPreferredSize(new java.awt.Dimension(169, 40));
        LogOut_panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LogOut_panelMouseClicked(evt);
            }
        });
        LogOut_panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/logout_icon.png"))); // NOI18N
        jLabel3.setText("Log Out");
        jLabel3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        LogOut_panel.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 0, -1, -1));

        Menu_panel.add(LogOut_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 190, -1));

        btn1.setBackground(new java.awt.Color(0, 0, 0));
        btn1.setMinimumSize(new java.awt.Dimension(163, 41));
        btn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn1MouseEntered(evt);
            }
        });
        btn1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel42.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("Dashboard");
        btn1.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Dashboard.png"))); // NOI18N
        jLabel43.setText("jLabel10");
        btn1.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 190, -1));

        btn2.setBackground(new java.awt.Color(0, 0, 0));
        btn2.setMinimumSize(new java.awt.Dimension(163, 41));
        btn2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn2MouseEntered(evt);
            }
        });
        btn2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel31.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("Products");
        btn2.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/products_icon.png"))); // NOI18N
        jLabel33.setText("jLabel10");
        btn2.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 190, -1));

        btn3.setBackground(new java.awt.Color(0, 0, 0));
        btn3.setMinimumSize(new java.awt.Dimension(163, 41));
        btn3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn3MouseEntered(evt);
            }
        });
        btn3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel40.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setText("Users");
        btn3.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel41.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/user1.png"))); // NOI18N
        jLabel41.setText("jLabel10");
        btn3.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 190, -1));

        btn4.setBackground(new java.awt.Color(0, 0, 0));
        btn4.setMinimumSize(new java.awt.Dimension(163, 41));
        btn4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn4MouseEntered(evt);
            }
        });
        btn4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel36.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("Customers");
        btn4.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/customer.png"))); // NOI18N
        jLabel37.setText("jLabel10");
        btn4.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 190, -1));

        btn5.setBackground(new java.awt.Color(0, 0, 0));
        btn5.setMinimumSize(new java.awt.Dimension(163, 41));
        btn5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn5MouseEntered(evt);
            }
        });
        btn5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel38.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setText("Suppliers");
        btn5.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/supplier.png"))); // NOI18N
        jLabel39.setText("jLabel10");
        btn5.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 190, -1));

        btn6.setBackground(new java.awt.Color(0, 0, 0));
        btn6.setMinimumSize(new java.awt.Dimension(163, 41));
        btn6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn6MouseEntered(evt);
            }
        });
        btn6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Sales");
        btn6.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/sales.png"))); // NOI18N
        jLabel24.setText("jLabel10");
        btn6.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 190, -1));

        btn7.setBackground(new java.awt.Color(0, 0, 0));
        btn7.setMinimumSize(new java.awt.Dimension(163, 41));
        btn7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn7MouseEntered(evt);
            }
        });
        btn7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel44.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("Purchase");
        btn7.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/purchase.png"))); // NOI18N
        jLabel45.setText("jLabel10");
        btn7.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 190, -1));

        btn8.setBackground(new java.awt.Color(0, 0, 0));
        btn8.setMinimumSize(new java.awt.Dimension(163, 41));
        btn8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn8MouseEntered(evt);
            }
        });
        btn8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel34.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("Reports");
        btn8.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(67, 10, -1, -1));

        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/report.png"))); // NOI18N
        jLabel35.setText("jLabel10");
        btn8.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 6, 28, 28));

        Menu_panel.add(btn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 190, -1));

        Header_panel.setBackground(new java.awt.Color(51, 51, 51));
        Header_panel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        SMS_Label.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SMS_Label.setForeground(new java.awt.Color(0, 51, 255));
        SMS_Label.setText("SMS");
        Header_panel.add(SMS_Label, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 7, -1, -1));

        maximize_btn2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/maximize_icon.png"))); // NOI18N
        maximize_btn2.setText(" ");
        maximize_btn2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Header_panel.add(maximize_btn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 0, -1, -1));

        minimize_btn1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/minimize_icon.png"))); // NOI18N
        minimize_btn1.setText(" ");
        minimize_btn1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Header_panel.add(minimize_btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 0, -1, -1));

        close_btn3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/close_icon.png"))); // NOI18N
        close_btn3.setText(" ");
        close_btn3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        Header_panel.add(close_btn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 0, -1, -1));

        javax.swing.GroupLayout MainPanelLayout = new javax.swing.GroupLayout(MainPanel);
        MainPanel.setLayout(MainPanelLayout);
        MainPanelLayout.setHorizontalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(Header_panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(MainPanelLayout.createSequentialGroup()
                .addComponent(Menu_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(Center_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 564, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        MainPanelLayout.setVerticalGroup(
            MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainPanelLayout.createSequentialGroup()
                .addComponent(Header_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(MainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Center_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(Menu_panel, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(MainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btn6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn6MouseClicked
        // TODO add your handling code here:
        onclick(btn6);
        onLeaveclick(btn2);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn1);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(true);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
         Tab9.setVisible(false);
    }//GEN-LAST:event_btn6MouseClicked

    private void btn6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MouseEntered

    private void btn2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn2MouseClicked
        // TODO add your handling code here:
        onclick(btn2);
        onLeaveclick(btn1);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        //Switching panels
        
        Tab1.setVisible(false);
        Tab2.setVisible(true);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn2MouseClicked

    private void btn2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MouseEntered

    private void btn8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn8MouseClicked
        // TODO add your handling code here:
        onclick(btn8);
        onLeaveclick(btn1);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn2);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(true);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn8MouseClicked

    private void btn8MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn8MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MouseEntered

    private void btn4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn4MouseClicked
        // TODO add your handling code here:
        onclick(btn4);
        onLeaveclick(btn2);
        onLeaveclick(btn3);
        onLeaveclick(btn1);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(true); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn4MouseClicked

    private void btn4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MouseEntered

    private void btn5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn5MouseClicked
        // TODO add your handling code here:
        onclick(btn5);
        onLeaveclick(btn2);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn1);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(true);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn5MouseClicked

    private void btn5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MouseEntered

    private void btn3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn3MouseClicked
        // TODO add your handling code here:
        onclick(btn3);
        onLeaveclick(btn1);
        onLeaveclick(btn2);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(true);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn3MouseClicked

    private void btn3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MouseEntered

    private void btn1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn1MouseClicked
        // TODO add your handling code here:
         onclick(btn1);
        onLeaveclick(btn2);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn7);
        onLeaveclick(btn8);
        
        Tab1.setVisible(true);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_btn1MouseClicked

    private void btn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn1MouseEntered

    private void btn7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn7MouseClicked
        // TODO add your handling code here:
        onclick(btn7);
        onLeaveclick(btn2);
        onLeaveclick(btn3);
        onLeaveclick(btn4);
        onLeaveclick(btn5);
        onLeaveclick(btn6);
        onLeaveclick(btn1);
        onLeaveclick(btn8);
        
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(true);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
       
        // attendance(); // disabled: attendance_table is not declared in current .form
        
    }//GEN-LAST:event_btn7MouseClicked

    private void btn7MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn7MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MouseEntered

    private void LogOut_panelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LogOut_panelMouseClicked
        // TODO add your handling code here:
        Login_page lp = new Login_page();
        lp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_LogOut_panelMouseClicked

    private void jLabel32MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel32MouseClicked
        // TODO add your handling code here:
        Login_page lp = new Login_page();
        lp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel32MouseClicked

    private void jPanel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(true);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel3MouseClicked

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(true);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel6MouseClicked

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(true); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel5MouseClicked

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(true);
        Tab7.setVisible(false);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel4MouseClicked

    private void jPanel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel8MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(true);
        Tab8.setVisible(false);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel8MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        // TODO add your handling code here:
        Tab1.setVisible(false);
        Tab2.setVisible(false);
        Tab3.setVisible(false);
        Tab4.setVisible(false); 
        Tab5.setVisible(false);
        Tab6.setVisible(false);
        Tab7.setVisible(false);
        Tab8.setVisible(true);
        Tab9.setVisible(false);
    }//GEN-LAST:event_jPanel9MouseClicked

    
    
    private void uploadFile(File file){
        try {
                    FileInputStream fis = new FileInputStream(file);
                     
                    ps = conn.prepareStatement("INSERT INTO course_materials (course_code, material_name,material) VALUES (?, ?, ?)");
                    ps.setString(1, "ICT01");
                    ps.setString(2, "Course module description ICT01");
                    ps.setBinaryStream(3, fis, (int) file.length());
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(this, "PDF file uploaded successfully.");

                    
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error uploading PDF file to database: " + ex.getMessage());
                }
    }
    
    
    // Method to retrieve and set profile picture to the JPanel in dashboard
private void setProfilePicture() {
    // NOTE: The current .form does not declare dboard_profile_pic/profilePic.
}

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Center_panel;
    private javax.swing.JLabel Date_label;
    private javax.swing.JPanel Header_panel;
    private javax.swing.JPanel LogOut_panel;
    private javax.swing.JPanel MainPanel;
    private javax.swing.JPanel Menu_panel;
    private javax.swing.JLabel SMS_Label;
    private javax.swing.JPanel Tab1;
    private javax.swing.JPanel Tab2;
    private javax.swing.JPanel Tab3;
    private javax.swing.JPanel Tab4;
    private javax.swing.JPanel Tab5;
    private javax.swing.JPanel Tab6;
    private javax.swing.JPanel Tab7;
    private javax.swing.JPanel Tab8;
    private javax.swing.JPanel Tab9;
    private javax.swing.JLabel Time_label;
    private javax.swing.JPanel btn1;
    private javax.swing.JPanel btn2;
    private javax.swing.JPanel btn3;
    private javax.swing.JPanel btn4;
    private javax.swing.JPanel btn5;
    private javax.swing.JPanel btn6;
    private javax.swing.JPanel btn7;
    private javax.swing.JPanel btn8;
    private javax.swing.JLabel close_btn3;
    private mini_project_se.ImageAvatar imageAvatar1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel maximize_btn2;
    private javax.swing.JLabel minimize_btn1;
    private javax.swing.JLabel name_label;
    // End of variables declaration//GEN-END:variables

}
