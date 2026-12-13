pub struct Solution;


impl Solution {
    pub fn replace_digits(s: String)->String {
        let mut res:Vec<char>=s.chars().collect();
        for i in 0..res.len(){
            if i%2==1{
                res[i]=(res[i-1] as u8 -'0' as u8 + res[i] as u8 )as char;
            }
        }
        res.into_iter().collect()
    }
}
