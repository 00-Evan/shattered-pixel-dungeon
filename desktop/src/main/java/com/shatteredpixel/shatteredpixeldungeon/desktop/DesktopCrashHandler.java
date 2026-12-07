/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.desktop;

import com.watabou.noosa.Game;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.jar.Manifest;

public class DesktopCrashHandler implements Thread.UncaughtExceptionHandler {

	@Override
	public void uncaughtException(Thread thread, Throwable error) {

		// *** Collect initial properties ***

		String versionName = DesktopLauncher.class.getPackage().getSpecificationVersion();
		if (versionName == null) {
			versionName = System.getProperty("Specification-Version");
		}

		int versionCode;
		try {
			versionCode = Integer.parseInt(DesktopLauncher.class.getPackage().getImplementationVersion());
		} catch (NumberFormatException e) {
			versionCode = Integer.parseInt(System.getProperty("Implementation-Version"));
		}

		String appName;
		if (DesktopLauncher.class.getPackage().getSpecificationTitle() == null){
			appName = System.getProperty("Specification-Title");
		} else {
			appName = DesktopLauncher.class.getPackage().getSpecificationTitle();
		}

		String vendor = DesktopLauncher.class.getPackage().getImplementationTitle();
		if (vendor == null) {
			vendor = System.getProperty("Implementation-Title");
		}

		//fetching the email is a bit awkward as it's a non-standard property
		String devMailAddress;
		URL clsResource = DesktopLauncher.class.getResource(DesktopLauncher.class.getSimpleName() + ".class");
		if (clsResource == null || !clsResource.toString().startsWith("jar")) {
			devMailAddress = System.getProperty("Developer-Email");
		} else {
			try {
				Manifest manifest = ((JarURLConnection) clsResource.openConnection()).getManifest();
				devMailAddress = manifest.getMainAttributes().getValue("Developer-Email");
			} catch (Exception e){
				devMailAddress = "???";
			}
		}

		Game.reportException(error);

		// *** Set up String messages used in report ***

		String fullMessage;

		if (error.getMessage().contains("Couldn’t create window")){
			fullMessage = appName + " was not able to initialize its graphics display, sorry about that!\n\n" +
					"This usually happens when your graphics card has misconfigured drivers or does not support openGL 2.0+.\n\n" +
					"If you are certain the game should work on your computer, please message the developer (" + devMailAddress + "):";
		} else {
			fullMessage = appName + " has run into an error it cannot recover from and has crashed, sorry about that!\n\n" +
					"If you could, please email this error message to the developer (" + devMailAddress + "):";
		}

		String gameProperties = "Package: " + vendor;
		gameProperties += "\nVersion: " + versionName + " (" + versionCode + ")";
		gameProperties += "\nOS: " + System.getProperty("os.name");
		//more properties that you want included in the crash report can be added here
		//if necessary, these properties can be passed here using static variables

		fullMessage += "\n\n" + gameProperties;
		fullMessage += "\n" + "---------------------";

		String exceptionMsg;
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		error.printStackTrace(pw);
		pw.flush();
		exceptionMsg = sw.toString();

		//shorten/simplify exception message to make it easier to fit into a message box
		exceptionMsg = exceptionMsg.replaceAll("\\(.*:([0-9]*)\\)", "($1)");
		exceptionMsg = exceptionMsg.replace("com.shatteredpixel.shatteredpixeldungeon.", "");
		exceptionMsg = exceptionMsg.replace("com.watabou.", "");
		exceptionMsg = exceptionMsg.replace("com.badlogic.gdx.", "");
		exceptionMsg = exceptionMsg.replace("\t", "  "); //shortens length of tabs

		fullMessage += "\n" + exceptionMsg;

		int totalLines = 35;
		int lines = 5; //start with some just in case
		//trim message to fit, this does not trim the version sent in crash reports
		for (int i = 0; i < fullMessage.length(); i++){
			if (fullMessage.charAt(i) == '\n'){
				lines++;
				if (lines >= totalLines){
					fullMessage = fullMessage.substring(0, i) + "\n  ...";;
					break;
				}
			}
		}

		fullMessage += "\n\n" + "This error info has been copied to your clipboard, would you like to start writing an email to the developer now?";

		//replace ' and " with similar equivalents as tinyfd hates them for some reason
		fullMessage = fullMessage.replace('\'', '’');
		fullMessage = fullMessage.replace('"', '”');

		// *** Actual Crash UI ***

		String emailInfo = gameProperties + "\n---------------------\n" + exceptionMsg;
		StringSelection selection = new StringSelection(emailInfo);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(selection, selection);

		if (TinyFileDialogs.tinyfd_messageBox(appName + " Has Crashed!", fullMessage, "yesno", "error", false)){

			if (devMailAddress.equals("???")){
				TinyFileDialogs.tinyfd_messageBox("Error", "Dev email isn’t valid!", "ok", "error", false);
			} else {
				String subject = "Error report for " + appName;
				String body = "(Add a message describing the error here)\n\nError Info:\n" + emailInfo;

				//we have to change up a bunch of formatting to make it a valid URI. yuck.
				//this one specifically is done to body only because we DO want : signs initially
				body = body.replace(":", "%3A");

				String emailURI = "mailto:" + devMailAddress + "?subject=" + subject + "&body=" + body;

				emailURI = emailURI.replace(" ", "%20");
				emailURI = emailURI.replace("\r\n", "%0D%0A");
				emailURI = emailURI.replace("\n", "%0D%0A");
				emailURI = emailURI.replace("!", "%21");
				emailURI = emailURI.replace("$", "%24");
				emailURI = emailURI.replace("(", "%28");
				emailURI = emailURI.replace(")", "%29");
				emailURI = emailURI.replace("<", "%3C");
				emailURI = emailURI.replace(">", "%3E");
				try {
					Desktop.getDesktop().mail(new URI(emailURI));
				} catch (Exception e) {
					TinyFileDialogs.tinyfd_messageBox("Error", "Couldn’t open your email application!", "ok", "error", false);
				}
			}
		}
		System.exit(1);
	}
}
