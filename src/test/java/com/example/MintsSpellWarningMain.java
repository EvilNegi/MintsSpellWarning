package com.example;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class MintsSpellWarningMain
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(MintsSpellWarning.class);
		RuneLite.main(args);
	}
}