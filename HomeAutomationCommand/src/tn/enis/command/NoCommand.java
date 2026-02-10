package tn.enis.command;

public class NoCommand implements Command {
	@Override
	public void execute() {
		System.out.println("Commande non programmée!");
	}

	@Override
	public void undo() {
		System.out.println("Aucune commande à annuler!");
	}
}
