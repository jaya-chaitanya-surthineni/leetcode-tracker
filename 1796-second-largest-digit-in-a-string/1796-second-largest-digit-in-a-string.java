// class Solution {
//     public int secondHighest(String s) {
//         int large=Integer.MIN_VALUE;
//         TreeSet<Integer>hs= new TreeSet<>();
//         for(int i=0;i<s.length();i++){
//             char c= s.charAt(i);
//             if(Character.isDigit(c))
//             hs.add(c-'0');
//         }
//         int c=0;
//         for(int i:hs.descendingSet()){
//             c++;
//             if(c==2) return i;
//         }
//         return -1;
//     }
// }
class Solution {
    public int secondHighest(String s) {
        int first = -1,
            second = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int num = c - '0';
                if (num > first) {
                    second = first;
                    first = num;
                } else if (num < first && num > second) {
                    second = num;
                }
            }
        }
        return second;
    }
}