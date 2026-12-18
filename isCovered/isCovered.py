class Solution:
    def isCovered(self, ranges: list[list[int]], left: int, right: int) -> bool:
        ranges.sort(key=lambda arr: arr[0])
        res=[]
        for arr in ranges:
            if len(res)==0:
                res.append(arr)
            else:
                if res[-1][-1]>=arr[0]:
                    res[-1]=[res[-1][0],arr[1]]
        for arr in res:
            if res[0]<=left and arr[-1]>=right:
                return True
        return False