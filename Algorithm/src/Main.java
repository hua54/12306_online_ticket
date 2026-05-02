class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length; // 获取数组长度

        // 第一步：将所有小于等于0的数替换为n+1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0) {
                nums[i] = n + 1; // 替换为一个大于数组长度的数
            }
        }

        // 第二步：利用数组索引标记出现的正整数
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]) - 1; // 计算当前数的索引
            if (num < n) { // 检查索引是否在有效范围内
                // 标记出现的数，将对应的索引位置的值变为负数
                nums[num] = -Math.abs(nums[num]);
            }
        }

        // 第三步：查找第一个正数的索引
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                // 找到第一个正数，返回其索引加1
                return i + 1;
            }
        }

        // 如果所有的正整数都在数组中，返回n+1
        return n + 1;
    }
}



























class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for (int i=0;i<n;i++){
            if (nums[i]<=0){
                nums[i]=n+1;
            }
    }
        for (int i=0;i<n;i++){
            int num=Math.abs(nums[i])-1;
            if (num<n){
                nums[num]=-Math.abs(nums[num]);
            }
        }
        for (int i=0;i<n;i++){
            if (nums[i]>0){
                return i+1;
            }
        }
        return n+1;
}
}