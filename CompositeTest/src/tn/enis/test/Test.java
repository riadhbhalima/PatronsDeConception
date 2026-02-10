package tn.enis.test;

import java.util.ArrayList;
import java.util.List;

interface AbstractFile {
	 void ls();
}

class File implements AbstractFile {
	private String fName;

	public File(String name) {
		this.fName = name;
	}

	public void ls() {
		System.out.println(fName);
	}
}

// composite
class Directory implements AbstractFile {
	private String dName;
	private List<AbstractFile> abstractFiles = new ArrayList<>();

	public Directory(String dName) {
		super();
		this.dName = dName;
	}

	public void add(AbstractFile abstractFile) {
		abstractFiles.add(abstractFile);
	}

	public void ls() {
		System.out.println(dName);
		for (int i = 0; i < abstractFiles.size(); ++i) {
			AbstractFile file = abstractFiles.get(i);
			file.ls();
		}
	}
}

class Test {

	public static void main(String[] args) {
		
		Directory d1 = new Directory("C:");
		
		File f1 = new File("Config.com");
		d1.add(f1);
		File f2 = new File("Exec.bat");
		d1.add(f2);
		File f3 = new File("Test.txt");
		d1.add(f3);
		
		Directory d2 = new Directory("tpBlb");
		d1.add(d2);
		File f21 = new File("Adapter.txt");
		d2.add(f21);
		File f22 = new File("Builder.java");
		d2.add(f22);
		File f23 = new File("Factory.jpg");
		d2.add(f23);
		
		d1.ls();
		
	}
}
