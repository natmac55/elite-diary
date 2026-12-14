package com.elitediary;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.runelite.api.Skill;
import org.junit.Assert;
import org.junit.Test;

public class LevelChooserTest
{
	@Test
	public void nothingLeftWhenEveryRequirementIsMet()
	{
		Assert.assertNull(LevelChooser.choose(skill -> 99, new Random(1), null, diaries()));
	}

	@Test
	public void choosesOneLevelTowardAnOpenRequirement()
	{
		Map<Skill, Integer> levels = new HashMap<>();
		Assignment assignment = LevelChooser.choose(skill -> levels.getOrDefault(skill, 1), new Random(2), null, diaries());
		Assert.assertNotNull(assignment);
		Assert.assertEquals(2, assignment.to);
		Assert.assertTrue(assignment.from < assignment.to);
	}

	@Test
	public void rerollSkipsTheCurrentDiaryWhenAnotherIsOpen()
	{
		Assignment current = new Assignment(Skill.MAGIC, 85, 86, "Ardougne", "Ice Barrage in Castle Wars", true);
		Assignment next = LevelChooser.choose(skill -> skill == Skill.MAGIC ? 85 : 99, new Random(1), current, diaries());
		Assert.assertNotNull(next);
		Assert.assertEquals(Skill.MAGIC, next.skill);
		Assert.assertNotEquals("Ardougne", next.diary);
	}

	@Test
	public void noDiaryPicksAnySkill()
	{
		Assignment assignment = LevelChooser.choose(skill -> 50, new Random(4), null, Collections.emptySet());
		Assert.assertNotNull(assignment);
		Assert.assertEquals("", assignment.diary);
		Assert.assertEquals(51, assignment.to);
	}

	private static Set<String> diaries()
	{
		return new HashSet<>(DiaryTasks.names());
	}
}
