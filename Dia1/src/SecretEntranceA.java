import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class SecretEntranceA {// 1064
    public static void main(String[] args) throws Exception {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pr = new PrintWriter(System.out);
        String nextline;
        int posicion = 50, res = 0, aux;
        while (in.ready()) {
            nextline = in.readLine();
            if (nextline.charAt(0) == 'R') {
                aux = Integer.parseInt((nextline.split("R"))[1]);
                posicion = (posicion + aux) % 100;
            } else {
                aux = Integer.parseInt((nextline.split("L"))[1]);
                if (posicion - aux < 0) {
                    posicion =  (100 - (aux - posicion) % 100) % 100;
            
                }
                else{
                    posicion -= aux;
                }
                }
            if (posicion == 0)
                res++;
        }
        pr.append(Integer.toString(res));
        pr.flush();
    }
}
