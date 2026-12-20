class Solution {
    public int countSeniors(String[] details) {
    // int n=details.length;
    // StringBuilder str= new StringBuilder();
    // int count=0;
    // for(int i=0; i<n; i++){
    //     String temp= details[i];
    //         str.setLength(0);
    //     for(int j=11; j<13; j++){
    //         char ch= temp.charAt(j);
    //         str=str.append(ch);
    //     }  if(Integer.parseInt(str.toString()) > 60){
    //             count++;
    //         }
    // }
int count=0;
    for(int i=0; i<details.length; i++){
        String temp= details[i];
        String str= temp.substring(11, 13);

        int age=Integer.parseInt(str);
        if(age>60){
            count++;
        }
    }
        return count;
    }
}