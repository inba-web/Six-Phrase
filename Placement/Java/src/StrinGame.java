package src;
class StrinGame {
    public char kthCharacter(long k, int[] operations) {
        StringBuilder word = new StringBuilder("a");
        while(word.length() < k){
            for(int i = 0 ; i<operations.length && word.length() < k; i++){
                StringBuilder result = new StringBuilder();
                int len = word.length();
                for(int j = 0 ; j<len ; j++){
                    char c = word.charAt(j); 
                    if(operations[i] == 1){
                        char ch = (c == 'z') ? 'a' : (char) (c+1);
                        result.append(ch); 
                    }
                }
                 word.append(result);
            }
        }
        return word.charAt((int)k-1);
    }

    public static void main(String[] args) {
        StrinGame obj = new StrinGame();
        int[] operations = {0,0,0};
        System.out.println(obj.kthCharacter(5, operations));
    }

}

