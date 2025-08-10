

import java.util.ArrayList;
public class heapImp<T extends Comparable<T>> {

    private ArrayList<T> list;

    public heapImp(){
        list=new ArrayList<>();
    }

    public void swap(int first,int second){
       T temp= list.get(first);
       list.set(first,list.get(second));
       list.set(second,temp);

    }

    public int parent(int idx){
        return (idx-1)/2;
    }
    public int left(int idx){
        return idx *2+1;
    }

    public int right(int idx){
        return idx *2+2;
    }

    public void insert(T idx){
        list.add(idx);
        upheap(list.size()-1);

    }


    public void upheap(int idx){
        if(idx==0){
            return;
        }

        int p=parent(idx);
        if(list.get(idx).compareTo(list.get(p))<0){
            swap(idx,p);
            upheap(p);
        }
    }



    public T remove() throws Exception {
        if (list.isEmpty()) {
            throw new Exception("Removing from an empty heap!");
          }
          T temp=list.get(0);
          T last=list.remove(list.size()-1);
          if(!list.isEmpty()){
            list.set(0,last);
            downheap(0);
          }
          return temp;
    }

    private void downheap(int index) {
        int min = index;
        int left = left(index);
        int right = right(index);
    
        if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
          min = left;
        }
    
        if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
          min = right;
        }
    
        if(min != index) {
          swap(min, index);
          downheap(min);
        }
      }
    




    public static void main(String[] args) {
        
       heapImp<Integer> hp=new heapImp<>();
       hp.insert(1);
       hp.insert(1);
       hp.insert(1);
       hp.insert(1);
       hp.insert(1);

       try {
        System.out.println("Removed element: " + hp.remove());
    } catch (Exception e) {
        e.printStackTrace();
    }
    }
    
}
