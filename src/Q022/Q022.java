package Q022;

public class Q022 {
    public static void main(String[] args) {
        int num[][] = new int[2][3];
        for (int i=0; i<num.length; i++) {
            for (int j=0; j<num[i].length; j++) {
                num[i][j] = 10;
                System.out.println("num[" + i + "][" + j + "]= " + num[i][j]);
            }
        }
    }
}
//A
//num [0] [0] =10
//num [0] [ 1] =10
//num [ 0] [2] =10