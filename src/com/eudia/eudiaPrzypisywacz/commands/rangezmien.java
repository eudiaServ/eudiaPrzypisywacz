package com.eudia.eudiaPrzypisywacz.commands;





import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.eudia.eudiaPrzypisywacz.Main;


public class rangezmien  implements CommandExecutor{
	public rangezmien(Main plugin) {
		
		plugin.getCommand("zmienrange1").setExecutor(this);
		plugin.getCommand("zmienrange2").setExecutor(this);
	}



@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "tylko w grze!");
			return true;
		}
		
		Player p = (Player) sender;
		if(p.hasPermission("eudia.adix1820")) {
			if(cmd.getName().equalsIgnoreCase("zmienrange1"))  {
				//if(p.contentEquals("eudia") || p.contentEquals("yooras")	) {	
		        p.sendMessage(ChatColor.RED + "zmieniono range");
		        CommandSender console = Bukkit.getServer().getConsoleSender();
		    	String command = "pex user "+p.getDisplayName()+" group set starszygracz"; 
		    	Bukkit.dispatchCommand(console, command);
		    
		        }if (cmd.getName().equalsIgnoreCase("zmienrange2"))  {
		        	p.sendMessage(ChatColor.RED + "zmieniono range");
			        CommandSender console1 = Bukkit.getServer().getConsoleSender();
			    	String command1 = "pex user "+p.getDisplayName()+" group set adix1820"; 
			    	Bukkit.dispatchCommand(console1, command1);
			    	p.chat("/god");
			    	//p.chat("/fly");
			    	//p.chat("/flyspeed 4");
			 
		}
			return true;
		
		    
			
		} 
		
		
		else  {
			sender.sendMessage(ChatColor.RED + "Ranga strajkuje");
		}
		return false;
	}
}


			