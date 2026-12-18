pub struct Solution{}
impl Solution {
    pub fn valid_ip_address(query_ip: String) -> String {
        if query_ip.contains(":"){
            let  s= query_ip.split(":");
            if   s.clone().count()!=8{
                return "Neither".to_string();
            }
            for s1 in s{
                if s1.len()>4|| s1.len()<1{return "Neither".to_string()}
                if !s1.chars().all(|c|Self::check(c)){return "Neither".to_string();}
            }
            return "IPv6".to_string();
        }else if query_ip.contains("."){
            let  s= query_ip.split(".");
            if s.clone().count()!=4{
                return "Neither".to_string();
            }
            for s1 in s{
                if s1.len()>3||s1.len()<1{return "Neither".to_string()}
                if (s1.chars().next().unwrap()=='0'&&s1.len()!=1)||!s1.chars().all(|c| c.is_numeric()){return String::from("Neither")}
                if s1.parse::<i32>().unwrap()>255{return String::from("Neither")}
            }
            return "IPv4".to_string();
        }

        "Neither".to_string()
    }

    fn check(ch :char)->bool{
        let o=ch as u32;
        let a='a' as u32;
        let f ='f' as u32;
        let A='A' as u32;
        let F='F' as u32;
        if (o>=A&&o<=F)||(o>=a&&o<=f)||ch.is_numeric(){return true;}
        false
    }
}