public class MarksAndGrade 
{
public static void main(String[] args) 
{
int s1 = 80;
int s2 = 70;
int s3 = 90;

int total = s1 + s2 + s3;
int average = total / 3;

System.out.println("Subject 1: " + s1);
System.out.println("Subject 2: " + s2);
System.out.println("Subject 3: " + s3);
System.out.println("Total Marks: " + total);
System.out.println("Average: " + average);

if (average >= 80) 
{
System.out.println("Grade: A");
}
else if (average >= 60) 
{
        
System.out.println("Grade: B");
} 
else if (average >= 35) 
{
System.out.println("Grade: C");
} else 
{
System.out.println("Grade: Fail");
}
}
}

