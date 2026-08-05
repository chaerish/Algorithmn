import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        int cnt = 0;
        int time = 0;
        int jobIdx = 0;
        int total = 0;
        
        // 1. 전체 작업을 '요청 시각' 오름차순으로 정렬
        Arrays.sort(jobs, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. 대기 큐(PQ): 소요시간 -> 요청시각 순 정렬
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]); // 소요시간
            return Integer.compare(a[0], b[0]);                   // 요청시각
        });
        
        while(cnt < jobs.length){
            
            while (jobIdx < jobs.length && jobs[jobIdx][0] <= time){
                pq.add(jobs[jobIdx]);
                jobIdx++;
            }
            //우선순위 큐가 비면, 시간을 현재위치로
            if(pq.isEmpty()){
                time = jobs[jobIdx][0];
            }else{
                int [] job = pq.poll();
                total += ((time+job[1]) - job[0]);
                time += job[1]; //소요시간 + 현재시간 
                cnt++; //처리
            }
        }
        
        
        return total / jobs.length;
    }
}