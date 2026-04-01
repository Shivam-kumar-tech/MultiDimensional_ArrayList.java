import java.util.ArrayList;//import ArrayList class
class MultiDimensional{
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();//mainlist

        ArrayList<Integer> list1 = new ArrayList<>();//list1
        list1.add(1);  list1.add(2);//Add lements in list1
        mainlist.add(list1);//add list1 in mainlist

        ArrayList<Integer> list2 = new ArrayList<>();//list2
        list2.add(3);  list2.add(4);//Add lements in list2
        mainlist.add(list2);//add list1 in mainlist
        
         for(int i = 0;i<mainlist.size();i++){//print each row in new line ,use nested loop for Performing operations 
            ArrayList<Integer> currlist = mainlist.get(i);
              for(int j=0;j<currlist.size();j++){
                System.out.print(currlist.get(i) + " ");
            }
            System.out.println();
       }
            System.out.println(mainlist);//print the MULTI-DIMENSIONAL LIST
    }
}