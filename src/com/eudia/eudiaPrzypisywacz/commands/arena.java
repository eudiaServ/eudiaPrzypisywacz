package com.eudia.eudiaPrzypisywacz.commands;
import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import cosine.boseconomy.BOSEconomy;


import com.eudia.eudiaPrzypisywacz.Main;

import net.md_5.bungee.api.plugin.Plugin;
import utils.Utils;


public class arena implements CommandExecutor
{
	private Main plugin;
	
	public arena(Main plugin) 
	{
		this.plugin = plugin;
		plugin.getCommand("zaklad").setExecutor(this);
		plugin.getCommand("wychodze").setExecutor(this);
		
		
	}
	//public final Money getMoneyObject()
	//  {
	//    return this.money;
	//  }
	  
	public boolean zaplata (CommandSender sender, Command cmd, String label, String[] args) {
		Player p = (Player) sender;
	
		
		//String getMoneyObject;
	//	BOSEconomy.class.getMethod(getMoneyObject.substring(0), true);  
		Double kwota = 3333.0;
		if (kwota != 0.0D) {
		String command5 = "econ sub "+p.getDisplayName()+" 5"; 
		CommandSender console5 = Bukkit.getServer().getConsoleSender();
		Bukkit.dispatchCommand(console5, command5);
		}
	return true;
	
}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) 
	{
		if(!(sender instanceof Player)) 
		{
			sender.sendMessage(ChatColor.RED + "Only for players!"); 
			return true;
		}
			
			
			Player p = (Player) sender;
			//sender.sendMessage(Utils.chat("DZIALA"));
			if(p.hasPermission("eudia.arena")) 
			{
				File customConfigFile = new File("plugins/eudiaPrzypisywacz", "arena.yml");
				try {
					customConfigFile.createNewFile();
					FileConfiguration cfg = YamlConfiguration.loadConfiguration(customConfigFile);
					cfg.set("kwota", "");
					cfg.save(customConfigFile);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
				if (cmd.getName().equalsIgnoreCase("zaklad")) 
					{
					zaplata(sender, cmd, label, args);
					if (zaplata(sender, cmd, label, args)== true) {
					String command3 = "pay eudiArena 5"; 
					CommandSender console3 = Bukkit.getServer().getConsoleSender();
					Bukkit.dispatchCommand(console3, command3);
					p.sendMessage(ChatColor.RED + "Wchodzisz na adrene, aby wyjsc kliknij tabliczke.");
					Double PoleXb = -136.1;
					Double PoleYb = 79.0;
					Double PoleZb = 785.3;
					String command2 = "teleport "+p.getDisplayName()+" "+PoleXb+" "+PoleYb+" "+PoleZb; 
					CommandSender console2 = Bukkit.getServer().getConsoleSender();
					Bukkit.dispatchCommand(console2, command2);
					//File file2 = new File("plugins/BOSEconomy", "accounts.txt");
				//	FileConfiguration BOSE = YamlConfiguration.loadConfiguration(file2);
				//	String ilema = BOSE.getString(p.getDisplayName());
					try {
					File file = new File("plugins/eudiaPrzypisywacz", "arena.yml");
					FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
					String ilebylo = cfg.getString("kwota");
					String ilejest = (ilebylo + 5);
					String kwotazakladu = cfg.getString("kwota", ilejest);
					cfg.save(file);
					p.sendMessage(ChatColor.RED + kwotazakladu);
					}catch (Exception e) {
			            e.printStackTrace();
			        }
					}
					}  
				if (cmd.getName().equalsIgnoreCase("wychodze")) 
					{
					p.sendMessage(ChatColor.RED + "Przegrales, aby ponownie wejsc /warp walcze");
					Double PoleXr = -154.6;
					Double PoleYr = 86.0;
					Double PoleZr = 789.6;
					String command = "teleport "+p.getDisplayName()+" "+PoleXr+" "+PoleYr+" "+PoleZr; 
					CommandSender console = Bukkit.getServer().getConsoleSender();
					Bukkit.dispatchCommand(console, command);
					} 
			return true;
			}
		//}else if(p.hasPermission("info.mod")) {
		////	if (cmd.getName().equalsIgnoreCase("eudiareload")) {
			//	plugin.getConfig();
			//	plugin.reloadConfig();
			//	p.sendMessage(ChatColor.RED + "Przeladowano config");
		
			else 
			{
			p.sendMessage(ChatColor.RED + "Nie masz permow! You dont have permissions!");
			}
			return false;
	}

	}
