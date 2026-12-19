class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String word : words) {
            sb.append(word);
            if(sb.length() < s.length()) {
                if(s.indexOf(sb.toString()) != 0) return false;
            }
            else if(sb.length() == s.length()){
                return s.equals(sb.toString());
            }
            else break;
        }
        return false;
    }
}