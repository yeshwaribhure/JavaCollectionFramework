package CollectionImplementation;

public class NewArrayListImp <E>{
	private   int cap=10;
	private Object [] ar;
	private int ct=0;
	
	public NewArrayListImp() {
		ar= new Object[cap];
	}
	
	public NewArrayListImp(  int initCap) {
		ar=new Object[initCap];
		
	}
	
	public boolean add(  E ele) {
		if (ct<0.75*ar.length) {
			ar[ct]=ele;
			ct++;
			return true;	
		}
		else {
			Object[] temp=new Object[ar.length*2];
			for (int i = 0; i < ct; i++) {
				temp[i]=ar[i];
			}
			ar=temp;
			ar[ct]=ele;
			ct++;
			return true;
		}
	}
	public E max() {
	    if (ct == 0) return null;

	    E max = (E) ar[0];
	    for (int i = 1; i < ct; i++) {
	        if (ar[i].hashCode() > max.hashCode()) {
	            max = (E) ar[i];
	        }
	    }
	    return max;
	}
	public E min() {
	    if (ct == 0) return null;

	    E min = (E) ar[0];
	    for (int i = 1; i < ct; i++) {
	        if (ar[i].hashCode() < min.hashCode()) {
	            min = (E) ar[i];
	        }
	    }
	    return min;
	}

	public void rotate(int k) {
	    if (ct == 0) return;
	    k = k % ct;

	    Object[] temp = new Object[ct];
	    for (int i = 0; i < ct; i++) {
	        temp[(i + k) % ct] = ar[i];
	    }
	    ar = temp;
	}
	public int frequency(E ele) {
	    int count = 0;
	    for (int i = 0; i < ct; i++) {
	        if (ar[i].equals(ele)) count++;
	    }
	    return count;
	}
	public ArrayList<E> unique() {
	    ArrayList<E> ans = new ArrayList<>();
	    for (int i = 0; i < ct; i++) {
	        E ele = (E) ar[i];
	        if (!ans.contains(ele)) {
	            ans.add(ele);
	        }
	    }
	    return ans;
	}
	public void shuffle() {
	    long seed = ar.hashCode();   

	    for (int i = ct - 1; i > 0; i--) {
	     
	        seed = (seed * 1103515245 + 12345) & 0x7fffffff;
	        int j = (int)(seed % (i + 1));

	        Object temp = ar[i];
	        ar[i] = ar[j];
	        ar[j] = temp;
	    }
	}
	public E get(int index) {
		if (index>=0 && index<ct) {
			return (E)ar[index];	
			
		}
		throw new IndexOutOfBoundsException("index not in range");
		
	}
	public int hashCode() {
		int hc=0;
		for (int i = 0; i <ct; i++) {
			if (get(i)!=null) {
				hc=(hc+get(i).hashCode());
			}
		}
		return hc;
	}
	public String toString() {
		StringBuilder sb=new StringBuilder("[");
		for (int i = 0; i < ct; i++) {
			if (i<ct-1) {
				sb.append(ar[i]+", ");
			}
			else {
				sb.append(ar[i]);
			}
		}
		sb.append("]");
		return new String(sb);
	}
}
