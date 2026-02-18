package DSASheet.Recursion.TUF;

public class wordsearch {
    public static void main(String[] args) {
        char[][] arr = {
                {'a','b','c','d','e'},
                {'f','g','h','i','j'},
                {'k','l','m','n','o'},
                {'p','q','r','s','t'},
                {'u','v','w','x','y'}
        };
        String ip = "abghmnsrqpkf";
        int[][] visited = new int[arr.length][arr[0].length];
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (arr[i][j] == ip.charAt(0)) {
                    if (searcha(arr, i, j, visited, ip, 0)) {
                        System.out.println("true");
                        return;
                    }
                }
            }
        }

    }

    private static boolean searcha(char[][] arr, int i, int j, int[][] visited,String ip,int p) {

        if(p == ip.length()) return true;

        if(i<0 || i>=arr.length || j<0 || j>=arr[0].length|| visited[i][j] ==1 ||  arr[i][j] !=ip.charAt(p) ){
            return false;
        }



        visited[i][j]=1;
        boolean ans =   searcha(arr,i+1,j,visited,ip,p+1)||
                        searcha(arr,i,j+1,visited,ip,p+1)||
                        searcha(arr,i-1,j,visited,ip,p+1)||
                        searcha(arr,i,j-1,visited,ip,p+1);
        visited[i][j]=0;

        return ans;
    }

}
