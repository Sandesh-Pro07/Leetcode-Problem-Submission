class Solution {
    public int secondHighest(String s) {
        int largest = -1, secondlargest = -1;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if(Character.isDigit(c)){
                int digit = c - '0';

              if(digit > largest){
                secondlargest = largest;
                largest = digit;
              }
              else if(digit < largest && digit > secondlargest){
                secondlargest = digit;

              }
            }
        }
        return secondlargest;
    }
}