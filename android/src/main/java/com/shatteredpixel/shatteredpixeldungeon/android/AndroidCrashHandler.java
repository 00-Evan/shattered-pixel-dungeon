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

package com.shatteredpixel.shatteredpixeldungeon.android;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.PrintWriter;
import java.io.StringWriter;

//Custom activity to more gracefully handle crashes, especially when crash reporting isn't available
//Several aspects of this implementation used jorexdeveloper's Android-EH library as a reference:
//https://github.com/jorexdeveloper/android-eh/
public class AndroidCrashHandler extends Activity {

	public static final String EXCEPTION = "exception";

	public static final String TYPE = "type";
	public static final int TYPE_CRASH = 0;
	public static final int TYPE_NATIVES = 1;

	@SuppressLint("SetTextI18n")
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);

		// *** Collect initial properties ***

		String versionName;
		try {
			versionName = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
		} catch (PackageManager.NameNotFoundException e) {
			versionName = "???";
		}

		int versionCode;
		try {
			versionCode = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
		} catch (PackageManager.NameNotFoundException e) {
			versionCode = 0;
		}

		String installer;
		try {
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R){
				installer = getPackageManager().getInstallSourceInfo(getPackageName()).getInstallingPackageName();
			} else {
				installer = getPackageManager().getInstallerPackageName(getPackageName());
			}
			if (installer == null) installer = "???";
		} catch (Exception e) {
			installer = "???";
		}

		String appName = this.getApplicationInfo().nonLocalizedLabel.toString();
		String devMailAddress = com.shatteredpixel.shatteredpixeldungeon.android.BuildConfig.EMAIL;

		Throwable error = (Throwable) getIntent().getSerializableExtra(EXCEPTION);

		int type = getIntent().getIntExtra(TYPE, 0);

		// *** Set up String messages used in report ***

		String fullMessage;
		if (type == TYPE_CRASH) {
			fullMessage = appName + " has run into an error it cannot recover from and has crashed, sorry about that!\n\n" +
					"If you could, please email this error message to the developer (" + devMailAddress + "):";
		} else { //type == TYPE_NATIVES
			fullMessage = appName + " failed to access some of its internal code and cannot start!\n\n" +
					"Try downloading the game from an official source if you haven't already.\n" +
					"If you're sure you have, you can email this error message to the developer (" + devMailAddress + "):";
		}

		String gameProperties = "Package: " + getPackageName();
		gameProperties += "\nVersion: " + versionName + " (" + versionCode + ")";
		gameProperties += "\nDevice: " + Build.MODEL;
		gameProperties += " / Installer: " + installer;
		//more properties that you want included in the crash report can be added here
		//if necessary, these properties can be passed with Intent extras like error and type

		fullMessage += "\n\n" + gameProperties;
		fullMessage += "\n" + "---------------------";

		String exceptionMsg;
		if (error == null){
			exceptionMsg = "Null Exception, no stack trace available.";
		} else if (type == TYPE_CRASH) {
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			error.printStackTrace(pw);
			pw.flush();
			exceptionMsg = sw.toString();
		} else { //type == TYPE_NATIVES
			Throwable next = error.getCause();
			while (next != null){
				error = next;
				next = error.getCause();
			}
			exceptionMsg = error.getMessage();
		}

		//Note that Android R8 optimizations will mess with line numbers here
		// consider disabling R8 if you depend on line numbers here

		//shorten/simplify exception message to make it easier to fit
		exceptionMsg = exceptionMsg.replaceAll("\\(.*:([0-9]*)\\)", "($1)");
		exceptionMsg = exceptionMsg.replace("com.shatteredpixel.shatteredpixeldungeon.", "");
		exceptionMsg = exceptionMsg.replace("com.watabou.", "");
		exceptionMsg = exceptionMsg.replace("com.badlogic.gdx.", "");
		exceptionMsg = exceptionMsg.replace("\t", "  "); //shortens length of tabs

		fullMessage += "\n" + exceptionMsg;

		// *** Set up actual Crash UI ***

		DisplayMetrics displayMetrics = new DisplayMetrics();
		getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
		boolean landScape = displayMetrics.widthPixels > displayMetrics.heightPixels;

		Typeface font = Typeface.createFromAsset(getAssets(), "fonts/pixel_font.ttf");

		int totalLines = (int)((displayMetrics.heightPixels/displayMetrics.density)/20);

		int lines = landScape ? 5 : 10; //start with some just in case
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

		TextView text = new TextView(this);
		text.setText(fullMessage);
		text.setTextSize(16);
		if (landScape) {
			text.setMaxWidth(displayMetrics.widthPixels - 200);
		} else {
			text.setMaxHeight(displayMetrics.heightPixels - 100);
		}
		text.setTypeface(font);
		text.setGravity(Gravity.CENTER_VERTICAL);
		text.setPadding(20, 20, 20, 20);

		String emailInfo = gameProperties + "\n---------------------\n" + exceptionMsg;

		Button email = new Button(this);
		email.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				Intent intent = new Intent(Intent.ACTION_SENDTO);
				intent.setData(Uri.parse("mailto:"));
				intent.putExtra(Intent.EXTRA_EMAIL, devMailAddress);
				String subject = "Error report for " + appName;
				intent.putExtra(Intent.EXTRA_TITLE, subject);
				intent.putExtra(Intent.EXTRA_SUBJECT, subject);
				intent.putExtra(Intent.EXTRA_TEXT, "<Add a message describing the error here>\n\nError Info:\n" + emailInfo);
				startActivity(Intent.createChooser(intent, "Send log to developers with..."));
				finish();
			}
		});
		email.setText("Start Email");
		email.setTextSize(20);
		email.setTypeface(font);
		email.setGravity(Gravity.CENTER);
		email.setPadding(25, 25, 25, 25);

		Button copy = new Button(this);
		copy.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				ClipboardManager clipBoard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
				if (clipBoard != null) {
					clipBoard.setText(emailInfo);
					Toast.makeText(AndroidCrashHandler.this, "Error info copied!", Toast.LENGTH_SHORT).show();
				} else {
					Toast.makeText(AndroidCrashHandler.this, "Error!", Toast.LENGTH_SHORT).show();
				}
			}
		});
		copy.setText("Copy Error");
		copy.setTextSize(20);
		copy.setTypeface(font);
		copy.setGravity(Gravity.CENTER);
		copy.setPadding(25, 25, 25, 25);

		Button close = new Button(this);
		close.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				finish();
			}
		});
		close.setText("Close App");
		close.setTextSize(20);
		close.setTypeface(font);
		close.setGravity(Gravity.CENTER);
		close.setPadding(25, 25, 25, 25);

		LinearLayout primaryLayout = new LinearLayout(this);
		primaryLayout.setOrientation(landScape ? LinearLayout.HORIZONTAL : LinearLayout.VERTICAL);
		primaryLayout.setGravity(Gravity.CENTER);
		primaryLayout.addView(text);

		LinearLayout buttonLayout = new LinearLayout(this);
		buttonLayout.setOrientation(landScape ? LinearLayout.VERTICAL : LinearLayout.HORIZONTAL);
		buttonLayout.setGravity(Gravity.CENTER);
		primaryLayout.addView(buttonLayout);

		buttonLayout.addView(email);
		buttonLayout.addView(copy);
		buttonLayout.addView(close);
		setContentView(primaryLayout);

	}

}
