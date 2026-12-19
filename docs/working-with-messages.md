(Last Updated December 2026)

Shattered Pixel Dungeon supports a number of languages which are translated via a [community translation project](https://explore.transifex.com/shattered-pixel/shattered-pixel-dungeon/).

These languages are supported in the code though a system that reads in text from the various .properties files in the `core/src/main/assets/messages` folders, and picks which file to read in based on the selected language. Little to no user-facing text is in the code itself.

Messages are mapped to 'keys' based on their class name and a bit of custom text at the end, this makes it easy for specific objects to refer to their own unique text, but it's easy to grab a particular message from anywhere by using a class reference. Most of the logic for this is in [Messages.java](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/messages/Messages.java)

## Adding New Text

You may be tempted to just modify or add to the existing files in the messages subfolders, but it should be easier to create a new messages file instead. This way you don't have to worry about managing and merging text changes made in Shattered updates.

A 'custom' folder and file are provided for you as a starting point to make this a bit easier. You can add new text there, and even override text contained in the other files. custom.properties is loaded first, so any text IDs that are duplicates between custom and other files will prioritize the version in custom.

## Disabling Unsupported Languages and Changing the Default Language

If you plan to add new text to the game, maintaining all of the translations will be impossible without your own translation project, so you may wish to disable unsupported languages.

There are methods in [Languages.java](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/messages/Languages.java) to make this easy:
- To remove languages as options without having to fully delete them, modify the `isLangSupported(Languages lang)` method.
  - For example, to support English only, change the method's body to: `return lang == ENGLISH;`
  - To support two languages (e.g. English and French) change the method's body to: `return lang == ENGLISH || lang == FRENCH;`
- To change the default language, adjust the value returned at the end of `matchCode(String code)`.
- If you are removing all except one language, consider also commenting out the line `add(langsTab);` in [WndSettings.java](../core/src/main/java/com/shatteredpixel/shatteredpixeldungeon/windows/WndSettings.java), which will remove the language selection menu.