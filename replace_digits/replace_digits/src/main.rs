mod replace_digits;

fn main() {
    let s = String::from("a1c1e1");
    println!("{}", replace_digits::Solution::replace_digits(s));
}