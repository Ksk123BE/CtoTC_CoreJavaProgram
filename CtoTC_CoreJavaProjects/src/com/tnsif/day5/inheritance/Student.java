package com.tnsif.day5.inheritance;
public class Student extends College{
		private int sid;
		private String sname;
		private String course;
		public Student(String collegeName, String location, int sid, String sname,String course) {
			super(collegeName,location);
			this.sid = sid;
			this.sname = sname;
			this.course = course;
		}
		public int getSid() {
			return sid;
		}
		public void setSid(int sid) {
			this.sid=sid;
		}
		public String getSname() {
			return sname;
		}
		public void setSname(String sname) {
			this.sname = sname;
		}
		public String getCourse() {
			return course;
		}
		public void setCourse(String course) {
			this.course = course;
		}
		@Override
		public String toString() {
			return "Student ["
					+ "Id=" + sid + "," 
					+"Name=" + sname +","
					+"Course=" + course +","
					+"Collegename="+super.getCollegeName()+","
					+"Location="+super.getLocation()+"]";
		
		
	}

}
