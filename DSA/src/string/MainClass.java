package string;

class StringArray{
	
	String[] arr;
	
	StringArray(int size){
		arr=new String[size];
	}
	
	public  void insertToArray(int index,String value) {
	try {
		if(arr[index]==null) {
			arr[index]=value;
		}else {
			System.out.println("Cell  is already filled");
		}
	}
	catch (Exception e) {
	System.out.println("Invalid index");
	}
	}
	
	public void traverse() {
		for(String s:arr) {
			System.out.print(s+" ");
		}
	}
	
	public void linearSearch(String value) {
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i].equals(value)) {
				System.out.println("Value present at index "+i);
				return;
			}
		}
		System.out.println("Value not found");
	}
	
	public void SearchByIndex(int index) {
		
		try {
		if(arr[index]!=null) {
			System.out.println("value at index "+index+" is "+arr[index]);
		}else {
			System.out.println("Array is empty");
		}
		}
		catch (Exception e) {
			System.out.println("Invalid index");
		}
	}
	
	public void deleteByValue(String value) {
		
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i].equals(value)) {
				arr[i]=null;
				return;
			}
		}
		System.out.println("Value not found");
	}
	
	public void deleteByIndex(int index) {
		try {
			if(arr[index]!=null) {
				arr[index]=null;
			}
			else {
				System.out.println("Array is empty");
			}
		} catch (Exception e) {
			System.out.println("Invalid index");
		} 
	}
}

public class MainClass {

	public static void main(String[] args) {
		
		StringArray strArr= new StringArray(5);
		System.out.println("insert");
		strArr.insertToArray(0,"hiii");
		strArr.insertToArray(1,"hello");
		strArr.insertToArray(2,"how ");
		strArr.insertToArray(3,"are");
		strArr.insertToArray(4,"you");
		
		System.out.println("travese");
		strArr.traverse();
		
		System.out.println("\nRe initialize");
		strArr.insertToArray(0,"bye");
		
//		linearSearch
		System.out.println("linear search");
		strArr.linearSearch("hello");
		strArr.linearSearch("bye");
		
		//index serch
		System.out.println("Search by index");
		strArr.SearchByIndex(0);
		strArr.SearchByIndex(7);
		
		System.out.println("delete by value");
		strArr.deleteByValue("hi");
		strArr.traverse();
		
		System.out.println("\nDelete by index");
		strArr.deleteByIndex(3);
		strArr.traverse();
	}
	
}
