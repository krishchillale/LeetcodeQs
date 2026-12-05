public class Q3561 {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        boolean change = true;
        while (change){
            change = false;
            for(int i=1;i<sb.length();i++){
                if(i!=0) {
                    if ((int) sb.charAt(i - 1) + 1 == (int) sb.charAt(i) || (int) sb.charAt(i) + 1 == (int) sb.charAt(i - 1)||(sb.charAt(i)=='a'&&sb.charAt(i-1)=='z')||(sb.charAt(i-1)=='a'&&sb.charAt(i)=='z')) {
                        sb.deleteCharAt(i);
                        sb.deleteCharAt(i - 1);
                        i -=2;
                        change=true;
                    }
                }
            }
        }
        return sb.toString();
    }
}
