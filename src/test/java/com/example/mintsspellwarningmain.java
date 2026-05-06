package com.example;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class mintsspellwarningmain
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(mintsspellwarning.class);
		RuneLite.main(args);
	}
}