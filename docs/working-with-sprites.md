(Last Updated December 2026)

Shattered has a number of visual assets that you will probably want to modify or extend when adding or changing content. Most visual assets are declared in [Assets.java](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/Assets.java) and stored in the [assets](../core/src/main/assets/) folder.

## Image Editing Tools

I use the [GNU Image Manipulation Program](https://www.gimp.org/), though any image editing tool will likely work just fine.

Other good examples are Aesprite, Paint.net, or Photoshop of course.

For the most part editing Shattered sprites is like editing any other image file, but two notes:
- Shattered's image assets are compressed to save storage space. This is a fairly small optimization you don't really need to worry about. However, some editors (such as GNU Image Manipulation Program) will open some assets in an indexed or greyscale mode by default, you almost certainely want to change the color mode to full RGB before editing.
- Many of Shattered's visual assets are in 'spritesheets', and displaying a visual grid can be very helpful when adding or editing them. Different sheets can have different grid sizes, but 16x16 is most common. For example, [here is how to configure the grid in the GNU Image Manipulation Program](https://docs.gimp.org/3.0/en/gimp-image-configure-grid.html).

## Extending Spritesheets

While editing Shattered's spritesheets is no more complicated than editing any other spritesheet, several core spritesheets are likely to change in Shattered updates, and merging those changes can be a pain.

To make this easier, many common spritesheets include a second, 'custom' version. This way you can add new visuals to a separate file that I will never edit, making merging changes much easier.

Each of these spritesheet types come with some simple instructions in the code for how to make use of this:
  - [Items](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/sprites/ItemSpriteSheet.java) (and Item Icons at the end of the same file)
  - [Generic Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/ui/Icons.java)
  - [Badge Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/Badges.java)
  - [Buff Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/ui/BuffIndicator.java)
  - [Talent Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/actors/hero/Talent.java)
  - [Hero Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/ui/HeroIcon.java)
  - [Change Icons](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/ui/changelist/ChangeIcons.java)

A notable exception here are the various tile spritesheets that make up the Dungeon map. These are unfortunately too complex to just offer an extension file for.
