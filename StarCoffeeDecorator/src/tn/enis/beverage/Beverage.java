package tn.enis.beverage;

public abstract class Beverage {
	protected float prix;
	protected String description;

	public Beverage(float prix, String description) {
		super();
		this.prix = prix;
		this.description = description;
	}

	public float cost() {
		return prix;
	}

	public String getDescription() {
		return description;
	}

}
