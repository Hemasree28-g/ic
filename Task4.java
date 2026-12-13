package set3;
public class Task4 {
    public static void main(String[] args) {
    int[][] a={
        {1,2},
        {2,1}
    };
    int r=a.length;
    int c=a[0].length;
    int[][] t=new int[c][r];
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            t[j][i]=a[i][j];
        }
    }
    System.out.println("transpose:");
    for(int i=0;i<c;i++){
        for(int j=0;j<r;j++){
            System.out.println(t[i][j]+" ");
        }
        System.out.println();
    }
    boolean symmetric=true;
    if(r !=c){
        symmetric=false;
    }else{
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(a[i][j]!=t[i][j]){
                    symmetric=false;
                }
            }
        }
    }
    System.out.println(symmetric ? "symmetric :yes":"symmetric:No");
}
}
