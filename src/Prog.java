
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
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
public class Prog {
    
    public static ArrayList<String> lire_fichier_vers_liste(String path){
    
        ArrayList<String> list = new ArrayList<String>();
        File file=new File(path);
        
        
        BufferedReader br = null;
        String line = "";
        
        try {
            
            br = new BufferedReader(new InputStreamReader(new FileInputStream(file),"UTF-8"));
            
            while ((line = br.readLine()) != null) {
                
            StringTokenizer fr = new StringTokenizer(line," ;:/,*.-_\\\\'.!?;,()0123456789^’");    
            
            while (fr.hasMoreTokens())
                list.add(fr.nextToken().toLowerCase());
            }
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Prog.class.getName()).log(Level.SEVERE, null, ex);
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(Prog.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Prog.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        
        
        /*    // y avait un problème d'encodage car l'exécutable .jar n'utilise pas UTF-8
        
        Scanner read_textfile = null;
		 
        try {

            read_textfile = new Scanner (new FileInputStream(file));
 
        } catch (FileNotFoundException e) {
                    // TODO Auto-generated catch block
        
        }
        
        while (read_textfile.hasNextLine()){

            String line = read_textfile.nextLine();
            StringTokenizer fr = new StringTokenizer(line," ;:/,*.-_\\\\'.!?;,()0123456789^’");    
            
            while (fr.hasMoreTokens())
                list.add(fr.nextToken().toLowerCase());

        }

        */
        
        return list;
    }
    
    
    public static ArrayList<String> elimination_des_mots_vides(ArrayList<String> list_tokens, ArrayList<String> list_stopWords){
    
        ArrayList<String> list_finale_non_vide = new ArrayList<>();
        
        for (String token : list_tokens) {
            
            if(! list_stopWords.contains(token))
                list_finale_non_vide.add(token);
            
        }
        
        return list_finale_non_vide;
    
    
    }
    
    
    public static ArrayList<String> troncature(ArrayList<String> list_tokens, int limite){
    
        ArrayList<String> troncature_liste = new ArrayList<String>();
        
        troncature_liste.addAll(list_tokens); //on copie la liste pour garger la liste list_tokens intacte
        
        for (int i = 0; i < troncature_liste.size(); i++) {
             
            if(troncature_liste.get(i).length() > limite){
                
                troncature_liste.set(i, troncature_liste.get(i).substring(0, limite));
            }
            
        }
        
        
        
        return troncature_liste;
    
    }
    
    
    public static Map<String, Long> trier_liste_tokens(ArrayList<String> list_tokens){
    
        Map<String, Long> counts =  list_tokens.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting()));
        Map<String, Long> treeMap = new TreeMap<String, Long>(counts);
        
        return treeMap;
    
    }
    
    
    public static Map<String, Frequence_Doc> tout(String[] paths, String path_stopWords, int limite_troncature){
    
        String[] ch = { "d1.txt", "d2.txt", "d3.txt", "d4.txt"}; 
        
        //Map<String, Long> treeMap = new TreeMap<>();
        
        Map<String, Frequence_Doc> index = new TreeMap<>();
        
        
        for (int i = 0; i < paths.length; i++) {
            
            ArrayList<String> list = lire_fichier_vers_liste(paths[i]);
            ArrayList<String> stopWords = lire_fichier_vers_liste(path_stopWords);
            ArrayList<String> list_tokens_non_vides = elimination_des_mots_vides(list, stopWords);
            ArrayList<String> list_troncature = troncature(list_tokens_non_vides, limite_troncature);

            for (int j = 0; j < list_troncature.size(); j++) {

                if(! index.containsKey(list_troncature.get(j))){

                    ArrayList<Long> ids_doc = new ArrayList<>();
                    ids_doc.add(new Long(i));
                    index.put(list_troncature.get(j), new Frequence_Doc(1, ids_doc));
                    
                }else{

                    index.get(list_troncature.get(j)).addFrequence();
                    index.get(list_troncature.get(j)).addDoc_apparition(i);
                }

            }
        }
        
        
        
        //System.out.println("indexe= " + index.toString());
        //System.out.println("indexe collection= " + index.keySet().toArray()[0]);
        //System.out.println("indexe collection= " + index.values().toString());
        //treeMap = trier_liste_tokens(list_troncature);
        
        //afficher(index);
        
        return index;
    }
    
    public static Map<String, Frequence_Doc> tout(File[] files, File path_stopWords, int limite_troncature){
    
        String[] paths = new String[files.length];
        
        for (int i = 0; i < files.length; i++) {
            paths[i] = files[i].getPath();
        }
        
        return tout(paths, path_stopWords.getPath(), limite_troncature);
    }
    
    public static void afficher(Map<String, Frequence_Doc> index){
    
        String print = "";
        
        for (int i = 0; i < index.size(); i++) {
            
            print += index.keySet().toArray()[i].toString() + " => " +  index.values().toArray()[i].toString() + "\n";
        }
        
        System.out.println("affichage= \n");
        System.out.println(print);
    }
    
    public static class Document_infos{
        public int id;
        public String path;
        public String nom_fichier;
        public long nb_mots_debut;
        public long nb_mots_final;

        public Document_infos(int id, String path, long nb_mots_debut, long nb_mots_final) {
            this.id = id;
            this.path = path;
            
            this.nom_fichier = new File(path).getName();
            this.nb_mots_debut = nb_mots_debut;
            this.nb_mots_final = nb_mots_final;
        }
        
        public Document_infos() {
            
            this.id = -1;
            this.path = "";
            
            this.nom_fichier = "Index inversé (document fusionné)";
            this.nb_mots_debut = 0;
            this.nb_mots_final = 0;
        }

        @Override
        public String toString() {
            return "Document_infos{" + "id=" + id + ", path=" + path + ", nom_fichier=" + nom_fichier + ", nb_mots_debut=" + nb_mots_debut + ", nb_mots_final=" + nb_mots_final + '}';
        }
        
        
        
        
    }
    
}
