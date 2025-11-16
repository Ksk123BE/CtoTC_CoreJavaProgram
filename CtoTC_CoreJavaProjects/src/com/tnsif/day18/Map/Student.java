package com.tnsif.day18.Map;
public class Student implements Comparable<Student> {

    private int rollNo;
    private String name;
    private float per;

    public Student(int rollNo, String name, float per) {
        this.rollNo = rollNo;
        this.name = name;
        this.per = per;
    }

    public Student() {}

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPer() {
        return per;
    }

    public void setPer(float per) {
        this.per = per;
    }

    @Override
    public String toString() {
        return "Student [rollNo=" + rollNo + ", name=" + name + ", per=" + per + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;

        result = prime * result * (int) per + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;

        Student other = (Student) obj;

        if (rollNo != other.rollNo)
            return false;

        if (name == null)
            return other.name == null;
        else
            return name.equals(other.name);
    }

    @Override
    public int compareTo(Student s2) {
        // Compare by name (string)
        return this.name.compareTo(s2.name);

        // OR if you want to sort by roll number:
        // return Integer.compare(this.rollNo, s2.rollNo);
    }

}
