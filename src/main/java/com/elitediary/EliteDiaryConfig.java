package com.elitediary;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("elitediary")
public interface EliteDiaryConfig extends Config
{
	@ConfigItem(
		keyName = "chatMessage",
		name = "Chat message",
		description = "Write the chosen level in the chatbox when it changes"
	)
	default boolean chatMessage()
	{
		return false;
	}
}
