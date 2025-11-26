package CollectionImplementation;

import java.util.Arrays;


public class ArrayList<E>{
	private   int cap=10;
	private Object [] ar;
	private int ct=0;
	
	public ArrayList() {
		ar= new Object[cap];
	}
	
	public ArrayList(  int initCap) {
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
	public boolean add(  int index,  E ele) {
		if (index>=0 && index<ct) {
			if (ct<0.75*ar.length) {
				for (int i= ct; i > index; i--) {
					ar[i]=ar[i-1];
				}
				ar[index]=ele;
				ct++;
				return true;
			}
			else {
				  Object[] temp=new Object[ar.length*2];
				for (int i = 0; i < ct; i++) {
					if (i<index) {
						temp[i]=ar[i];
					}
					else if(i==index) {
						temp[i]=ele;
					}
					else {
						temp[i]=ar[i-1];//Reacjkeck the code
					}
					
				}
				ct++;
				ar=temp;
				return true;
				
			}
		}
		throw new IndexOutOfBoundsException("Index out of renge");
	}
	public void addFirst(  E ele) {
		add(0, ele);
		
	}
	public void addLast(  E ele) {
		add(ele);
		
	}
	public int size() {
		return ct;
		
	}
	public void clear() {
		Arrays.fill(ar,null);
		ct=0;
	}
	
	public E get(int index) {
		if (index>=0 && index<ct) {
			return (E)ar[index];	
			
		}
		throw new IndexOutOfBoundsException("index not in range");
		
	}
	public boolean contains( E ele) {
		return indexOf(ele)!=-1;
	}
	public int indexOf(  E ele) {
		int i=0;
		while (i<ct) {
			if (ar[i].equals(ele)) {
				return i;
			}
			i++;
		}
		return-1;
	}
	public boolean isEmpty() {
		
		return ct==0;
	}
	public Object toArray() {
		  Object[]ans=new Object[ct];
		for (int i = 0; i < ct; i++) {
			ans[i]=ar[i];
			
		}
		return ans;
	}
	public boolean remove( E ele) {
			  int i=indexOf(ele);
			if (i!=-1) {
				remove(i);
				ct--;
				return true;
			}
			return false;
		
	}
		public E remove( int index) {
			if (index>=0 && index<ct) {
				  E ele=(E) ar[index];
				for (int i = index; i<ct; i++) {
					ar[i]=ar[i+1];
				}
				ct--;
				
				return ele;
				
			}
			else {
				throw new IndexOutOfBoundsException("Index Must be in range");
			}
	}
	public boolean retainAll( ArrayList<E> ref) {
		  Object temp[]=new Object[ct];
		int index=0;
		for (int i = 0; i < ref.size(); i++) {
			for (int j = 0; j < ct; j++) {
				if (ref.get(i).equals(ar[j])) {
					temp[index]=ar[j];
					index++;
				}
			}
		}
		ar=temp;
		ct=index;
		return true;
		
	}

	public boolean addAll(ArrayList<E> ref) {
		for (int i = 0; i < ref.size(); i++) {
			add(ref.get(i));
		}
		return true;
	}
	public boolean addAll(int index,ArrayList<E> ref) {
		if (index>=0 && index<=ct) {
			Object [] temp=new Object[ct+ref.size()];
			for (int i = 0; i < temp.length; i++) {
				if (i<index) {
					temp[i]=ar[i];
				}
				else if(i<ref.size()+index) {
					temp[i]=ref.get(i-index);
				}
				else {
					temp[i]=ar[i-ref.size()];
				}
			}
			ar=temp;
			ct=temp.length;
			return true;
		}
		return false;
		}
	public 	boolean containsAll(ArrayList<E> ref) {
		for (int i = 0; i < ref.size(); i++) {
			if (!contains(ref.get(i))) {
				return false;
			} 
			
		}
		return true;
	}
	public E set(int index,E ele) {
		if (index>=0 && index<ct) {
			E prev=(E)ar[index];
			ar[index]=ele;
			return prev;
		}
		throw new IndexOutOfBoundsException("Index not in range");
	}

	public ArrayList<E> reversed(){
		ArrayList<E> news= new ArrayList<>();
		for (int i = ct-1; i >=0; i--) {
			news.add(get(i));
		}
		return news;
		
	}
	public ArrayList<E> subList(int fromIndex,int toIndex){
		if (fromIndex>=0 && toIndex<ct) {
			ArrayList<E> al=new ArrayList<>();
			for (int i = fromIndex; i < toIndex; i++) {
				al.add(get(i));
			}
			return al;
		}
		throw new IndexOutOfBoundsException("Index out of Range");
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
	
	public boolean equals(Object ref) {
		if (ref!=null) {
			if (this.getClass()==ref.getClass()) {
				ArrayList<E> al=(ArrayList<E>)ref;
				if (this.ct==al.size()) {
					for (int i = 0; i < ct; i++) {
						if (!get(i).equals(al.get(i))) {
							return false;
						}
					}
					return true;
				}
			}
		}
		return false;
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
	/*------------For Iterable the method*/
	public Iterator<E> iterator(){
		Itr<E> ref=new Itr<>(ar,ct);
		return ref;
	}
}

	
	
	
	









