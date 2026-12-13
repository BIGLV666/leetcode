pub struct Solution{}
impl Solution {
    pub fn first_matching_index(s: String) -> i32 {
        let mut left=0;
        let mut right=s.len();
        let chars=s.chars().collect::<Vec<char>>();
        while left<right {
            if chars[left]==chars[right] {
                return left as i32;
            }
            left+=1;
            right-=1;
        }
        -1
    }
}