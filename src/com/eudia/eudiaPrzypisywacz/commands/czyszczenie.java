package com.eudia.eudiaPrzypisywacz.commands;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.eudia.eudiaPrzypisywacz.Main;


public class czyszczenie implements CommandExecutor{
	public czyszczenie(Main plugin) {
		plugin.getCommand("usun").setExecutor(this);
		
		
	}



@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "tylko w grze!");
			return true;
		}
		
		Player p = (Player) sender;
		if(p.hasPermission("eudia.adix1820")) {
			if(cmd.getName().equalsIgnoreCase("usun"))  {
				p.sendMessage(ChatColor.RED + "Wyczyszczono dzialke");
				
				//p.chat("/as delsign");
		    	
		    	p.chat("//schematic load resetujdzialke.schem");
		    	p.chat("//paste");
		    	//p.chat("/as addsign");
		    	Double PoleX = p.getPlayer().getLocation().getX();
				Double PoleY = p.getPlayer().getLocation().getY();
				Double PoleZ = (p.getPlayer().getLocation().getZ())+2;
				String command = "teleport "+p.getDisplayName()+" "+PoleX+" "+PoleY+" "+PoleZ; 
				CommandSender console = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console, command);
				//p.chat("/teleport "+PoleX+" "+PoleY+" "+PoleZ);
				p.chat("/as sell");
				p.chat("/as setprice 100");
		     ////   ProxyServer.getInstance().getPluginManager().dispatchCommand(ProxyServer.getInstance().getConsole(), "pex user "+p.getDisplayName()+" group set gracz");
		        }return true; 
		}
		
		   
		
		    
			
		    
		
		
		else  {
			sender.sendMessage(ChatColor.RED + "w skrocie -zjebalo sie");
		}
		return false;
	}
}




			