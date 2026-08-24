package Codechum.InheritanceException.StudentAge;

class Student {
    protected int age;
    
    public void setAge(int age) throws InvalidAgeException {
        if (age < 5 || age > 100) {
            throw new InvalidAgeException("Age must be between 5 and 100.");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}