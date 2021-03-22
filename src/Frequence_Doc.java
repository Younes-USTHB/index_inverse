
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author asus
 */
public class Frequence_Doc {
    
    private long frequence;
    private ArrayList<Long> doc_apparition;

    public Frequence_Doc(long frequence, ArrayList<Long> doc_apparition) {
        this.frequence = frequence;
        this.doc_apparition = doc_apparition;
    }
    
    public Frequence_Doc() {
        this.frequence = 1;
        this.doc_apparition = new ArrayList<>();
    }

    public long getFrequence() {
        return frequence;
    }

    public void setFrequence(long frequence) {
        this.frequence = frequence;
    }

    public ArrayList<Long> getDoc_apparition() {
        return doc_apparition;
    }

    public void setDoc_apparition(ArrayList<Long> doc_apparition) {
        this.doc_apparition = doc_apparition;
    }

    @Override
    public String toString() {
        return "Frequence_Doc{" + "frequence=" + frequence + ", doc_apparition=" + doc_apparition + '}';
    }
            
    
    public void addDoc_apparition(long id_doc) {
        if(! this.doc_apparition.contains(id_doc))
            this.doc_apparition.add(id_doc);
    }
    
    public void addDoc_apparition(long[] ids_doc) {
        
        List<Long> list_id_doc =Arrays.stream(ids_doc).boxed().collect(Collectors.toList()); 
        
        for (Long long1 : list_id_doc) {
            addDoc_apparition(long1);
        }
        
    }
    
    public void addDoc_apparition(ArrayList<Long> ids_doc) {
        
        for (Long long1 : ids_doc) {
            addDoc_apparition(long1);
        }
        
    }
    
    public void addFrequence(){
    
        this.frequence ++;
    }
    
    
}
