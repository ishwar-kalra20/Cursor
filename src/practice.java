import java.security.AlgorithmConstraints;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class practice {
	
//	static class Demo{
//		void ishwar(){
//			System.out.println("Ishwar here");
//		}
//	}
public static void main(String []args){
	
	
//	Demo d=new Demo();
//	d.ishwar();
	Vector <String>a=new Vector();
	a.add("Red");
	a.add("Blue");
	a.add("Green");
	a.add("Orange");
	a.add("Yellow");
//	for(String al : a){
//		System.out.println("welcome "+al.toUpperCase());
//	}
//	Iterator i=a.iterator();
//	System.out.println("Forward only");
//	while(i.hasNext()){
//		System.out.println("welcome "+i.next());
//	}
//	ListIterator i=a.listIterator();
//	System.out.println("Forward");
//	while(i.hasNext()){
//		System.out.println("Welcome "+i.next());
//	}
//	ListIterator i=a.listIterator();
//	System.out.println("Previous");
//	while(i.hasPrevious()()){
//		System.out.println("Welcome "+i.next());
//}
	Enumeration i=a.elements();
	
		while(i.hasMoreElements()){
			System.out.println("Welcome "+i.nextElement());
		}
}
}