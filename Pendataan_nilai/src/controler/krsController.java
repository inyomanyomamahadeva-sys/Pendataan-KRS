/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import DAO.krsDAO;
import model.KRS;
import java.util.List;
/**
 *
 * @author user
 */
public class krsController {
    private krsDAO dao;

    public krsController() {
        this.dao = new krsDAO();
    }
    public int addKrs(String nim, String courseCode, int nilaiSikap, int nilaiUTS, int nilaiUAS, double rataRata, String grade, String lectureName) {
        KRS krs = new KRS(nim, courseCode, nilaiSikap, nilaiUTS, nilaiUAS, rataRata, grade, lectureName);
        return dao.create(krs);
    }
    public List<KRS> getAllKrsData() {
        return dao.getAllKrs();
    } 
    public List<KRS> getKRSPaged(int halaman, int limit) {
        return dao.getKRSPaged(halaman, limit); 
    }
    public int getTotalKRSCount() {
        return dao.getTotalKRSCount();
    }
    public java.util.List<KRS> searchKRSPaged(String keyword, int page, int limit) {
        return dao.searchKRSPaged(keyword, page, limit);
    }
    public int getTotalSearchCount(String keyword) {
        return dao.getTotalSearchCount(keyword);
    }
}
