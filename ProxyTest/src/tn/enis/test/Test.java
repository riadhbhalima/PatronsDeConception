package tn.enis.test;

import java.util.ArrayList;
import java.util.List;

interface Image {
	void displayImage();
}

class RealImage implements Image {
	private String filename;

	public RealImage(String filename) {
		this.filename = filename;
		loadImageFromDisk();
	}

	private void loadImageFromDisk() {
		System.out.println("Loading " + filename);
	}

	@Override
	public void displayImage() {
		System.out.println("Displaying " + filename);
	}
}

class ProxyImage implements Image {
	private String filename;
	private Image image;

	public ProxyImage(String filename) {
		this.filename = filename;
	}

	@Override
	public void displayImage() {
		if (image == null) {
			image = new RealImage(filename); 
		}
		image.displayImage();
	}
}

public class Test {
	public static void main(String[] args) {
		List<Image> images = new ArrayList<>();
		images.add(new ProxyImage("10MB_Photo1"));
		images.add(new ProxyImage("10MB_Photo2"));
		images.add(new ProxyImage("10MB_Photo3"));
		images.get(0).displayImage();
		images.get(1).displayImage();
		images.get(0).displayImage();// already loaded
	}
}
