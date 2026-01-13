package com.hypixel.hytale.server.core.io.handlers.login;

import com.hypixel.hytale.server.core.auth.PlayerAuthentication;
import com.hypixel.hytale.server.core.io.PacketHandler;
import com.hypixel.hytale.server.core.io.ProtocolVersion;
import io.netty.channel.Channel;

@FunctionalInterface
public interface AuthHandlerSupplier {
  PacketHandler create(Channel paramChannel, ProtocolVersion paramProtocolVersion, String paramString, PlayerAuthentication paramPlayerAuthentication);
}


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\io\handlers\login\AuthenticationPacketHandler$AuthHandlerSupplier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */