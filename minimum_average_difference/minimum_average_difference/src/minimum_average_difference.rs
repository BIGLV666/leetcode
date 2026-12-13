

pub struct Solution {}
impl Solution {
    pub fn minimum_average_difference(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let total: i64 = nums.iter().map(|&x| x as i64).sum();
        let mut pre: i64 = 0;
        let mut best = i64::MAX;
        let mut index = 0;

        for i in 0..n {
            pre += nums[i] as i64;
            let left = pre / (i as i64 + 1);
            let right = if i + 1 == n {
                0 // 后缀为空,题目定义平均值为 0
            } else {
                (total - pre) / ((n - i - 1) as i64)
            };

            let diff = (left - right).abs();
            if diff < best {
                best = diff;
                index = i;
            }
        }
        index as i32
    }
}
