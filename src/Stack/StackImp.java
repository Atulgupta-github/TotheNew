package Stack;

public class StackImp {

	public static void main(String [] args) {
		
	}
}

class Stack{
	int arr[];
	int top;
	int cap;
	Stack(int c){
		arr = new int[c];
		cap=c;
		top=-1;
	}
	
	void push(int a) {
		top++;
		arr[top]=a;
	}
	
	int pop() {
		int temp =arr[top];
		top--;
		return temp;
	}
	
	int peek() {
		return arr[top];
	}
	
	boolean isEmpty() {
		return top==-1;
	}
	
	int size() {
		return top+1;
	}
}