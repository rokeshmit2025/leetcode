class Solution {
    public int findCenter(int[][] edges) {
        int vet1 = edges[0][0];
        int vet2 = edges[0][1];
        if(vet1 == edges[1][0]  || vet1 == edges[1][1]) return vet1;
        return vet2;
    }
}