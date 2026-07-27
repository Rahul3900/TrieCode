import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static class Trie{

        Trie[] children = new Trie[128];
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

    private static boolean dfs(int i, String wrd, Trie node){

        if(node == null) return false;

        if(i == wrd.length()) return node.isWord;

        char ch = wrd.charAt(i);

        if(ch == '.'){

            for(Trie child: node.children){

                if(child != null && dfs(i+1,wrd,child)){
                    return true;
                }
            }

            return false;
        }

        return dfs(i+1,wrd,node.children[ch-'a']);
    }

    private static boolean search(String word){

        return dfs(0,word,root);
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

        do {

            System.out.println("Enter word for searching: ");
            String str = sc.next();

            if(str.isEmpty()) break;

            if (search(str)) System.out.println("word found!!!");
            else System.out.println("word not found!!");
        }while (true);

    }
}
