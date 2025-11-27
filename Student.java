package OOPFundamentals;


public class Student {
	String firstName;
    String lastName;
    int registration;
    int grade;
    int year;
    
    public Student(String firstName, String lastName, int registration, int grade, int year) {
	
		this.firstName = firstName;
		this.lastName = lastName;
		this.registration = registration;
		this.grade = grade;
		this.year = year;
	}
    public Student(String firstName,  int registration,  int year) {
    	this(firstName,"Por Verificar",registration,60,year);
	
	}
    public Student(String firstName,  int registration) {
    	
    	this(firstName,"Por Verificar",registration,60, 1);
	
	}

	public void printFullName(){
        System.out.println(this.firstName + " "+this.lastName );
     }

     public boolean isApproved(){
    	 return this.grade >= 60 ? true:false;
     }

     public int changeYearIfApproved(){
    	 if (this.grade >= 60) {
			this.year++;
			System.out.println("Congragulations "+this.firstName + " "+this.lastName );
		}
         return this.year;
     }
}
