package tn.enis.test;

import tn.enis.command.Command;
import tn.enis.command.GarageDoorCloseCommand;
import tn.enis.command.GarageDoorOpenCommand;
import tn.enis.command.LightOffCommand;
import tn.enis.command.LightOnCommand;
import tn.enis.command.MacroCommand;
import tn.enis.command.StereoOffCommand;
import tn.enis.command.StereoOnWithCDCommand;
import tn.enis.invoker.RemoteControl;
import tn.enis.receiver.GarageDoor;
import tn.enis.receiver.Light;
import tn.enis.receiver.Stereo;

public class RemoteLoader {
	public static void main(String[] arg) {
		RemoteControl remoteControl = new RemoteControl();
		System.out.println("+++++++++++++++++++");
		remoteControl.undoButtonWasPressed();
		System.out.println("+++++++++++++++++++");
		Light livingRoomLight = new Light();
		LightOnCommand livingRoomLightOnCommand = new LightOnCommand(livingRoomLight);
		LightOffCommand livingRoomLightOffCommand = new LightOffCommand(livingRoomLight);
		remoteControl.setCommand(0, livingRoomLightOnCommand, livingRoomLightOffCommand);
		remoteControl.onButtonWasPressed(0);
		System.out.println("+++++++++++++++++++");
		remoteControl.undoButtonWasPressed();
		System.out.println("+++++++++++++++++++");
		remoteControl.offButtonWasPressed(0);
		System.out.println("-----------------");
		Stereo stereo = new Stereo();
		StereoOnWithCDCommand stereoOnWithCDCommand = new StereoOnWithCDCommand(stereo);
		StereoOffCommand stereoOffCommand = new StereoOffCommand(stereo);
		remoteControl.setCommand(1, stereoOnWithCDCommand, stereoOffCommand);
		remoteControl.onButtonWasPressed(1);
		remoteControl.offButtonWasPressed(1);
		System.out.println("-----------------");
		GarageDoor garageDoor = new GarageDoor();
		GarageDoorOpenCommand garageOpen = new GarageDoorOpenCommand(garageDoor);
		GarageDoorCloseCommand garageClose = new GarageDoorCloseCommand(garageDoor);
		remoteControl.setCommand(2, garageOpen, garageClose);
		remoteControl.onButtonWasPressed(2);
		remoteControl.offButtonWasPressed(2);
		System.out.println("+++++++++++++++++++");
		remoteControl.undoButtonWasPressed();
		System.out.println("+++++++++++++++++++");
		
		remoteControl.onButtonWasPressed(5);
		
		System.out.println("***********************************");
		Command [] on = {livingRoomLightOnCommand, stereoOnWithCDCommand, garageOpen};
		Command [] off = {livingRoomLightOffCommand, stereoOffCommand, garageClose};

		MacroCommand onMacro= new MacroCommand(on);
		MacroCommand offMacro= new MacroCommand(off);
		
		remoteControl.setCommand(3, onMacro, offMacro);

		System.out.println("Macro On----------------------------------");
		remoteControl.onButtonWasPressed(3);
		System.out.println("Macro Off----------------------------------s");
		remoteControl.offButtonWasPressed(3);
		
		System.out.println("+++++++++++++++++++");
		remoteControl.undoButtonWasPressed();
		System.out.println("+++++++++++++++++++");
		
		
		System.out.println(remoteControl.toString());
	}

}
