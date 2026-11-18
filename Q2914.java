public class Q2914 {
    public int minChanges(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=s.charAt(i+1)){
                count++;
            }
            i++;
        }
        return count;
    }
}
