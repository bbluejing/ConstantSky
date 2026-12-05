package com.bbluejing.constant_sky;

import net.fabricmc.api.ClientModInitializer;

public final class ConstantSky implements ClientModInitializer {

	/**
	 * #78A7FF
	 */
	public static final int SKY_RED = 120;
	public static final int SKY_GREEN = 167;
	public static final int SKY_BLUE = 255;
	public static final int SKY_COLOR =
			(SKY_RED << 16)
					| (SKY_GREEN << 8)
					| SKY_BLUE;

	@Override
	public void onInitializeClient() {
		System.out.println("[ConstantSky] Constant Sky initialized.");
		System.out.println(
				"[ConstantSky] Sky color: #"
						+ String.format("%06X", SKY_COLOR)
		);
	}
}