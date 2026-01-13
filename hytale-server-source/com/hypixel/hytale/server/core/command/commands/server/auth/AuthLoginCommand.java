/*    */ package com.hypixel.hytale.server.core.command.commands.server.auth;
/*    */ 
/*    */ import com.hypixel.hytale.server.core.command.system.AbstractCommand;
/*    */ import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
/*    */ 
/*    */ 
/*    */ public class AuthLoginCommand
/*    */   extends AbstractCommandCollection
/*    */ {
/*    */   public AuthLoginCommand() {
/* 11 */     super("login", "server.commands.auth.login.desc");
/* 12 */     addSubCommand((AbstractCommand)new AuthLoginBrowserCommand());
/* 13 */     addSubCommand((AbstractCommand)new AuthLoginDeviceCommand());
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\command\commands\server\auth\AuthLoginCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */