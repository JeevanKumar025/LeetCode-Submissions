class Solution {
    public int romanToInt(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int result = 0;
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int prev = map.get(s.charAt(s.length()-1));
        result = prev;
        for(int i=s.length()-2; i>=0; i--){
            int cur = map.get(s.charAt(i));
            if(cur >= prev){
                result += cur;
            }else{
                result -= cur;
            }
            prev = cur;
        }
        return result;
    }
}