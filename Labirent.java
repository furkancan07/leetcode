import java.util.*;

/**
 * - Size 9x9 boyutunda bir labirent matrisi verilmektedir.
 * - 1 geçilebilir yolu, 0 ise duvarları temsil etmektedir.
 * - Başlangıç noktası (0,0), çıkış noktası (8,8) koordinatıdır.
 * - Yalnızca yukarı, aşağı, sağ ve sol yönlerinde hareket edilebilir.
 * - Çapraz hareket yasaktır.
 * - Duvarlardan ve matris sınırlarının dışından geçilemez.
 * - Ziyaret edilen hücreler tekrar ziyaret edilemez.
 * - Başlangıçtan çıkışa ulaşmak için gereken minimum adım
 *   sayısını bulan Java programını yazınız.
 * - Çıkışa ulaşılamıyorsa -1 döndürünüz.
 *   ve hangi yollardan gittiğinin çıktısını ekrana yazdırınız
 * - Algoritmanın zaman ve uzay karmaşıklığını Big-O
 *   notasyonuyla belirtiniz.
 *
*/

public class Labirent {
    public static void main(String[] args) {
        int[][] maze = {
                {1, 1, 0, 1, 1, 1, 0, 1, 1},
                {1, 1, 0, 1, 0, 1, 1, 1, 0},
                {0, 1, 0, 1, 0, 1, 0, 1, 1},
                {1, 1, 1, 1, 1, 0, 1, 1, 0},
                {1, 0, 0, 1, 0, 1, 0, 1, 0},
                {1, 1, 1, 1, 0, 1, 1, 1, 0},
                {1, 0, 0, 0, 0, 1, 0, 1, 0},
                {1, 1, 1, 0, 1, 1, 1, 1, 0},
                {0, 0, 0, 0, 0, 0, 0, 1, 1}
        };
        Queue<int[]> queue=new ArrayDeque<>();
        queue.offer(new int[]{0,0});

        int n=maze.length;
        int[] prev=new int[n*n];
        Arrays.fill(prev,-1);
        System.out.println(bfs(queue,maze,prev));
        List<int[]> path=new ArrayList<>();
        for(int c=n*n-1;c!=-1;c=prev[c]){
            int x=c/n;
            int y=c%n;
            path.add(new int[]{x,y});
        }
        int[][] output=new int[n][n];
        for(int[] p : path){
            int x=p[0];
            int y=p[1];
            output[x][y]=1;
        }
        // x*n+y]
        for(int[] a : output){
            for(int b : a){
                if(b==1) System.out.print(b+" ");
                else System.out.print("  ");
            }
            System.out.println();
        }


    }
    public static int bfs(Queue<int[]> queue,int[][] maze,int[] prev){
        int n=maze.length;
        if(maze[0][0]!=1 || maze[n-1][n-1]!=1) return -1;
        int[][] directions={{1,0},{-1,0},{0,1},{0,-1}};
        boolean[][] visited=new boolean[n][n];
        visited[0][0]=true;
        int minutes=0;
        while (!queue.isEmpty()){
            int size=queue.size();
            minutes++;
            for(int i=0;i<size;i++){
                int[] arr=queue.poll();
                int x=arr[0];
                int y=arr[1];

                for(int[] dir : directions){
                    int nx=x+dir[0];
                    int ny=y+dir[1];

                    if(nx==n-1 && ny==n-1){
                        prev[nx*n+ny]=x*n+y;
                        return minutes;
                    }

                    if(nx<n && ny<n && nx>=0 && ny>=0 && maze[nx][ny]==1 && !visited[nx][ny]){
                        visited[nx][ny]=true;
                        prev[nx*n+ny]=x*n+y;
                        queue.offer(new int[]{nx,ny});
                    }
                }


            }
        }
        return -1;
    }


}
