class Solution {

    public String encode(List<String> strs) {
        StringBuffer strbuff = new StringBuffer();
        for (String input : strs){
            if (!input.isEmpty()){
                strbuff.append(input.length());
                strbuff.append("#");
                strbuff.append(input);
            }
            else
                strbuff.append("0#");
        }
        return strbuff.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int hash = str.indexOf("#", i);
            int len = Integer.parseInt(str.substring(i, hash));
            list.add(str.substring(hash + 1, hash + 1 + len));
            i = hash + 1 + len;
        }
        return list;
    }
}
