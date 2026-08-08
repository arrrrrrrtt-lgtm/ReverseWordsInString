class Solution {
    public static String reverseWords(String s) {
        String[] list = s.split(" ");
        StringBuilder res = new StringBuilder();
        for (int i = list.length - 1; i >= 0; i --){
            res.append(list[i]).append(" ");
        }
        return res.toString().trim().replaceAll("\\s+", " ");
    }

    public static void main(String[] args) {
        System.out.print(reverseWords("          the sky          is blue          "));
    }


}