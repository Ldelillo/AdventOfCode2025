import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class SecretEntranceB {
    public static void main(String[] args) throws Exception {// 6122
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pr = new PrintWriter(System.out);
        String nextline;
        int posicion = 50, res = 0, aux, aux2;
        while (in.ready()) {
            nextline = in.readLine();
            if (nextline.charAt(0) == 'R') {
                aux = Integer.parseInt((nextline.split("R"))[1]);
                aux2 = (posicion + aux) / 100;
                res += aux2;
                posicion = (posicion + aux) % 100;
            } else {
                aux = Integer.parseInt((nextline.split("L"))[1]);
                if ((posicion - aux) < 0) {
                    aux2 = Math.abs((posicion - aux) / 100);
                    res += aux2 +1 -((posicion==0)?1:0);
                    posicion = (100 - (aux - posicion) % 100) % 100;
                } else {
                    posicion -= aux;
                    if (posicion == 0) {
                        res++;
                    }
                    
                }
            }
        }
        pr.append(Integer.toString(res));
        pr.flush();
    }
}
