package com.eudia.eudiaPrzypisywacz.commands;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.eudia.eudiaPrzypisywacz.Main;










public class rezygnuje  implements CommandExecutor{
	public rezygnuje(Main plugin) {
		
		plugin.getCommand("rezygnuje").setExecutor(this);
	
	}



@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "tylko w grze!");
			return true;
		}
		
		Player p = (Player) sender;
		if(p.hasPermission("ranga.rezygnuje")) {
			if(cmd.getName().equalsIgnoreCase("rezygnuje"))  {
				//if(p.contentEquals("eudia") || p.contentEquals("yooras")	) {	
		        p.sendMessage(ChatColor.RED + "zmieniono range, teraz mozesz wyjsc, jestes graczem jak wczesniej, nikt nic nie wie");
		        CommandSender console = Bukkit.getServer().getConsoleSender();
		    	String command = "pex user "+p.getDisplayName()+" group set starszygracz"; 
		    	Bukkit.dispatchCommand(console, command);
		    	CommandSender console11 = Bukkit.getServer().getConsoleSender();
		    	String command11 = "pay "+p.getDisplayName()+" 1"; 
		    	Bukkit.dispatchCommand(console11, command11);
		    	CommandSender console1 = Bukkit.getServer().getConsoleSender();
		    	String command1 = "as setowner "+p.getDisplayName()+" degradacja"; 
		    	Bukkit.dispatchCommand(console1, command1);
		    
		        } 
			 
		
			return true;
		
		    
			
		} 
		
		
		else  {
			sender.sendMessage(ChatColor.RED + "komenda strajkuje, napisz na discord ze masz problem MinecraftEudiaServ");
		}
		return false;
	}
}


			