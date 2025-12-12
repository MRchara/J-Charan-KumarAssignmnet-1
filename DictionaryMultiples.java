public class DictionaryMultiples {
    public static void main(String[] args) {
        int Dictionary[]={1,2,8,9,12,46,76,82,15,20,30};
        DictionaryMultipule(Dictionary);
    }
//    Problem-4: Get the total count of number listed in the dictionary which is multiple of [1,2,3,4,5,6,7,8,9]
//            (examples)
//    input: [1,2,8,9,12,46,76,82,15,20,30]
//    Output:
//    {1: 11, 2: 8, 3: 4, 4: 4, 5: 3, 6: 2, 7: 0, 8: 1, 9: 1}

    public static void DictionaryMultipule( int Dictionary[]){
        for (int i = 1; i <=9 ; i++) {
            int count=0;
            for (int j = 0; j <Dictionary.length ; j++) {
                if(Dictionary[j]%i==0){
                    count++;
                }
            }
            System.out.println(i+":"+count);
        }
    }
}
