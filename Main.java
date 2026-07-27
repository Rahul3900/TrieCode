import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static class Trie{

        Trie[] children = new Trie[26];
        boolean isWord;
    }

    private static Trie root;

    private static Trie build(List<String> wordList){

        root = new Trie();

        for(String str: wordList){

            Trie curr = root;

            for(char ch: str.toCharArray()){

                if(curr.children[ch-'a'] == null){
                    curr.children[ch-'a'] = new Trie();
                }

                curr = curr.children[ch-'a'];
            }

            curr.isWord = true;
        }

        return root;
    }

    private static boolean search(String word){

        Trie curr = root;

        for(char ch: word.toCharArray()){

            if(curr.children[ch-'a'] == null) return false;

            curr = curr.children[ch-'a'];
        }

        return curr.isWord;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> wordList = new ArrayList<>();

        System.out.println("Size of list: ");
        int n = sc.nextInt();

        System.out.println("Enter words to the list: ");

        for(int i = 0;i<n;i++){
            wordList.add(sc.next());
        }

        build(wordList);

        System.out.println("Enter word for searching: ");
        String str = sc.next();

        if(search(str)) System.out.println("word found!!!");
        else System.out.println("word not found!!");

    }
}
