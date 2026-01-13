package com.hypixel.hytale.server.core.command.system;

import com.hypixel.hytale.server.core.permissions.PermissionHolder;
import com.hypixel.hytale.server.core.receiver.IMessageReceiver;
import java.util.UUID;

public interface CommandSender extends IMessageReceiver, PermissionHolder {
  String getDisplayName();
  
  UUID getUuid();
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\command\system\CommandSender.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */