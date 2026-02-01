//781.rabbits in forest
//There is a forest with an unknown number of rabbits. We asked n rabbits "How many rabbits have the same color as you?" and //collected the answers in an integer array answers where answers[i] is the answer of the ith rabbit.
//Given the array answers, return the minimum number of rabbits that could be in the forest.

class Solution {
    public int numRabbits(int[] answers) {
        Arrays.sort(answers);
        int i=0,tot=0;
        while(i<answers.length){
            int k=answers[i];
            int groupsize=k+1;
            int cnt=0;
            while(i<answers.length&&k==answers[i]){
                cnt++;
                i++;
            }
            int group=(cnt + groupsize - 1)/groupsize;
            tot+=group*groupsize;
        }
        return tot;

    }
}
