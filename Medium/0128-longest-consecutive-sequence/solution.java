        for(int i : set){
            if(!set.contains(i-1)){
                int start=i;
            }
                int length=1;
                while(set.contains(start+1)){
                    start++;
                }
                    length++;
        }
                longest=Math.max(longest,length);
        
    }
        return longest;
}
