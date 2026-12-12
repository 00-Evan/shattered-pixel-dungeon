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

package com.shatteredpixel.shatteredpixeldungeon.ui.changelist;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.ChangesScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.utils.DeviceCompat;

import java.util.ArrayList;

public class v4_X_Changes {

	public static void addAllChanges( ArrayList<ChangeInfo> changeInfos ){

		add_Coming_Soon(changeInfos);
		add_v4_0_Changes(changeInfos);
	}

	public static void add_Coming_Soon( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("Coming Soon", true, "");
		changes.hardlight(0xCCCCCC);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V074_SHPX, "Overview and ETA",
				"The next major update to Shattered will be v4.1.0! I expect this will be a quite small update, focusing mainly on being a followup to v4.0.0.\n" +
				"\n" +
				"To be honest I'm pretty wiped after v4.0 ended up taking almost 9 dang months to release after v3.3 (6 if you want to start from the last v3.3 patch), so I'm going to be taking things a bit easy for a while and don't have a specific ETA to provide.\n" +
				"\n" +
				"However, I would like to do another update in 2026, so you'll probably hear from me in another blog post with more details in the coming months.\n" +
				"\n" +
				"**November Update:** With patches for v4.0 taking longer than expected (with some new features added!) it's now looking less likely that v4.1 will release this year. You can still expect a blog post from me soon though."));

		changes.addButton( new ChangeButton( new ItemSprite(ItemSpriteSheet.ARTIFACT_KEY), "New Items",
				"In terms of new gameplay content, I expect v4.1 will focus mainly on some new additions to various item categories! I've been developing a few promising ideas on the side, and I think it's time to start implementing some of them.\n" +
				"\n" +
				"I've been inclined to do this since the success of the Skeleton Key, and realizing it was the first artifact I added in about 10 years!"));

		changes.addButton( new ChangeButton( new ItemSprite(ItemSpriteSheet.SCIMITAR), "More New Visuals",
				"Now that the in-game art overhaul project has started that will also be a focus moving forward. I can't give any guarantees, especially as the work is dependant on artists who have other projects too, but v4.1 will definitely include various new artwork. In particular I'd like to focus on general environment art, treasure rooms, and various equipment item sprites."));

		changes.addButton( new ChangeButton( ChangeIcons.V081_MISC, "Misc. Changes",
				"And of course, I expect v4.1 will include lots of little fixes an adjustments. All of the new content in v4.0 will likely get some adjustments in patches, but there will be larger changes to it that will need to be done in v4.1 instead."));

		if (DeviceCompat.isiOS() && DeviceCompat.getPlatformVersion() <= 14) {
			changes.addButton(new ChangeButton(Icons.WARNING.get(), "iOS 13 & 14 end of support",
					"Unfortunately, due to a new requirement by Apple, v4.0.0 was the the last version of Shattered compatible with iOS 12.\n" +
					"\n" +
					"iOS 13 and 14 support will also have to be dropped soon due to the same requirements, likely v4.1 and any immediate patches will be the last update for those devices."));
		}
	}

	public static void add_v4_0_Changes( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("v4.0", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("v4.0.4", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V074_SHPX, "Dev Commentary",
				"Hey Folks! With v4.0.4 I expect to finally be done patching v4.0 (unless some new major issue pops up, of course).\n" +
				"\n" +
				"These v4.0 patches ended up being much larger than expected. Similar to how v3.2 and v3.3 ended up both having lots of patches released over a longer period of time too.\n" +
				"\n" +
				"I intend for v4.1 to be a smaller update, so I hope you guys won't need to wait another 3 months for it. Expect some more info about that a bit after the new year at the latest."));

		changes.addButton( new ChangeButton( ChangeIcons.V081_MISC, Messages.get(ChangesScene.class, "misc"),
				"**-** Substantially improved Shattered's crash handling functionality on Desktop and OSS Android\n" +
				"**-** Removed the warning for Arabic being experimental. Fixes in this patch plus the time its had in public have made my confident the warning is no longer needed.\n" +
				"**-** Updated translations and translator credits\n" +
				"**-** The camera now pans to offscreen allies (and back to the hero) when giving them commands\n" +
				"**-** Rogue's shadow clone can now benefit from the projecting enchantment\n" +
				"**-** Added custom note button when examining potions/scrolls/rings on the floor\n" +
				"**-** Improved the opacity/contrast of target indicators, should be better for colorblind players\n" +
				"**-** Divination scrolls are no longer lost if there is nothing to ID\n" +
				"**-** Various internal code improvements"));

		changes.addButton( new ChangeButton( ChangeIcons.V061_BUGFIX, Messages.get(ChangesScene.class, "bugfixes"),
				"Fixed the following bugs:\n" +
				"**Caused by v4.0.3:**\n" +
				"**-** Specific cases where Arabic ligatures wouldn't render correctly\n" +
				"**-** Various cases where symbols (like ?, +, \", or ;) wouldn't render in Arabic \n" +
				"**-** Errors in Ring of Sharpshooting's description\n" +
				"**-** Various minor visual errors\n" +
				"\n" +
				"**Caused by v4.0.0:**\n" +
				"**-** Vault boss sometimes spending 1 attack on defeated targets\n" +
				"**-** Rare cases where enemies could be constantly re-corrupted\n" +
				"**-** Errors with quickslots in rankings from runs that died in the vault\n" +
				"\n" +
				"**Existed Prior to v4.0:**\n" +
				"**-** Monk's flurry of blows hitting multiple times on downed ghouls\n" +
				"**-** Cases where force cubes wouldn't trigger lethal momentum when they should\n" +
				"**-** Crystal guardians sometimes having very large amounts of haste\n" +
				"**-** Various rare crash bugs\n" +
				"**-** Various minor visual errors"));

		changes = new ChangeInfo("v4.0.3", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V081_DISPLAY_VERT, "New Features",
				"Shattered now supports a new language: **Arabic!** Because of the complexities of supporting a RTL language, Arabic is currently not fully translated and is not yet usable for playing the game normally. I expect to fix issues with it as they get identified, let me know if you see any!\n" +
				"\n" +
				"Shattered's **brightness slider** has been overhauled, and now increases (or decreases) brightness/contrast for the entire game in addition to lightening the fog of war. Previously it only lightening the fog of war.\n" +
				"\n" +
				"The OSS Android version of shattered now has a **local backup & restore system!** It was previously impossible for de-googled Android users to back up or migrate save data, as all Android OS backup/restore features are proprietary these days. Other versions of the game already have accessible save data (e.g. desktop) or existing backup solutions (e.g. Google Play, AppStore, Steam)."));

		changes.addButton( new ChangeButton( ChangeIcons.V23_ARROWS, "Many Balance Changes",
				"I was planning to make many of these balance changes in v4.1, but I've been patching v4.0 for long enough that there's plenty of gameplay data to make a bunch of changes now. Many of these changes are aimed as improving underperforming items or adjusting other mechanics.\n" +
				"\n" +
				"**Imp Quest** reward scaling is now more generous. The ability to take out higher upgraded items and unlocking the imp shop now both occur at lower levels of exploration. Taking out any item you want still requires defeating the boss however.\n" +
				"\n" +
				"**Paralysis resist** now always guarantees that a character will get to take 1 action before being able to be paralysed again.\n" +
				"\n" +
				"**Poison** has received a couple tweaks, mainly aimed at lightly nerfing venomous:\n" +
				"**- Poison** debuff now deals 1 damage for the last 3 turns of duration, up from the last 2. This means it now deals 1 dmg as many times as every other damage number.\n" +
				"**-** Non-venomous poison sources adjusted to compensate (in general they deal 1 more total dmg and last 1 more turn).\n" +
				"**-** Poison effect from mystery meat nerfed, no longer deals absurd dmg at high max HP.",

				"**- Force cube** base dmg reverted to 10-25 from 10-30, but now deals 1/2 dmg to allies and self\n" +
				"**- Holy lance** charge cost reduced to 3 from 4\n" +
				"**- Exotic Crystals** now give a 0/33/67/100% chance (based on level) to drop an extra potion or scroll each floor.\n" +
				"\n" +
				"**Rings:**\n" +
				"**- Force** soft STR scaling cap up to 20 from 18, weapon bonus dmg now applies to thrown weapons, and dmg bonus to weapons can now scale from 1-1 to 1-3 based on weapon tier. Bonus dmg to weapons now also respects weapon augment.\n" +
				"**- Sharpshooting** durability boost per level up to 25% from 20%\n" +
				"**- Might** max HP boost per level up to 5% from 3.5%\n" +
				"\n" +
				"**Artifacts:**\n" +
				"**- Sandals of Nature** now require 3/5/7 seeds to level up, down from 3/6/9\n" +
				"**- Master Thieve's Armband** now also weakens an enemy if they are surprised\n" +
				"**- Talisman of Foresight** now more responsively warns you about traps, scrying now charges faster and occurs in a larger area. Levelling up is slightly faster but less exp is gained from scanning empty spaces & traps.",

				"**Champion Enemies:**\n" +
				"**- Giant** champion % dmg reduced down to 75% from 80%\n" +
				"**- Growing** champions now power up more slowly over time, most noticeable after 2x power\n" +
				"\n" +
				"**Enchantments & Glyphs:**\n" +
				"**- Crystal** enchantment no longer destroys the weapon when it breaks, only the enchantment is lost\n" +
				"**- Viscocity** base dmg deferred up to 25% from 17%\n" +
				"**- Flow** speed boost now persists for an extra 0.25 turns per level, but speed boost is down to 2x, from 2x + 0.5x per lvl\n" +
				"**- Affection** base proc chance up to 20% from 15% and scaling increased"));

		changes.addButton( new ChangeButton( ChangeIcons.V081_MISC, Messages.get(ChangesScene.class, "misc"),
				"**-** Large enemies should no longer stand completely still when being attacked around corners\n" +
				"**-** Spinner webs are no longer impassable for large characters (they are still rooted)\n" +
				"**-** Artifacts are no longer usable in the dwarf vault, to prevent exploits\n" +
				"**-** Enemies can no longer randomly wander into shops\n" +
				"**-** Golems and phantom piranha now drop thrown weapons stuck to them when teleporting\n" +
				"**-** Summoning traps and multiplicity curse are no longer capable of spawning champion enemies\n" +
				"**-** Unstable brew no longer has a chance to trigger purity effect when thrown\n" +
				"**-** Recycle spell item now re-shows its item selector after each use\n" +
				"**-** Improved occlusion shadowing visuals around doorways\n" +
				"**-** hotkeys for selecting a particular bag now open the inventory UI if it was closed\n" +
				"**-** Slightly improved the visuals when the greater elemental spawns and swaps forms\n" +
				"**-** Removed support for iOS devices with A8- processors\n" +
				"**-** Removed 10 year old rendering optimizations that are no longer relevant\n" +
				"**-** Added 'pressing' vfx/sfx to several buttons and button-like objects that were lacking them\n" +
				"**-** Improved wording on potion of purity and parts of Imp quest\n" +
				"**-** Updated various internal code libraries"));

		changes.addButton( new ChangeButton( ChangeIcons.V061_BUGFIX, Messages.get(ChangesScene.class, "bugfixes"),
				"Fixed the following bugs:\n" +
				"**Caused by v4.0.1/v4.0.2:** \n" +
				"**-** Crystal enchantment never breaking in most cases\n" +
				"**-** Standard rooms with stronger enemies still rarely connecting to the vault entrance\n" +
				"\n" +
				"**Caused by v4.0.0:**\n" +
				"**-** Cursed wand transmutation effect applying to spirit bow or mage's staff when triggered via wondrous curse\n" +
				"**-** Rare game freezes in crystal caves quest\n" +
				"**-** Rare cases where the hero could teleport into walls\n" +
				"**-** Unstable enchant never triggering crystal\n" +
				"**-** UI not properly updating if enemies become visible because of upgrading a talent"
				,
				"**Existed Prior to v4.0:**\n" +
				"**-** Scroll of Teleportation placing the hero right next to their previous location in some cases\n" +
				"**-** Incorrect interactions between fury and time freeze or lethal momentum\n" +
				"**-** Specific errors involving Duelist's challenge ability and moving between floors\n" +
				"**-** Ripper demons not swapping targets in lots of cases where they should\n" +
				"**-** Beaming ray's distance check incorrectly interacting with stasis\n" +
				"**-** Rare quirks with hiding mimic sprites\n" +
				"**-** Rare cases of skeletons summoned by necromancers becoming visually desynced\n" +
				"**-** Very rare cases where Duelist's challenge ability wouldn't apply to all enemies\n" +
				"**-** Golems being able to teleport large characters into enclosed spaces\n" +
				"**-** Beacon of returning not blinking when it should\n" +
				"**-** Temporary strength boosts not always showing in game in progress summaries\n" +
				"**-** Various minor visual and textual errors\n" +
				"**-** Various rare crash bugs"));

		changes = new ChangeInfo("v4.0.2", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V061_BUGFIX, Messages.get(ChangesScene.class, "bugfixes"),
				"Fixed the following bugs:\n" +
				"**Caused by v4.0.1:**\n" +
				"**-** Crystal enchantment having lower durability than intended at melee weapon levels above +6\n" +
				"(it got VERY low around +10 and higher, it should now correctly cap at 30 avg uses at +6, sorry!)\n" +
				"\n" +
				"**Caused by v4.0.0:**\n" +
				"**-** Traps appearing over carpet in rare cases\n" +
				"**-** Further crashes when loading during vault boss fight\n" +
				"**-** Various rare crash bugs\n" +
				"\n" +
				"**Existed Prior to v4.0:**\n" +
				"**-** Metamorphed weapon recharging talent not applying its bonus damage correctly\n" +
				"**-** Kunai and Knives not benefitting from projectile momentum when surprise attacking\n" +
				"**-** Cursed wands of warding being limited by ward spawning rules, despite not spawning wards"));

		changes = new ChangeInfo("v4.0.1", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V40_GREATSWORD_CRYSTAL, "Enchantment Balance Changes",
				"**Crystal** weapons are weak overall currently, so I'm giving them some major buffs, especially at lower levels:\n" +
				"**-** Crystal damage bonus up to +33% from +25%\n" +
				"**-** Avg uses until breaking up to 50 at +0, from 33\n" +
				"**-** Uses until breaking steadily scale down with level, capping at 30 at +6\n" +
				"**-** The crystal bow specifically always has 50 avg uses\n" +
				"\n" +
				"Crystal thrown weapons specifically are also getting a nerf:\n" +
				"**-** Max uses until breaking for crystal thrown weapons down to 30, from 50.\n" +
				"\n" +
				"Also, three other enchantments are getting smaller boosts:\n" +
				"**- Eldritch** base proc chance up to 25% from 20%\n" +
				"**- Blooming** base avg grass created up to 1.5 from 1\n" +
				"**- Corrupting** base proc chance up to 25% from 20%"));

		changes.addButton( new ChangeButton( ChangeIcons.V33_IMP, "Vault Balance Changes",
				"I'm making some changes aimed at improving clarity and giving players a little more space to get their bearings as the quest starts:\n" +
				"\n" +
				"**-** Overhauled visuals for 'hearing' enemies outside of your view in the vault. These visuals are now much clearer, show the type of enemy, and reveal unseen tiles.\n" +
				"**-** Added an extra potion of healing to the vault that spawns near the entrance.\n" +
				"**-** Rooms near the entrance now cannot contain caves+ enemies that are awake.\n" +
				"\n" +
				"I've also softened up three standard hazard rooms:\n" +
				"**-** Slowed down the scanning speed of the sentry in the circular scan room.\n" +
				"**-** Reduced the frequency of zaps in the room with many semi-random laser sentries.\n" +
				"**-** Room of alternating fire traps now has a 1-tile safe border."));

		changes.addButton( new ChangeButton( ChangeIcons.V081_MISC, Messages.get(ChangesScene.class, "misc"),
				"**-** Added new visuals for the doors in the final vault room\n" +
				"**-** Vault boss now plays sfx when swapping forms\n" +
				"**-** Darkened new 'investigating' thought bubble to make it more distinct from 'hunting'\n" +
				"\n" +
				"**-** Slightly darkened the highlights on new runestone visuals\n" +
				"**-** Improved visuals on crystal spire when it becomes damaged\n" +
				"**-** Traps which cannot spawn in hallways now also can't spawn adjacent to each other\n" +
				"**-** Removed (hopefully) unnecessary permissions from the Android version"));

		changes.addButton( new ChangeButton( ChangeIcons.V061_BUGFIX, Messages.get(ChangesScene.class, "bugfixes"),
				"Fixed the following bugs:\n" +
				"**Caused by v4.0:**\n" +
				"**-** Incoming DOT display not showing correctly in specific cases\n" +
				"**-** Vault boss being able to spawn on top of characters\n" +
				"**-** Vault boss shocking form using direct attack more often than intended, and environment attack less often than intended\n" +
				"**-** Beacon of Returning being usable to return to the vault in specific cases\n" +
				"**-** Various rare crash bugs\n" +
				"**-** Various minor visual & textual errors\n" +
				"\n" +
				"**Existed Prior to v4.0:**\n" +
				"**-** Left stick controller inputs being eaten in various cases\n" +
				"**-** Chalice death chance display being slightly incorrect in some cases\n" +
				"**-** Scroll of retribution from unstable spellbook not triggering artifact-effects (such as priest illuminate trigger) on enemies\n" +
				"**-** Rat skull affecting levelgen in very specific cases"));

		changes = new ChangeInfo(Messages.get(ChangesScene.class, "new"), false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V074_SHPX, "Dev Commentary",
				"**-** Released September 9th, 2026\n" +
				"**-** 281 days after v3.3.0 (175 days after v3.3.8)\n" +
				"\n" +
				"Dev commentary will be added here in the future."));

		changes.addButton( new ChangeButton( ChangeIcons.V33_IMP, "New City Quest",
				"**The Ambitious Imp's quest has been totally redone, into easily the largest quest yet!**\n" +
				"\n" +
				"The Imp now tasks you with raiding an ancient dwarven vault, filled with hazards and loot! Be careful though, as you won't be able to take your gear with you! The quest includes:\n" +
				"\n" +
				"**-** A massive new sub-region roughly the size of three dungeon floors, featuring over 20 new room types!\n" +
				"**-** Three new static hazards that are integrated into ~10 of the new rooms!\n" +
				"**-** New variants of enemies ranging from the prisons to the city!\n" +
				"**-** An entire second progression experience, with easy low tier loot and well-defended high tier loot!\n" +
				"**-** A new boss that's specially designed to test the skills of vault plunderers!\n" +
				"\n" +
				"Of course, adventurers need a suitable reward ;). If you're successful in the vault, the Imp will let you take **a single item out with you!** Many items in the vault are at a similar power level to his classic reward of a highly upgraded ring, but you'll get a much bigger variety of choice. He'll also continue to set up shop later as usual."));

		changes.addButton( new ChangeButton( ChangeIcons.V40_CITY_CARPET, "New Environment Visuals!",
				"**After almost two years since I initially teased it, the first wave of visual improvements to Shattered's in-game pixel art are finally here!**\n" +
				"\n" +
				"Lots of dungeon environments have been improved or given new details by **Aleksandar Komitov**! This time around there's one important universal change and then a focus on the city region and quest rooms:\n" +
				"\n" +
				"**-** There is now shadowing where walls meet floor.\n" +
				"**-** The City now has a new kind of special floor tile.\n" +
				"**-** Carpets are now a custom visual that can be applied on top of regular tiles anywhere! They are currently only used in the dwarven city.\n" +
				"**-** Enhanced visuals at the city entrance and exit.\n" +
				"**-** Overhauled visuals for the caves quest & blacksmith.\n" +
				"**-** Overhauled Mass Grave and Ritual rooms from the prison quest.\n" +
				"**-** Improvements to sewer barrels, barricades, and city flaming pedestals.\n" +
				"\n" +
				"I expect to continue releasing waves of new art and tweaks each major update for the foreseeable future, **please let me know what you think!**"));

		changes.addButton( new ChangeButton( ChangeIcons.V40_POTION_CRIMSON, "New Consumable Item Sprites!",
				"**After almost two years since I initially teased it, the first wave of visual improvements to Shattered's in-game pixel art are finally here!**\n" +
				"\n" +
				"Most of Shattered's consumable items have been given overhauled sprites by **PumpkinVolt**! This time around we focused on consumable items, and some items directly related to those consumables. The following sprites have been redone:\n" +
				"\n" +
				"**-** Seeds, darts, potions, & elixirs/brews\n" +
				"**-** Runestones, scrolls, & spell items\n" +
				"**-** Dewdrops & petrified seed (related to seeds)\n" +
				"**-** Liquid metal & blood vial (related to potions)\n" +
				"**-** Energy crystals & exotic crystals (related to spells)\n" +
				"**-** Dwarf Tokens & other new quest items\n" +
				"\n" +
				"I expect to continue releasing waves of new art and tweaks each major update for the foreseeable future, **please let me know what you think!**"));

		changes.addButton( new ChangeButton( ChangeIcons.V40_GREATSWORD_CRYSTAL, "New Enchantments!",
				"**Four new enchantments and two new curses** have been added for weapons! Long-time players will recognize several of these as reworked enchantments that were previously removed years ago.\n" +
				"\n" +
				"**- Venomous** is a returning common enchant that can apply stacking poison on a delay.\n" +
				"**- Vorpal** is a returning uncommon enchant that can convert damage into non-stacking bleed.\n" +
				"**- Eldritch** is a returning uncommon enchant that can apply fear to all nearby enemies except your primary target.\n" +
				"**- Crystal** is a new rare enchant that boosts damage, but requires you to work around limited durability.\n" +
				"**- Pressurized** is a new curse that can create a geyser of water, pushing both you and enemies away.\n" +
				"**- Wondrous** is a new curse that can trigger random cursed wand effects."));

		changes.addButton( new ChangeButton( ChangeIcons.V13_BUFF_AGGRESSION, "Swarm Intelligence Overhaul",
				"The swarm intelligence challenge is getting adjustments to improve counterplay and consistency.\n" +
				"\n" +
				"Prior to v4.0 swarm triggered with a static 8 tiles of range only when an enemy initially noticed you. Experienced players found a bunch of ways to avoid triggering the effect entirely though.\n" +
				"\n" +
				"The challenge is being adjusted to now trigger constantly whenever an enemy sees you, but with a range of only 2 tiles that increases up to 12 over time. Breaking sight in any way, even for a moment, resets this range. This way tricksy gameplay is still rewarded, but in a way that's more visible and easy to access.\n" +
				"\n" +
				"A visual buff has also been added that shows you the current alert range."));

		changes.addButton( new ChangeButton( ChangeIcons.V40_VAULTSKELE_INVESTIGATING, "New Enemy AI",
				"As part of the new vault quest, I've added a separate style of enemy behaviour that's meant to work with stealth gameplay! Enemies using this AI mode have these differences:\n" +
				"\n" +
				"**-** Nearby enemy movement can be seen through walls.\n" +
				"**- Sleeping** enemies have reduced detection range.\n" +
				"**- Wandering** enemies patrol pre-set routes and have a sharply reduced detection range behind themselves if they are moving.\n" +
				"**- Investigating** is a new AI state that exists between wandering/sleeping and attacking. Investigating enemies will move toward you, but don't attack until they detect you again. Investigating enemies can lose sight of the player easily, so ducking behind doors or corners is very effective.\n" +
				"**-** If an enemy is attacked, they skip investigating and immediately start retaliating, just like normal.\n" +
				"\n" +
				"Currently this new AI mode is only used in the new vault quest, all other enemies in the dungeon should be unchanged."));

		changes = new ChangeInfo(Messages.get(ChangesScene.class, "changes"), false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V075_LONGSWORD_CORRUPTING, "Existing Enchant Changes",
				"With new enchantments being added, I've also taken the opportunity to improve on some quirks relating to existing enchants:\n" +
				"\n" +
				"**- Kinetic** conserved damage is no longer lost (but still isn't increased) if the hit from kinetic is cancelled due to the enemy first dying to another on-hit effect (e.g. smite)\n" +
				"**- Corrupting** can now apply if ANY part of the corrupting hit kills (e.g. smite), not just the hit from the corrupting weapon itself.\n" +
				"**- Grim** now triggers more consistently if extra damage (e.g. smite, holy weapon) applies before the hit from the grim weapon itself."));

		changes.addButton( new ChangeButton( ChangeIcons.V40_CHANGES, "Changes Screen Adjustments",
				"With another major release coming to Shattered, I've decided to look back and make a few adjustments to spruce up the changes screen.\n" +
				"\n" +
				"**-** Changes screen is now split into post-release (v1.0+) and pre-release (v0.9.3-), this gives enough space for tabs for each major version (with v0.5 and older still grouped together)\n" +
				"**-** Change screen icons now use historical visuals that are accurate to the update being covered. I felt this change was especially important now that we're starting a big in-game art expansion.\n" +
				"**-** Added change history for the original Pixel Dungeon at the end of the list. This includes original comments made by Watabou for each update!"));

		changes.addButton( new ChangeButton( ChangeIcons.V081_MISC, Messages.get(ChangesScene.class, "misc"),
				"**Highlights:**\n" +
				"**-** Health bars now visually darken to show the total amount of incoming damage over time\n" +
				"**-** Targeted cell VFX for incoming enemy attacks now persist until the attack occurs\n" +
				"**-** Added better support for 3rd party Android appstores that handle updates themselves\n" +
				"**-** Various internal code improvements to music playback, should reduce stuttering/glitching\n" +
				"**-** Defeating the caves quest boss now shows a 'boss beaten' slain\n" +
				"**-** Made UI/UX improvements to stone of augmentation\n" +
				"**-** Lowered the ( and ) symbols in pixel font for better consistency with regular fonts. Makes for better text emotes too ;)\n" +
				"\n" +
				"**Other:**\n" +
				"**-** Updated credits based on new artist contributions\n" +
				"**-** Alchemy and well water VFX are now visible in the fog of war\n" +
				"**-** Items are now pushed out of doors that become locked by bosses\n" +
				"**-** Dropped support for savegames prior to v3.1.1 \n" +
				"**-** Performance improvements to blue 'checked cell' visuals, red targeted cell indicators, and skeleton key spectral walls.\n" +
				"**-** Updated various code dependencies"));

		changes.addButton( new ChangeButton( ChangeIcons.V061_BUGFIX, Messages.get(ChangesScene.class, "bugfixes"),
				"Fixed the following bugs:\n" +
				"**Highlights:**\n" +
				"**-** Cases where necromancer skeleton visuals could become desynced from their actual location\n" +
				"**-** Specific cases where generating extra artifacts (e.g. via wealth farming) could affect ring generation in later depths.\n" +
				"**-** Blood vial causing healing effects to stack when they shouldn't\n" +
				"**-** Mossy clump changing level shape for runs on the same seed"
				,
				"**Effects:**\n" +
				"**-** Damage from Radiance's illuminate proc not counting as magical\n" +
				"**-** Battlemage's wand of lightning effect lasting for less time than intended\n" +
				"**-** Champion's second weapon not being counted as equipped by some effects\n" +
				"**-** Partial damage buildup from Corruption being lost on save/load\n" +
				"**-** Telefrag ability not interacting properly with some on-kill effects\n" +
				"**-** Spectral walls from skeleton key using the wrong vfx on boss floors\n" +
				"**-** Duelist's feint ability awakening sleeping enemies nearby\n" +
				"**-** Combo parry into riposte move setting combo time to 5 when it was previously higher\n" +
				"**-** Empowered clobber triggering at 6 combo instead of 7"
				,
				"**Items:**\n" +
				"**-** Helpful darts triggering on-hit fx on allies since v3.3.5\n" +
				"**-** Weapon state becoming bugged if the rapier's lunge attack failed to find a target\n" +
				"**-** VFX from flow and swiftness glyph being visible in the fog of war\n" +
				"**-** Specific cases where enchantment changes could be reverted on thrown weapons\n" +
				"**-** Wild magic zapping with more wands than intended in some cases\n" +
				"**-** Value of elixir of honeyed healing not scaling properly with quantity\n" +
				"**-** Skeleton key not pushing enemies behind doors it locked in some cases\n" +
				"**-** Lost backpack item being usable to manipulate item stacks in shops\n" +
				"**-** Potions counting as being used when they splash harmlessly\n" +
				"**-** Fireblast applying paralysis to downed ghouls"
				,
				"**Enemies:**\n" +
				"**-** Enemies converted to allies not granting xp or items in specific cases\n" +
				"**-** Specific cases where electricity VFX would not appear in the DM-300 fight\n" +
				"**-** Specific cases where crystal guardians could get infinite haste\n" +
				"**-** Necromancers being a bit too eager to teleport their skeletons in some cases\n" +
				"**-** Various cases where chasms could cause enemy deaths to trigger twice\n" +
				"**-** Assassination and combined lethality not working on armored brutes\n" +
				"**-** Death by shocking elemental damage not counting as death by enemy magic\n" +
				"**-** Enemies with corrupting weapons turning other enemies into allies"
				,
				"**Misc.:**\n" +
				"**-** Exploit allowing players to be at a floor entrance when ascending to it, instead of exit\n" +
				"**-** Specific cases where the player could jump into chasm on floor 26\n" +
				"**-** Large bosses appearing outside the bounds of desktop boss HP bar\n" +
				"**-** Windows made by right clicking or middle clicking not centering on inventory pane when they should\n" +
				"**-** Incorrect text relating to potions of healing or waterskin in hero epitaphs\n" +
				"**-** Unequipped ring of force being usable via quickslot by Duelist\n" +
				"**-** Various rare and minor bugs in level generation\n" +
				"**-** Various minor visual and textual errors\n" +
				"**-** Various rare crash bugs"));

		changes = new ChangeInfo(Messages.get(ChangesScene.class, "buffs"), false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V14_SANDALS, "Item Buffs",
				"While v4.0 is mainly focused on new content, there are a few balance changes I'm making as well. Several items are getting some boosts:\n" +
				"\n" +
				"**- Force Cube** base damage up to 10-30 from 10-25\n" +
				"\n" +
				"**- Footwear of Nature** charge speed scaling with level increased, up to +50% at +10\n" +
				"**- Dried Rose** ghost HP up to 40+10*lvl, from 20+8*lvl, and ghost damage now scales with strength, just like the hero\n" +
				"**- Master Thieves' Armband** charge speed now scales with level, up to +50% at +10\n" +
				"\n" +
				"**- Exotic Crystals** conversion chance up to 20% per level, from 12.5%\n" +
				"**- Chaotic Censer** is now much more likely to spew gasses that actually harm the enemy"));

		changes.addButton( new ChangeButton( ChangeIcons.V40_COMBO_STRIKE, "Talent/Ability Buffs",
				"A couple of abilities/talents are also getting buffs:\n" +
				"\n" +
				"**- Combo Strike** Duelist ability now grants 15 turns of duration on-kill, just like Gladiator's combo\n" +
				"**- Feint** armor ability base cost decreased to 35 from 50 (cost swapped with challenge)"));

		changes = new ChangeInfo(Messages.get(ChangesScene.class, "nerfs"), false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton( ChangeIcons.V40_STONE_AGGRESSION, "Item Nerfs",
				"A few items were also showing as quite strong and are getting scaled back a bit.\n" +
				"\n" +
				"Most notably, I'm returning runestones of aggression back to their pre-v1.0 behaviour vs. bosses. In retrospect, while I do want them to be usable to redirect aggression during boss fights, letting them apply directly to bosses was a mistake. You can still use aggro stones on boss minions to take aggression off yourself during boss fights, and everything ganging up on one minion is a more suitable scaled-back version of the scroll of rage effect.\n" +
				"\n" +
				"**- Stone of Aggression** can no longer be directly applied to bosses\n" +
				"**- Ring of Haste** speed boost per level down to +15%, from +17.5%\n" +
				"**- Spyglass** downside made more significant, bonus item opacity down to 10% from 15%"));

		changes.addButton( new ChangeButton( ChangeIcons.V40_BARKSKIN, "Talent/Ability Nerfs",
				"A few targeted nerfs/adjustments to hero abilities or talents. Some of these are general and some are aimed at preventing cheese in the early stages of the new quest:\n" +
				"\n" +
				"These changes are general (although barkskin was also far too strong in the vault):\n" +
				"**- Barkskin** talent no longer triggers from furrowed grass, but does now trigger from plants\n" +
				"**- Barkskin** talent amount per level reduced to 33% of hero level, from 50%\n" +
				"**- Challenge** armor ability base cost increased to 50 from 35 (cost swapped with feint)\n" +
				"\n" +
				"These adjustments are aimed at the new vault area specifically:\n" +
				"**- Hold Fast** talent now requires the Warrior's seal, or has a cap based on worn armor if used by other heroes\n" +
				"**- Monk** no longer retains energy over revives or entry into the vault"));

	}

}
