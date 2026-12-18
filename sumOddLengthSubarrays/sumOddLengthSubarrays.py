class Solution:
    def sumOddLengthSubarrays(self, arr: list[int]) -> int:
        res=0
        for i in range(1,len(arr)+1,2):
            index=0
            window=0
            for index in range(len(arr)):
                
                if index<i:
                    window+=arr[index]
                    continue
                res+=window
                window-=arr[index-i]
                window+=arr[index]
            res+=window
        return res
