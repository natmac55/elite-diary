package com.elitediary;

import com.google.inject.Provides;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import javax.inject.Inject;
import javax.swing.SwingUtilities;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Skill;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.StatChanged;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.util.ImageUtil;

@PluginDescriptor(
	name = "Elite Diary",
	description = "Picks the next elite diary level to train",
	tags = {"diary", "skilling", "elite"},
	internalName = "elite-diary"
)
public class EliteDiaryPlugin extends Plugin
{
	static final String CONFIG_GROUP = "elitediary";
	static final String ASSIGNMENT_KEY = "assignment";
	static final String DIARIES_KEY = "diaries";

	@Inject
	private Client client;

	@Inject
	private ClientThread clientThread;

	@Inject
	private ClientToolbar clientToolbar;

	@Inject
	private ConfigManager configManager;

	@Inject
	private EliteDiaryConfig config;

	private EliteDiaryPanel panel;
	private NavigationButton navButton;
	private Assignment assignment;

	@Provides
	EliteDiaryConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(EliteDiaryConfig.class);
	}

	@Override
	protected void startUp()
	{
		panel = new EliteDiaryPanel(loadDiaries(), this::diariesChanged, this::reroll);
		navButton = NavigationButton.builder()
			.tooltip("Elite Diary")
			.icon(ImageUtil.loadImageResource(EliteDiaryPlugin.class, "icon.png"))
			.priority(6)
			.panel(panel)
			.build();
		clientToolbar.addNavigation(navButton);
		if (client.getGameState() == GameState.LOGGED_IN)
		{
			clientThread.invoke(() -> refresh(false));
		}
	}

	@Override
	protected void shutDown()
	{
		clientToolbar.removeNavigation(navButton);
		assignment = null;
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() == GameState.LOGGED_IN)
		{
			clientThread.invoke(() -> refresh(false));
		}
		else if (event.getGameState() == GameState.LOGIN_SCREEN)
		{
			SwingUtilities.invokeLater(panel::showLoggedOut);
		}
	}

	@Subscribe
	public void onStatChanged(StatChanged event)
	{
		if (assignment != null && event.getSkill() == assignment.skill && client.getRealSkillLevel(assignment.skill) >= assignment.to)
		{
			refresh(false);
		}
	}

	private void reroll()
	{
		clientThread.invoke(() -> refresh(true));
	}

	private void refresh(boolean forceNew)
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			return;
		}

		String saved = configManager.getConfiguration(CONFIG_GROUP, ASSIGNMENT_KEY);
		Set<String> diaries = panel.selection();
		Assignment restored = forceNew ? null : restore(saved);
		Assignment next = allowed(restored, diaries) ? restored : null;
		if (next == null)
		{
			next = LevelChooser.choose(client::getRealSkillLevel, ThreadLocalRandom.current(), forceNew ? assignment : null, diaries);
		}

		boolean changed = next == null ? saved != null : !next.save().equals(saved);
		assignment = next;
		if (next == null)
		{
			configManager.unsetConfiguration(CONFIG_GROUP, ASSIGNMENT_KEY);
		}
		else
		{
			configManager.setConfiguration(CONFIG_GROUP, ASSIGNMENT_KEY, next.save());
		}

		Assignment shown = next;
		SwingUtilities.invokeLater(() -> panel.showAssignment(shown));
		if (changed && config.chatMessage() && next != null)
		{
			client.addChatMessage(
				ChatMessageType.GAMEMESSAGE,
				"",
				"Elite diary: " + next.skill.getName() + " " + next.from + " -> " + next.to + " (" + next.diary + ")",
				null
			);
		}
	}

	private void diariesChanged(Set<String> diaries)
	{
		configManager.setConfiguration(CONFIG_GROUP, DIARIES_KEY, String.join(",", diaries));
		clientThread.invoke(() -> refresh(false));
	}

	private Set<String> loadDiaries()
	{
		String saved = configManager.getConfiguration(CONFIG_GROUP, DIARIES_KEY);
		if (saved == null)
		{
			return null;
		}
		if (saved.isEmpty())
		{
			return Collections.emptySet();
		}
		return new HashSet<>(Arrays.asList(saved.split(",")));
	}

	private static boolean allowed(Assignment assignment, Set<String> diaries)
	{
		if (assignment == null)
		{
			return false;
		}
		if (diaries.isEmpty())
		{
			return assignment.diary.isEmpty();
		}
		return diaries.contains(assignment.diary);
	}

	private Assignment restore(String saved)
	{
		if (saved == null)
		{
			return null;
		}
		String[] parts = saved.split("\\|", 3);
		if (parts.length != 3)
		{
			return null;
		}
		Skill skill = null;
		for (Skill candidate : Skill.values())
		{
			if (candidate.getName().equals(parts[0]))
			{
				skill = candidate;
				break;
			}
		}
		if (skill == null)
		{
			return null;
		}
		int target;
		try
		{
			target = Integer.parseInt(parts[1]);
		}
		catch (NumberFormatException ex)
		{
			return null;
		}
		int current = client.getRealSkillLevel(skill);
		if (current >= target)
		{
			return null;
		}
		return Assignment.restore(saved, current);
	}
}
