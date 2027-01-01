/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int first = 1;
        int last = n;
        int mid = first + (last - first)/2;
        while(first<last){
            if(isBadVersion(mid)==false){
                first = mid+1;
            }else{
                last = mid;
            }
            mid = first + (last-first)/2;
        }
        return first;
    }
}