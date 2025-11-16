package com.tnsif.day5.inheritance;

public class College {
		private String collegeName;
		private String location;//getter and setter // str()
		public College(String collegeName, String location)
		{
			this.collegeName=collegeName;
			this.location=location;
		}
		public String getCollegeName() {
			return collegeName;
		}
		public void setCollegeName(String collegeName) {
			this.collegeName = collegeName;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public void displayInfo() {
			System.out.println("College Name:"+collegeName);
			System.out.println("Location:"+location);
			
		}
		@Override
		public String toString() {
			return "College [CollegeName=" + collegeName + ", Location=" + location + "]";
		}
		
	}
