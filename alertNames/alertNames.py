class Solution:
    def alertNames(self, keyName: list[str], keyTime: list[str]) -> list[str]:
        table=dict()
        for i,k in enumerate(keyName):
            h,m=keyTime[i].split(":")
            if k in table:
                table[k].append(int(h)*60+int(m))
            else :
                table[k]=[int(h)*60+int(m)]
        res=[]
        for k,v in table.items():
            if len(v)<3:
                continue
            v=sorted(v)
            for i in range(2,len(v)):
                if v[i]-v[i-2]<60:
                    res.append(k)
                    break
        return res
                
                