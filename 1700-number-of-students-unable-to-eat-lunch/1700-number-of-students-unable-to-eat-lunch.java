import java.util.*;
class Solution{
public int countStudents(int[] students,int[] sandwiches){
Queue<Integer> q=new LinkedList<>();
for(int i=0;i<students.length;i++){
q.add(students[i]);
}
int ind=0;
int cnt=0;
while(!q.isEmpty() && cnt<q.size()){
if(q.peek()==sandwiches[ind]){
q.poll();
ind++;
cnt=0;
}
else{
q.offer(q.poll());
cnt++;
}
}
return q.size();
}
}