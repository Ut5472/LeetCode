class Solution {
    private int[] nextsmallest(int[] arr){
        Stack<Integer> stack = new Stack<>();
        stack.push(arr.length-1);
        List<Integer> ans = new ArrayList<>();
        for(int i=arr.length-2;i>=0;i--){
            if(arr[stack.peek()]<arr[i]){
                ans.add(stack.peek());
                stack.push(i);
            }else{
                while(arr[stack.peek()]>=arr[i]){
                    stack.pop();
                }
                ans.add(stack.peek());
                stack.push(i);
            }
        }
         int[] ansr = new int[ans.size()];
         for(int i=0;i<ans.size();i++){
            ansr[i] = ans.get((ans.size()-1)-i); 
         }
         return ansr;
    }
    private int[] previoussmall(int[] arr){
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        List<Integer> ans = new ArrayList<>();
        for(int i=1;i<arr.length;i++){
            if(arr[stack.peek()]<arr[i]){
                ans.add(stack.peek());
                stack.push(i);
            }else{
                while(arr[stack.peek()]>arr[i]){
                    stack.pop();
                }
                ans.add(stack.peek());
                stack.push(i);
            }
        }
        int[] ansr = new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            ansr[i] = ans.get(i)-1;
        }
        return ansr;
    }
    private int[] nextlargest(int[] arr){
        Stack<Integer> stack = new Stack<>();
        stack.push(arr.length-1);
        List<Integer> ans = new ArrayList<>();
        for(int i=arr.length-2;i>=0;i--){
            if(arr[stack.peek()]>arr[i]){
                ans.add(stack.peek());
                stack.push(i);
            }else{
                while(arr[stack.peek()]<=arr[i]){
                    stack.pop();
                }
                ans.add(stack.peek());
                stack.push(i);
            }
        }
         int[] ansr = new int[ans.size()];
         for(int i=0;i<ans.size();i++){
            ansr[i] = ans.get((ans.size()-1)-i); 
         }
         return ansr;
    }
    private int[] previouslargest(int[] arr){
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        List<Integer> ans = new ArrayList<>();
        for(int i=1;i<arr.length;i++){
            if(arr[stack.peek()]>arr[i]){
                ans.add(stack.peek());
                stack.push(i);
            }else{
                while(arr[stack.peek()]<arr[i]){
                    stack.pop();
                }
                ans.add(stack.peek());
                stack.push(i);
            }
        }
        int[] ansr = new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            ansr[i] = ans.get(i)-1;
        }
        return ansr;
    }
    public long subArrayRanges(int[] nums) {
        int[] arr = nums;
        int[] arr1 = new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            arr1[i] = arr[i];
        }   
        arr1[arr1.length-1] = Integer.MIN_VALUE;
        //next one
        int[] arr2 = new int[arr.length + 1];
        for(int i=0;i<arr.length;i++){
            arr2[i+1] = arr[i];
        }
        arr2[0] = Integer.MIN_VALUE;
        int[] ns = nextsmallest(arr1);
        int[] ps = previoussmall(arr2);
        arr1[arr1.length-1] = Integer.MAX_VALUE;
        arr2[0] = Integer.MAX_VALUE;
        int[] nl = nextlargest(arr1);
        int[] pl = previouslargest(arr2);
        long totaldiff = 0;
        for(int i=0;i<nums.length;i++){
            long lar = (long)(i - pl[i]) * (nl[i] - i);
            long sml = (long)(i - ps[i]) * (ns[i] - i);
            long diff = (lar - sml) * nums[i];
            totaldiff = totaldiff + diff;
        }
        return totaldiff;
        
    }
}