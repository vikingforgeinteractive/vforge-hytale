/*    */ package com.hypixel.hytale.server.core.command.commands.debug.packs;
/*    */ 
/*    */ import com.hypixel.hytale.server.core.command.system.AbstractCommand;
/*    */ import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PacksCommand
/*    */   extends AbstractCommandCollection
/*    */ {
/*    */   public PacksCommand() {
/* 14 */     super("packs", "server.commands.packs.desc");
/* 15 */     addSubCommand((AbstractCommand)new PacksListCommand());
/*    */   }
/*    */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\server\core\command\commands\debug\packs\PacksCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */