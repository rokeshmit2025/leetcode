class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str=new StringBuilder();
        for(String str1:words){
            //Append the words
            str.append(str1);
            //If str length equal to string s legth check str and s words equal
            if(str.length()==s.length()){
                //if equal return true
                return str.toString().equals(s);

            }
            //if str length grater then s return false
            if(str.length()>s.length()) return false;
        }
         return false;
    }
}