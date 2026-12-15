import java.util.ArrayList;

public class Pairsum1optimize {
    public static boolean pairsum1Optimal(ArrayList<Integer>list , int target) {
        int lp = 0, rp = list.size()-1;
          while (lp!=rp){
              if(list.get(lp) + (list.get(rp)) == target){
                  return true;
              } else if (list.get(lp) + list.get(rp) > target) {
                   rp--;
              }else {
                  lp++;
              }

          }
          return false;
    }
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 11;
        System.out.print(pairsum1Optimal(list, target));
    }
}
