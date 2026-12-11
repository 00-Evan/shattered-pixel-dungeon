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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.watabou.noosa.Image;
import com.watabou.noosa.TextureFilm;

public class BuffIcon extends Image {

	private static TextureFilm smallFilm;
	private static TextureFilm smallCustFilm;
	private static final int SML_SIZE = 7;

	private static TextureFilm largeFilm;
	private static TextureFilm largeCustFilm;
	private static final int LRG_SIZE = 16;

	private final boolean large;

	public BuffIcon(Buff buff, boolean large){
		super();
		if (buff.icon() < BuffIndicator.CUSTOM_THRESHOLD){
			texture(large ? Assets.Interfaces.BUFFS_LARGE : Assets.Interfaces.BUFFS_SMALL );
		} else {
			texture(large ? Assets.Custom.BUFFS_LARGE_CUSTOM : Assets.Custom.BUFFS_SMALL_CUSTOM );
		}
		this.large = large;
		refresh(buff);
	}

	public BuffIcon(int icon, boolean large){
		super();
		if (icon < BuffIndicator.CUSTOM_THRESHOLD){
			texture(large ? Assets.Interfaces.BUFFS_LARGE : Assets.Interfaces.BUFFS_SMALL );
		} else {
			texture(large ? Assets.Custom.BUFFS_LARGE_CUSTOM : Assets.Custom.BUFFS_SMALL_CUSTOM );
		}
		this.large = large;
		refresh(icon);
	}

	public void refresh(Buff buff){
		refresh(buff.icon());
		buff.tintIcon(this);
	}

	public void refresh(int icon){
		if (large){
			if (icon < BuffIndicator.CUSTOM_THRESHOLD){
				if (largeFilm == null) largeFilm = new TextureFilm(texture, LRG_SIZE, LRG_SIZE);
				frame(largeFilm.get(icon));
			} else {
				if (largeCustFilm == null) largeCustFilm = new TextureFilm(texture, LRG_SIZE, LRG_SIZE);
				frame(largeCustFilm.get(icon-BuffIndicator.CUSTOM_THRESHOLD));
			}
		} else {
			if (icon < BuffIndicator.CUSTOM_THRESHOLD){
				if (smallFilm == null ) smallFilm = new TextureFilm(texture, SML_SIZE, SML_SIZE);
				frame(smallFilm.get(icon));
			} else {
				if (smallCustFilm == null ) smallCustFilm = new TextureFilm(texture, SML_SIZE, SML_SIZE);
				frame(smallCustFilm.get(icon-BuffIndicator.CUSTOM_THRESHOLD));
			}
		}
	}

}
