// Last updated: 19/12/2026, 21:38:46
class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        int n = matches.length;
        int m = matches[0].length; 
        HashMap<Integer, Integer> loser = new HashMap<>();
        Set<Integer> players = new HashSet<>();
        for( int i = 0; i < n; i++ ) {
            loser.put( matches[i][1], loser.getOrDefault( matches[i][1], 0 ) + 1 );

            players.add( matches[i][0] );   //winner
            players.add( matches[i][1] );   //loser

        }
        List<Integer> winner = new ArrayList<>();
        List<Integer> oneTimeLoser = new ArrayList<>();
        for( int ply : players ) {
            int lossCount = loser.getOrDefault( ply, 0 );
            if( lossCount == 0 ) {
                winner.add( ply );
            }
            else if( lossCount == 1 ) {
                oneTimeLoser.add( ply );
            }

        }
        Collections.sort( winner );
        Collections.sort( oneTimeLoser );

        return Arrays.asList( winner, oneTimeLoser );
    }
}