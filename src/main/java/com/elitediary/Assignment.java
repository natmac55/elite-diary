package com.elitediary;

import net.runelite.api.Skill;

final class Assignment
{
	final Skill skill;
	final int from;
	final int to;
	final String diary;
	final String task;
	final boolean boostable;

	Assignment(Skill skill, int from, int to, String diary, String task, boolean boostable)
	{
		this.skill = skill;
		this.from = from;
		this.to = to;
		this.diary = diary;
		this.task = task;
		this.boostable = boostable;
	}

	String save()
	{
		return skill.getName() + "|" + to + "|" + diary;
	}

	static Assignment restore(String saved, int currentLevel)
	{
		if (saved == null || saved.isEmpty())
		{
			return null;
		}
		String[] parts = saved.split("\\|", 3);
		if (parts.length != 3)
		{
			return null;
		}
		Skill skill = skillByName(parts[0]);
		int to;
		try
		{
			to = Integer.parseInt(parts[1]);
		}
		catch (NumberFormatException ex)
		{
			return null;
		}
		if (skill == null || currentLevel >= to)
		{
			return null;
		}
		if (parts[2].isEmpty())
		{
			return new Assignment(skill, currentLevel, to, "", "Any skill", true);
		}
		for (DiaryTasks.Requirement requirement : DiaryTasks.ALL)
		{
			if (requirement.skill == skill && requirement.level >= to && requirement.diary.equals(parts[2]))
			{
				return new Assignment(skill, currentLevel, to, requirement.diary, requirement.task, requirement.boostable);
			}
		}
		return null;
	}

	private static Skill skillByName(String name)
	{
		for (Skill skill : Skill.values())
		{
			if (skill.getName().equals(name))
			{
				return skill;
			}
		}
		return null;
	}
}
