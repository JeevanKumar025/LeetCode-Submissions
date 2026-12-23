class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        HashSet<String> result = new HashSet<>();
        HashSet<String> set = new HashSet<>();
        for(int i=0; i<=n-10; i++){
            String sub = s.substring(i, i+10);
            if(set.contains(sub)){
                result.add(sub);
            }else{
                set.add(sub);
            }
        }
        return new ArrayList(result);
    }
}
