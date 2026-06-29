/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pendataan_nilai;
import model.Student;
import model.KRS;
import model.Lecturer;
import model.Course;
import DAO.studentDAO;   
import DAO.courseDAO;     
import DAO.lectureDAO;
import controler.krsController;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author user
 */

public class Pendataan_new extends javax.swing.JFrame {
    private int halamanSekarang = 1;
    private final int dataPerHalaman = 5; 
    private int totalData = 0;
    private krsController kController = new krsController();
    private String keywordSekarang = "";
    
    
    ArrayList<Student> daftarMhs = new ArrayList<>();
    ArrayList<Course> daftarMK = new ArrayList<>();
    ArrayList<Lecturer> daftarDosen = new ArrayList<>();
    final String[] ArraySemester={"1", "2", "3", "4", "5", "6", "7", "8"};
    
   
    DefaultComboBoxModel<String> comboModelMhs = new DefaultComboBoxModel<>();
    DefaultComboBoxModel<String> comboModelCourse = new DefaultComboBoxModel<>();
    DefaultComboBoxModel<String> comboModelDosen = new DefaultComboBoxModel<>();
    
    Student selecttedStudent;
    Course selecttedCourse;
    Lecturer selectedLecturer;
    KRS krs;
    
    
    private studentDAO sDAO = new studentDAO();
    private courseDAO cDAO = new courseDAO();
    private lectureDAO lDAO = new lectureDAO();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Pendataan_new.class.getName());

    /**
     * Creates new form Pendataan_new
     */
    public Pendataan_new() {
        initComponents();
        initComboBox();
        loadDataKeTabel();
        
        listSMT.setModel(new javax.swing.DefaultComboBoxModel<>(ArraySemester));
    }
    public void setKRS() {
        
        if (selecttedCourse == null || selecttedStudent == null || selectedLecturer == null) {
            return;
        }
        try {
            String nim = selecttedStudent.getNim();
            String courseCode = selecttedCourse.getCode();
            int snilaiSikap = Integer.parseInt(nilaiSikap.getText().trim());
            int snilaiUTS = Integer.parseInt(nilaiUTS.getText().trim());
            int snilaiUAS = Integer.parseInt(nilaiUAS.getText().trim());
            
            double rataRata = (snilaiSikap + snilaiUTS + snilaiUAS) / 3.0;
            
            String grade;
            if(rataRata >= 85)       grade = "A";
            else if(rataRata >= 75)  grade = "B";
            else if(rataRata >= 60)  grade = "C";
            else                     grade = "D";
            
            String lecturerName = selectedLecturer.getName();

            this.krs = new KRS(nim, courseCode, snilaiSikap, snilaiUTS, snilaiUAS, rataRata, grade, lecturerName);
            
        } catch (NumberFormatException e) {
        }
    }
    private void initComboBox() {
        try {
            
            daftarDosen = (ArrayList<Lecturer>) lDAO.getLecturer(); 
            comboModelDosen.removeAllElements();
            for (Lecturer d : daftarDosen) {
                comboModelDosen.addElement(d.getName()); 
            }
            listDosen.setModel(comboModelDosen);
            daftarMK = (ArrayList<Course>) cDAO.getCourse(); 
            comboModelCourse.removeAllElements();
            for (Course c : daftarMK) {
                comboModelCourse.addElement(c.getCourseName()); 
            }
            listMatkul.setModel(comboModelCourse);
            daftarMhs = (ArrayList<Student>) sDAO.getStudent(); 
            comboModelMhs.removeAllElements();
            for (Student s : daftarMhs) {
                comboModelMhs.addElement(s.getName()); 
            }
            listMurid.setModel(comboModelMhs);

            if (!daftarMhs.isEmpty()) selecttedStudent = daftarMhs.get(0);
            if (!daftarMK.isEmpty()) selecttedCourse = daftarMK.get(0);
            if (!daftarDosen.isEmpty()) selectedLecturer = daftarDosen.get(0);

        } catch (Exception e) {
        
    }
    }
    private void loadDataKeTabel() {
  
        totalData = kController.getTotalKRSCount(); 
        
        List<KRS> daftarKrs = kController.getKRSPaged(halamanSekarang, dataPerHalaman);
        
        if (keywordSekarang.isEmpty()) {
            totalData = kController.getTotalKRSCount(); 
            daftarKrs = kController.getKRSPaged(halamanSekarang, dataPerHalaman);
        } else {
            totalData = kController.getTotalSearchCount(keywordSekarang);
            daftarKrs = kController.searchKRSPaged(keywordSekarang, halamanSekarang, dataPerHalaman);
        }
        
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel(); 
        model.setRowCount(0); 
        
        for (KRS k : daftarKrs) {
            String namaMahasiswa = "-";
            String namaMatkul = "-";
            String sksMatkul = "-";
            
            for (Student s : daftarMhs) {
                if (s.getNim().equals(k.getNim())) {
                    namaMahasiswa = s.getName(); 
                    break;
                }
            }
            
            for (Course c : daftarMK) {
                if (c.getCode().equals(k.getCourseCode())) {
                    namaMatkul = c.getCourseName();
                    sksMatkul = String.valueOf(c.getSKS()); 
                    break;
                }
            }

            Object[] row = { 
                k.getNim(), 
                namaMahasiswa,       
                namaMatkul, 
                sksMatkul,        
                k.getGrade(), 
                k.getLecturerName() 
            }; 
            model.addRow(row);
        }
        
        int totalHalaman = (int) Math.ceil((double) totalData / dataPerHalaman);
       
        btnPrevBack.setEnabled(halamanSekarang > 1);
        btnNextPage.setEnabled(halamanSekarang < totalHalaman);
    }
   
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        listMurid = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        NIM = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        kodeSKS = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Nilai = new javax.swing.JLabel();
        listMatkul = new javax.swing.JComboBox<>();
        listSMT = new javax.swing.JComboBox<>();
        listDosen = new javax.swing.JComboBox<>();
        Enter = new javax.swing.JButton();
        nilaiUTS = new javax.swing.JTextField();
        nilaiUAS = new javax.swing.JTextField();
        nilaiSikap = new javax.swing.JTextField();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        btnPrevBack = new javax.swing.JButton();
        btnNextPage = new javax.swing.JButton();
        Search = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        listMurid.setModel(comboModelMhs);
        listMurid.addActionListener(this::listMuridActionPerformed);

        jLabel7.setText("Nama");

        NIM.setText("NIM & PRODI");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(NIM)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                        .addComponent(listMurid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(listMurid, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(NIM)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jPanel2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 1, true));

        jLabel1.setText("Matakuliah");

        kodeSKS.setText("Kode Nilai & SKS");

        jLabel3.setText("Nilai");

        jLabel4.setText("Semester");

        jLabel5.setText("Dosen");

        Nilai.setText("Predikat Nilai");

        listMatkul.setModel(comboModelCourse);
        listMatkul.addActionListener(this::listMatkulActionPerformed);

        listSMT.setModel(new javax.swing.DefaultComboBoxModel<>(ArraySemester));
        listSMT.addActionListener(this::listSMTActionPerformed);

        listDosen.setModel(comboModelDosen);
        listDosen.addActionListener(this::listDosenActionPerformed);

        Enter.setText("Enter");
        Enter.addActionListener(this::EnterActionPerformed);

        nilaiUTS.setText("0");

        nilaiUAS.setText("0");
        nilaiUAS.addActionListener(this::nilaiUASActionPerformed);

        nilaiSikap.setText("0");
        nilaiSikap.addActionListener(this::nilaiSikapActionPerformed);

        btnBack.setForeground(new java.awt.Color(255, 0, 0));
        btnBack.setText("Close");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(kodeSKS)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel3))
                                    .addGap(89, 89, 89))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addGap(79, 79, 79)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(Nilai)
                                .addGap(67, 67, 67)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(listMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(listDosen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(nilaiSikap, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(nilaiUTS, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(nilaiUAS, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(listSMT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(Enter)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                                .addComponent(btnBack)))))
                .addGap(25, 25, 25))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(listMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(kodeSKS, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(nilaiSikap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(nilaiUTS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(nilaiUAS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(listSMT, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(listDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Nilai)
                    .addComponent(Enter)
                    .addComponent(btnBack))
                .addGap(15, 15, 15))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NIM", "Nama Mahasiswa", "Matakuliah", "SKS", "Nilai", "Dosen"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        jLabel2.setText("Pendataan Nilai");

        btnPrevBack.setText("<< Previous");
        btnPrevBack.addActionListener(this::btnPrevBackActionPerformed);

        btnNextPage.setText("Next >>");
        btnNextPage.addActionListener(this::btnNextPageActionPerformed);

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnCancel.setForeground(new java.awt.Color(255, 0, 51));
        btnCancel.setText("Cancel");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        jLabel6.setText("Pencarian");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(233, 233, 233)
                        .addComponent(btnPrevBack, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(89, 89, 89)
                        .addComponent(btnNextPage, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 722, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(45, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Search, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSearch)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancel))
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Search, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSearch)
                            .addComponent(btnCancel)))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrevBack)
                    .addComponent(btnNextPage))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void listMuridActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listMuridActionPerformed
        // TODO add your handling code here:
        int indexTerpilih = listMurid.getSelectedIndex();
        if(indexTerpilih != -1 && indexTerpilih < daftarMhs.size()){
            this.selecttedStudent = daftarMhs.get(indexTerpilih);
            NIM.setText(selecttedStudent.getNim()+" | Prodi: " + selecttedStudent.getStudyProgram());
        }
    }//GEN-LAST:event_listMuridActionPerformed

    private void nilaiSikapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nilaiSikapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nilaiSikapActionPerformed

    private void EnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EnterActionPerformed
       
        setKRS(); 

        if (selecttedStudent == null || this.krs == null) {
            return;
        }

        try {
            int hasilSimpan = kController.addKrs(
                this.krs.getNim(),
                this.krs.getCourseCode(),
                this.krs.getNilaiSikap(),
                this.krs.getNilaiUTS(),
                this.krs.getNilaiUAS(),
                this.krs.getRataRata(),
                this.krs.getGrade(),
                this.krs.getLecturerName()
            );

            if (hasilSimpan > 0) {
                selecttedStudent.addKRS(this.krs); 
                loadDataKeTabel();
            }

        } catch (Exception e) {
        }
    }//GEN-LAST:event_EnterActionPerformed

    private void listMatkulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listMatkulActionPerformed
        // TODO add your handling code here:
        int indexTerpilih = listMatkul.getSelectedIndex();
        if(indexTerpilih != -1 && indexTerpilih < daftarMK.size()){
            this.selecttedCourse = daftarMK.get(indexTerpilih);
            kodeSKS.setText(selecttedCourse.getCode()+ " | SKS: " + Integer.toString(selecttedCourse.getSKS()));
        }
    }//GEN-LAST:event_listMatkulActionPerformed

    private void listSMTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listSMTActionPerformed
        // TODO add your handling code here:
         setKRS();
        if (this.krs != null) {
            Nilai.setText(this.krs.getGrade());
        }
    }//GEN-LAST:event_listSMTActionPerformed

    private void nilaiUASActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nilaiUASActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nilaiUASActionPerformed

    private void listDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_listDosenActionPerformed
        // TODO add your handling code here:
        int indexTerpilih = listDosen.getSelectedIndex();
        if (indexTerpilih != -1 && indexTerpilih < daftarDosen.size()) {
            this.selectedLecturer = daftarDosen.get(indexTerpilih);
        }
    }//GEN-LAST:event_listDosenActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        pendataan_nilai.login_form dashboard = new pendataan_nilai.login_form();
        dashboard.setVisible(true);
        dashboard.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnNextPageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextPageActionPerformed
        // TODO add your handling code here:
        halamanSekarang++;
        loadDataKeTabel();
    }//GEN-LAST:event_btnNextPageActionPerformed

    private void btnPrevBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevBackActionPerformed
        // TODO add your handling code here:
        if (halamanSekarang > 1) {
        halamanSekarang--;
        loadDataKeTabel();
        }
    }//GEN-LAST:event_btnPrevBackActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        // TODO add your handling code here:
        keywordSekarang = Search.getText().trim(); 
        halamanSekarang = 1; 
        loadDataKeTabel();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        // TODO add your handling code here:
        Search.setText("");
        keywordSekarang = "";
        halamanSekarang = 1;
        loadDataKeTabel();
    }//GEN-LAST:event_btnCancelActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
java.awt.EventQueue.invokeLater(() -> {
            new Pendataan_new().setVisible(true);
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Enter;
    private javax.swing.JLabel NIM;
    private javax.swing.JLabel Nilai;
    private javax.swing.JTextField Search;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnNextPage;
    private javax.swing.JButton btnPrevBack;
    private javax.swing.JButton btnSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel kodeSKS;
    private javax.swing.JComboBox<String> listDosen;
    private javax.swing.JComboBox<String> listMatkul;
    private javax.swing.JComboBox<String > listMurid;
    private javax.swing.JComboBox<String> listSMT;
    private javax.swing.JTextField nilaiSikap;
    private javax.swing.JTextField nilaiUAS;
    private javax.swing.JTextField nilaiUTS;
    // End of variables declaration//GEN-END:variables

}

