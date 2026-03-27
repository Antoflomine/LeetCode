class Solution {
    public boolean isPalindrome(String s) {
        String str="";
        for(int i=0;i<s.length();i++){
            if((s.charAt(i)>='a' && s.charAt(i)<='z') || (s.charAt(i)>='A' && s.charAt(i)<='Z') || (s.charAt(i)>='0' && s.charAt(i)<='9')){
                str+=Character.toLowerCase(s.charAt(i));
            }
        }
        StringBuilder sb=new StringBuilder(str).reverse();
        if(str.equals(sb.toString())){
            return true;
        }
        return false;
        
    }
}
