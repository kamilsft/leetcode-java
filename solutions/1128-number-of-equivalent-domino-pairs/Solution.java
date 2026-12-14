class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        // int counter = 0; 

        // int left = 0; 
        // int right = 1; 

        // while (left < dominoes.length - 1){
        //     int a = dominoes[left][0];
        //     int b = dominoes[left][1];

        //     int c = dominoes[right][0];
        //     int d = dominoes[right][1];

        //     if (a == c && b == d || a == d && b == c){
        //         counter++; 
        //     }
        //     right++; 

        //     if (right == dominoes.length) {
        //         left++; 
        //         right = left + 1; 
        //     }
        // }

        // return counter;

        HashMap<Integer, Integer> map = new HashMap<>(); 
        int counter = 0; 

        for(int[] domino : dominoes){
            int a = Math.min(domino[0], domino[1]); 
            int b = Math.max(domino[0], domino[1]);

            int key = a * 10 + b; 

            counter += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        return counter; 

    }
}