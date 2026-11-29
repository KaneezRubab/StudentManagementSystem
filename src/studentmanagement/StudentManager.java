package studentmanagement;
	

	public class StudentManager implements RecordOperations {

	    @Override
	    public void addStudents() {
	        Main.addStudent();
	    }

	    @Override
	    public void viewStudents() {
	        Main.viewStudents();
	    }

	    @Override
	    public void searchStudents() {
	        Main.searchStudent();
	    }

	    @Override
	    public void updateStudents() {
	        Main.updateStudent();
	    }

	    @Override
	    public void deleteStudents() {
	        Main.deleteStudent();
	    }
	    
	    @Override
	    public void deleteAllStudent(){
	    	Main.deleteAllStudents();
	    }
	}


