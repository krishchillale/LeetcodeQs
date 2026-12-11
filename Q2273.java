import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public class Q2273 {
    public List<String> removeAnagrams(String[] words) {
        List<String> result = new ArrayList<>();
        int n = words.length;
        for(int i=0;i<n;i++){
            if(result.isEmpty()){
                result.add(words[i]);
            }
            else{
                int [] hash1 = new int [26];
                int [] hash2 = new int [26];
                String s = result.getLast();
                for(int j=0;j<s.length();j++){
                    hash1[s.charAt(j)-'a']++;
                }
                for(int j=0;j<words[i].length();j++){
                    hash2[words[i].charAt(j)-'a']++;
                }
                for(int j=0;j<26;j++){
                    if(hash1[j]!=hash2[j]){
                        result.add(words[i]);
                        break;
                    }
                }
            }
        }
        return result;
    }
}
