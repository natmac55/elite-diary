package com.elitediary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.runelite.api.Skill;

final class DiaryTasks
{
	static final class Requirement
	{
		final String diary;
		final Skill skill;
		final int level;
		final boolean boostable;
		final String task;

		Requirement(String diary, Skill skill, int level, boolean boostable, String task)
		{
			this.diary = diary;
			this.skill = skill;
			this.level = level;
			this.boostable = boostable;
			this.task = task;
		}
	}

	static final List<Requirement> ALL = Collections.unmodifiableList(Arrays.asList(
		req("Ardougne", Skill.AGILITY, 90, true, "Ardougne rooftop course"),
		req("Ardougne", Skill.COOKING, 91, true, "Cook a manta ray in Port Khazard"),
		req("Ardougne", Skill.FARMING, 85, true, "Pick a torstol north of Ardougne"),
		req("Ardougne", Skill.FISHING, 81, false, "Manta ray on the Fishing Trawler"),
		req("Ardougne", Skill.FLETCHING, 69, true, "Rune crossbow from scratch"),
		req("Ardougne", Skill.MAGIC, 94, true, "Ice Barrage in Castle Wars"),
		req("Ardougne", Skill.SMITHING, 91, true, "Rune crossbow from scratch"),
		req("Ardougne", Skill.THIEVING, 82, true, "Picklock the Yanille Agility Dungeon door"),
		req("Desert", Skill.CONSTRUCTION, 78, true, "Mount the Kalphite Queen head"),
		req("Desert", Skill.COOKING, 85, true, "Wild pie at the Nardah clay oven"),
		req("Desert", Skill.FLETCHING, 95, true, "Dragon darts at the Bedabin Camp"),
		req("Desert", Skill.MAGIC, 94, true, "Ice Barrage in the desert"),
		req("Desert", Skill.PRAYER, 85, false, "Restore 85 prayer at the Sophanem altar"),
		req("Desert", Skill.THIEVING, 91, false, "Grand Gold Chest in Pyramid Plunder"),
		req("Falador", Skill.AGILITY, 80, true, "Strange floor in Taverley Dungeon"),
		req("Falador", Skill.FARMING, 91, true, "Dig up a magic tree in Falador for 3 roots"),
		req("Falador", Skill.HERBLORE, 81, true, "Saradomin brew in Falador east bank"),
		req("Falador", Skill.RUNECRAFT, 88, true, "Craft 252 air runes at once"),
		req("Falador", Skill.WOODCUTTING, 75, true, "Chop the Falador magic tree"),
		req("Fremennik", Skill.AGILITY, 80, true, "Rellekka rooftop course"),
		req("Fremennik", Skill.CRAFTING, 80, true, "Dragonstone amulet in Neitiznot"),
		req("Fremennik", Skill.HITPOINTS, 70, true, "God Wars Dungeon generals"),
		req("Fremennik", Skill.RANGED, 70, false, "God Wars Dungeon generals"),
		req("Fremennik", Skill.RUNECRAFT, 82, true, "56 astral runes at once"),
		req("Fremennik", Skill.SLAYER, 83, true, "Spiritual mage in God Wars Dungeon"),
		req("Fremennik", Skill.STRENGTH, 70, false, "God Wars Dungeon generals"),
		req("Kandarin", Skill.AGILITY, 60, true, "Stamina mix on the Seers' Village bank"),
		req("Kandarin", Skill.COOKING, 80, true, "Cook 5 sharks in Catherby"),
		req("Kandarin", Skill.CRAFTING, 85, true, "Pyre ship from magic logs"),
		req("Kandarin", Skill.FARMING, 79, true, "Dwarf weed at Catherby"),
		req("Kandarin", Skill.FIREMAKING, 85, true, "Pyre ship from magic logs"),
		req("Kandarin", Skill.FISHING, 76, true, "5 sharks in Catherby"),
		req("Kandarin", Skill.HERBLORE, 86, true, "Stamina mix on the Seers' Village bank"),
		req("Kandarin", Skill.MAGIC, 87, true, "Catherby Teleport"),
		req("Kandarin", Skill.SMITHING, 90, true, "Rune hasta at Otto's Grotto"),
		req("Karamja", Skill.FARMING, 72, true, "Calquat tree patch"),
		req("Karamja", Skill.HERBLORE, 87, true, "Anti-venom in the Horseshoe mine"),
		req("Karamja", Skill.RUNECRAFT, 91, true, "56 nature runes at once"),
		req("Kourend & Kebos", Skill.COOKING, 84, true, "Cook an anglerfish in Great Kourend"),
		req("Kourend & Kebos", Skill.CRAFTING, 38, true, "Blood runes from dark essence"),
		req("Kourend & Kebos", Skill.FARMING, 85, true, "Battlestaff in the Farming Guild"),
		req("Kourend & Kebos", Skill.FISHING, 82, true, "Anglerfish in Great Kourend"),
		req("Kourend & Kebos", Skill.FLETCHING, 40, true, "Battlestaff in the Farming Guild"),
		req("Kourend & Kebos", Skill.MAGIC, 90, true, "Ape Atoll teleport tablet"),
		req("Kourend & Kebos", Skill.MINING, 38, true, "Blood runes from dark essence"),
		req("Kourend & Kebos", Skill.RUNECRAFT, 77, true, "Blood runes from dark essence"),
		req("Kourend & Kebos", Skill.SLAYER, 95, true, "Hydra in the Karuulm Slayer Dungeon"),
		req("Kourend & Kebos", Skill.WOODCUTTING, 90, true, "Redwood logs"),
		req("Lumbridge & Draynor", Skill.AGILITY, 70, true, "Dorgesh-Kaan pylon grapple"),
		req("Lumbridge & Draynor", Skill.RANGED, 70, true, "Dorgesh-Kaan pylon grapple"),
		req("Lumbridge & Draynor", Skill.RUNECRAFT, 76, true, "140 water runes at once"),
		req("Lumbridge & Draynor", Skill.SMITHING, 88, true, "Adamant platebody in Draynor sewer"),
		req("Lumbridge & Draynor", Skill.STRENGTH, 70, true, "Dorgesh-Kaan pylon grapple"),
		req("Lumbridge & Draynor", Skill.THIEVING, 78, true, "Dorgesh-Kaan rich chest"),
		req("Lumbridge & Draynor", Skill.WOODCUTTING, 75, true, "Magic logs at the Mage Training Arena"),
		req("Morytania", Skill.CRAFTING, 84, true, "Black dragonhide body in Canifis"),
		req("Morytania", Skill.DEFENCE, 70, true, "Barrows chest in a full Barrows set"),
		req("Morytania", Skill.FIREMAKING, 80, true, "Cremate a shade on a magic pyre"),
		req("Morytania", Skill.FISHING, 96, true, "Bare-handed shark in Burgh de Rott"),
		req("Morytania", Skill.MAGIC, 83, true, "Fertile Soil on the Morytania herb patch"),
		req("Morytania", Skill.SLAYER, 85, true, "Abyssal demon in the Slayer Tower"),
		req("Morytania", Skill.STRENGTH, 76, true, "Bare-handed shark"),
		req("Varrock", Skill.COOKING, 95, true, "Summer pie in the Cooking Guild"),
		req("Varrock", Skill.FLETCHING, 81, true, "10 rune darts in Varrock"),
		req("Varrock", Skill.HERBLORE, 90, true, "Super combat in Varrock west bank"),
		req("Varrock", Skill.MAGIC, 86, true, "Plank Make at the Lumber Yard"),
		req("Varrock", Skill.RUNECRAFT, 78, true, "100 earth runes at once"),
		req("Varrock", Skill.SMITHING, 89, true, "10 rune darts in Varrock"),
		req("Western Provinces", Skill.AGILITY, 85, true, "Elven overpass cliffside shortcut"),
		req("Western Provinces", Skill.FARMING, 75, true, "Magic tree with Prissy Scilla"),
		req("Western Provinces", Skill.FLETCHING, 85, true, "Magic longbow in the elven lands"),
		req("Western Provinces", Skill.SLAYER, 93, false, "Thermonuclear smoke devil"),
		req("Western Provinces", Skill.THIEVING, 85, true, "Pickpocket an elf"),
		req("Wilderness", Skill.COOKING, 90, true, "Dark crab in the Resource Area"),
		req("Wilderness", Skill.FIREMAKING, 75, true, "Burn magic logs in the Resource Area"),
		req("Wilderness", Skill.FISHING, 85, true, "Dark crab in the Resource Area"),
		req("Wilderness", Skill.MAGIC, 96, true, "Ghorrock Teleport"),
		req("Wilderness", Skill.MINING, 85, true, "Rune scimitar from scratch in the Resource Area"),
		req("Wilderness", Skill.SLAYER, 83, true, "Spiritual mage in the Wilderness God Wars Dungeon"),
		req("Wilderness", Skill.SMITHING, 90, true, "Rune scimitar from scratch in the Resource Area"),
		req("Wilderness", Skill.THIEVING, 84, true, "Rogues' Castle chest"),
		req("Wilderness", Skill.WOODCUTTING, 75, true, "Magic logs in the Resource Area")
	));

	private DiaryTasks()
	{
	}

	static List<String> names()
	{
		List<String> names = new ArrayList<>();
		for (Requirement requirement : ALL)
		{
			if (!names.contains(requirement.diary))
			{
				names.add(requirement.diary);
			}
		}
		return names;
	}

	private static Requirement req(String diary, Skill skill, int level, boolean boostable, String task)
	{
		return new Requirement(diary, skill, level, boostable, task);
	}
}
