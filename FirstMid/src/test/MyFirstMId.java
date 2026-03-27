package test;

public class MyFirstMId {

	public static void main(String[] args) {
		System.out.println("STUDENT GRADE");
		int mark=93;
	
		if(mark <40)
		{
			System.out.println("The Student Grade is F");
		}
		else if(mark>=40 && mark==50)
		{
			System.out.println("The Student grade is E");
		}
		else if(mark>50 && mark==60)
		{
			System.out.println("The Student Grade is D");
		}
		else if(mark>60 && mark==70)
		{
			System.out.println("The Student Grade is C");
		}
		else if(mark>70 && mark==80)
		{
			System.out.println("The Student Grade is B");
		}
		else if(mark>80 && mark<90)
		{
			System.out.println("The Student Grade is A");
		}
		else if(mark>=90) {
			System.out.println("The Student Grade is S");
		}

	}

}
