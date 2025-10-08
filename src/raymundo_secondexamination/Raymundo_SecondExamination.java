package raymundo_secondexamination;

import java.util.Scanner;


public class Raymundo_SecondExamination {
    
    
    public static void main(String[] args) {
       BinaryTree binary = new BinaryTree();
       Scanner scr = new Scanner(System.in);
       
        System.out.print("Enter a Passage: ");
        String sentence = scr.nextLine();
       
        for (String word : sentence.split("\\s+")){
            word = word.replaceAll("[^a-zA-Z0-9]", "");
            if (!word.isEmpty()){
                binary.input(word);
            }
        }
       
        System.out.println("\n---Traversal Results---\n");
        binary.preOrder();
        binary.inOrder();
        binary.postOrder();
        
        scr.close();
    }
    
}
