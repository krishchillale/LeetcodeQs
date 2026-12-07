public class Q3360 {
    public boolean canAliceWin(int n) {
        int left = n;
        int remove=10;
        boolean a = true;
        while (true){
            if(a){
                if(remove<=left){
                    left-=remove;
                    remove--;
                }
                else{
                    return false;
                }
                a=false;
            }
            else{
                if(remove<=left){
                    left-=remove;
                    remove--;
                }
                else{
                    return true;
                }
                a=true;
            }
        }

    }
}
