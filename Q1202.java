import java.util.*;
public class Q1202 {
    class Node{
        char val;
        int index;
        ArrayList<Node> neighbours = new ArrayList<>();
        Node(char val,int index){
            this.val=val;
            this.index=index;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        boolean [] vis = new boolean[n];
        Node [] Nodes = new Node[n];
        for(int i=0;i<n;i++){
            Nodes[i] = new Node(s.charAt(i),i);
        }
        for(int i=0;i<pairs.size();i++){
            Nodes[pairs.get(i).get(0)].neighbours.add(Nodes[pairs.get(i).get(1)]);
            Nodes[pairs.get(i).get(1)].neighbours.add(Nodes[pairs.get(i).get(0)]);
        }
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                int [] hash = new int [26];
                ArrayList<Integer> ind = new ArrayList<>();
                dfs(Nodes[i],hash,ind,vis);
                Collections.sort(ind);
                int j=0;
                for(int k=0;k<ind.size();k++){
                    while (hash[j]==0){
                        j++;
                    }
                    sb.setCharAt(ind.get(k),(char)(j+97));
                    hash[j]--;
                }
            }
        }
        return sb.toString();
    }
    static void dfs(Node u,int [] hash,ArrayList<Integer> ind,boolean [] vis){
        if(vis[u.index]){
            return;
        }
        hash[u.val-'a']++;
        ind.add(u.index);
        vis[u.index]=true;
        for(int i=0;i<u.neighbours.size();i++){
            dfs(u.neighbours.get(i),hash,ind,vis);
        }
    }
}
