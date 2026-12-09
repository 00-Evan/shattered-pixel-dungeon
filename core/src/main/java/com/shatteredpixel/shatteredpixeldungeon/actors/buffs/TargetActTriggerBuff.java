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

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.watabou.utils.Bundle;

//A buff that triggers when its target acts
// Usually it detaches, but it can also start a timer like a delayed flavourbuff, or have custom functionality

//This is useful for buffs that only want to last a very short time, or that depend on targets next action
// without having to fiddle with synchronizing between itself and the target
public class TargetActTriggerBuff extends Buff {

	{
		//if we get extra time, detach before other actors once time is up
		actPriority = Actor.HERO_PRIO+10;
	}

	private float extraTime = 0;
	private boolean extraTimeActivated = false;

	public void addExtraTime( float time ){
		extraTime = Math.max(0, time);
	}

	public void onTargetAct(){
		if (extraTimeActivated) {
			return;
		} else if (extraTime > 0){
			timeToNow();
			spend(extraTime);
			extraTimeActivated = true;
		} else {
			detach();
		}
	}

	@Override
	public boolean act() {
		if (extraTimeActivated) {
			detach();
			return true;
		} else {
			diactivate();
			return true;
		}
	}

	public float visualcooldown(){
		return cooldown(); //acts before the hero, so remove the +1
	}

	public static String EXTRA_TIME = "extra_time";
	public static String EXTRA_TIME_ACTIVATED = "using_extra_time";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(EXTRA_TIME, extraTime);
		bundle.put(EXTRA_TIME_ACTIVATED, extraTimeActivated);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		extraTime = bundle.getFloat(EXTRA_TIME);
		extraTimeActivated = bundle.getBoolean(EXTRA_TIME_ACTIVATED);
	}
}
