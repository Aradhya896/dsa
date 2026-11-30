class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int i=0;
        int j=0;
       // int min=Integer.MAX_VALUE;
       int moves=0;
        while(i<seats.length && j<students.length){
            moves+=(Math.abs(seats[i]-students[j]));
            i++;
            j++;
        }
        return moves;
    }
}