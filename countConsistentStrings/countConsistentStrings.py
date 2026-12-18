from rpds import List


class Solution:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        usr_set=set(x for x in allowed)
        res=0
        f=True
        for s in words:
            for ch in s:
                if ch not in usr_set:
                    f=False
                    break
            if f :
                res+=1
        return res
            