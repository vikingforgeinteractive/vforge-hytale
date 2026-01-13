/*   */ package com.hypixel.hytale.builtin.portals.commands;
/*   */ import com.hypixel.hytale.server.core.command.system.AbstractCommand;
/*   */ import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
/*   */ 
/*   */ public class FragmentCommands extends AbstractCommandCollection {
/*   */   public FragmentCommands() {
/* 7 */     super("fragment", "server.commands.fragment.desc");
/* 8 */     addSubCommand((AbstractCommand)new TimerFragmentCommand());
/*   */   }
/*   */ }


/* Location:              C:\Users\BTM\Downloads\hytale-downloader\2026.01.13-dcad8778f\Server\HytaleServer.jar!\com\hypixel\hytale\builtin\portals\commands\FragmentCommands.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */