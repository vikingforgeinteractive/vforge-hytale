package com.hypixel.hytale.server.npc.asset.builder.validators;

import java.time.temporal.TemporalAmount;

public abstract class TemporalArrayValidator extends Validator {
  public abstract boolean test(TemporalAmount[] paramArrayOfTemporalAmount);
  
  public abstract String errorMessage(String paramString, TemporalAmount[] paramArrayOfTemporalAmount);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\npc\asset\builder\validators\TemporalArrayValidator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */