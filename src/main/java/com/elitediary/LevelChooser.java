package com.elitediary;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.ToIntFunction;
import net.runelite.api.Skill;

final class LevelChooser
{
	private LevelChooser()
	{
	}

	static Assignment choose(ToIntFunction<Skill> levelOf, Random random, Assignment avoid, Set<String> diaries)
	{
		if (diaries.isEmpty())
		{
			return chooseAnySkill(levelOf, random, avoid);
		}

		List<DiaryTasks.Requirement> open = new ArrayList<>();
		for (DiaryTasks.Requirement requirement : DiaryTasks.ALL)
		{
			if (diaries.contains(requirement.diary) && levelOf.applyAsInt(requirement.skill) < requirement.level)
			{
				open.add(requirement);
			}
		}
		if (open.isEmpty())
		{
			return null;
		}

		List<DiaryTasks.Requirement> choices = new ArrayList<>();
		for (DiaryTasks.Requirement requirement : open)
		{
			if (avoid != null && avoid.skill == requirement.skill && avoid.diary.equals(requirement.diary))
			{
				continue;
			}
			choices.add(requirement);
		}
		if (choices.isEmpty())
		{
			choices = open;
		}

		DiaryTasks.Requirement requirement = choices.get(random.nextInt(choices.size()));
		int current = levelOf.applyAsInt(requirement.skill);
		return new Assignment(requirement.skill, current, current + 1, requirement.diary, requirement.task, requirement.boostable);
	}

	private static Assignment chooseAnySkill(ToIntFunction<Skill> levelOf, Random random, Assignment avoid)
	{
		List<Skill> open = new ArrayList<>();
		for (Skill skill : Skill.values())
		{
			if ("Overall".equals(skill.getName()) || levelOf.applyAsInt(skill) >= 99)
			{
				continue;
			}
			if (avoid != null && avoid.diary.isEmpty() && avoid.skill == skill)
			{
				continue;
			}
			open.add(skill);
		}
		if (open.isEmpty() && avoid != null && avoid.diary.isEmpty() && levelOf.applyAsInt(avoid.skill) < 99)
		{
			open.add(avoid.skill);
		}
		if (open.isEmpty())
		{
			return null;
		}
		Skill skill = open.get(random.nextInt(open.size()));
		int current = levelOf.applyAsInt(skill);
		return new Assignment(skill, current, current + 1, "", "Any skill", true);
	}
}
