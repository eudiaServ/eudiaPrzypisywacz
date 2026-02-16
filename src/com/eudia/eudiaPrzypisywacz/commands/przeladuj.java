

	package com.eudia.eudiaPrzypisywacz.commands;
	import org.bukkit.ChatColor;
	import org.bukkit.command.Command;
	import org.bukkit.command.CommandExecutor;
	import org.bukkit.command.CommandSender;
	import org.bukkit.entity.Player;

	import com.eudia.eudiaPrzypisywacz.Main;


	public class przeladuj implements CommandExecutor{
		private Main plugin; 
			
		public przeladuj(Main plugin) {
			
			this.plugin = plugin;
			plugin.getCommand("ereload").setExecutor(this);
			
			
		}


		@Override
		public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
					
			Player p = (Player) sender;
			if(p.hasPermission("eudia.adix1820")) {
				if(cmd.getName().equalsIgnoreCase("ereload"))  {
					plugin.getConfig();
					plugin.reloadConfig();
					p.sendMessage(ChatColor.RED + "Przeladowano config");
			     
			        }return true; 
			}
			
			   
			
			    
				
			    
			
			
			else  {
				sender.sendMessage(ChatColor.RED + "wyjebalo sie przeladowanie ");
				return false;
			}
			
		}
	}




				