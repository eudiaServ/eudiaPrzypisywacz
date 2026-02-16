package com.eudia.eudiaPrzypisywacz.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


import com.eudia.eudiaPrzypisywacz.Main;
import utils.Utils;



public class komendy implements CommandExecutor{
	private Main plugin;
		
	public komendy(Main plugin) {
		
		this.plugin = plugin;
		plugin.getCommand("inform").setExecutor(this);
		plugin.getCommand("pol").setExecutor(this);
		plugin.getCommand("praca").setExecutor(this);
		plugin.getCommand("en").setExecutor(this);
		plugin.getCommand("de").setExecutor(this);
		plugin.getCommand("warpy").setExecutor(this);
		plugin.getCommand("rangi").setExecutor(this);
		plugin.getCommand("skiny").setExecutor(this);
		plugin.getCommand("ts").setExecutor(this);
		plugin.getCommand("sklep").setExecutor(this);
		plugin.getCommand("launcher").setExecutor(this);
		plugin.getCommand("problem").setExecutor(this);
		plugin.getCommand("admin").setExecutor(this);
		plugin.getCommand("facebook").setExecutor(this);
		plugin.getCommand("yt").setExecutor(this);
		plugin.getCommand("komendy").setExecutor(this);
		plugin.getCommand("regulamin").setExecutor(this);
		plugin.getCommand("swiaty").setExecutor(this);
		plugin.getCommand("video").setExecutor(this);
		plugin.getCommand("hosting").setExecutor(this);
		plugin.getCommand("nowygracz").setExecutor(this);
		plugin.getCommand("inne").setExecutor(this);
		plugin.getCommand("tutoriale").setExecutor(this);
		plugin.getCommand("serwery").setExecutor(this);
		plugin.getCommand("rangs").setExecutor(this);
		plugin.getCommand("myskin").setExecutor(this);
		plugin.getCommand("shop").setExecutor(this);
		plugin.getCommand("problems").setExecutor(this);
		plugin.getCommand("bestcommands").setExecutor(this);
		plugin.getCommand("rules").setExecutor(this);
		plugin.getCommand("youtuber").setExecutor(this);
		plugin.getCommand("worlds").setExecutor(this);
		plugin.getCommand("hostings").setExecutor(this);
		plugin.getCommand("newplayer").setExecutor(this);
		plugin.getCommand("other").setExecutor(this);
		plugin.getCommand("tutorials").setExecutor(this);
		plugin.getCommand("servers").setExecutor(this);
		plugin.getCommand("dom").setExecutor(this);
		plugin.getCommand("rang").setExecutor(this);
		plugin.getCommand("meineskin").setExecutor(this);
		plugin.getCommand("grundstueck").setExecutor(this);
		plugin.getCommand("laden").setExecutor(this);
		plugin.getCommand("sb").setExecutor(this);
		plugin.getCommand("kr").setExecutor(this);
		plugin.getCommand("probleme").setExecutor(this);
		plugin.getCommand("befehlen").setExecutor(this);
		plugin.getCommand("regel").setExecutor(this);
		plugin.getCommand("welten").setExecutor(this);
		plugin.getCommand("woisthosting").setExecutor(this);
		plugin.getCommand("neuerspieler").setExecutor(this);
		plugin.getCommand("andere").setExecutor(this);
		plugin.getCommand("tutorialtrick").setExecutor(this);
		plugin.getCommand("serwers").setExecutor(this);
		plugin.getCommand("surowce").setExecutor(this);
		plugin.getCommand("pieklo").setExecutor(this);
		plugin.getCommand("kit").setExecutor(this);
		
	//	if(command.getName().contentEquals("warps")) {
	//	sender.sendMessage(ChatColor.RED + "[Warps]: /warp rangi | sklep | villager | swiat | wyspy | gory | info | nocleg ");
//	}else if(command.getName().contentEquals("informacja")){
	//	sender.sendMessage(ChatColor.RED + "[Wybierz informacje]: warps | rangi | skiny | ts | dzialki | hosting |sklep | launcher | problem | administracja | facebook | youtube | rangayoutube | komendy | regulamin | swiaty | video | nowygracz | inne ");
			
//		}
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "Only for players!");
			return true;
		}
		Player p = (Player) sender;
		//sender.sendMessage(Utils.chat("DZIALA"));
		if(p.hasPermission("info.use")) {
			if (cmd.getName().equalsIgnoreCase("inform")) {
			sender.sendMessage(Utils.chat(plugin.getConfig().getString("inform")));
			}  if (cmd.getName().equalsIgnoreCase("pol")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("pol")));	
			}  if (cmd.getName().equalsIgnoreCase("en")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("en")));
			}  if (cmd.getName().equalsIgnoreCase("de")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("de")));
			}  if (cmd.getName().equalsIgnoreCase("warpy")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("warpy")));
			}  if (cmd.getName().equalsIgnoreCase("rangi")) {
				p.chat("/warp rangi");
			}  if (cmd.getName().equalsIgnoreCase("skiny")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("skiny")));
			}  if (cmd.getName().equalsIgnoreCase("ts")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("ts")));
			}  if (cmd.getName().equalsIgnoreCase("praca")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("praca")));
			}  if (cmd.getName().equalsIgnoreCase("sklep")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("sklep")));
			}  if (cmd.getName().equalsIgnoreCase("launcher")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("launcher")));
			}  if (cmd.getName().equalsIgnoreCase("problem")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("problem")));
			}  if (cmd.getName().equalsIgnoreCase("admin")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("admin")));
			}  if (cmd.getName().equalsIgnoreCase("facebook")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("facebook")));
			}  if (cmd.getName().equalsIgnoreCase("yt")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("yt")));
			}  if (cmd.getName().equalsIgnoreCase("surowce")) {
				p.chat("/warp surowce");
			}  if (cmd.getName().equalsIgnoreCase("pieklo")) {
				p.chat("/warp nether");
			}  if (cmd.getName().equalsIgnoreCase("dom")) {
				p.chat("/ghome dom");
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("dom")));
			}  if (cmd.getName().equalsIgnoreCase("komendy")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("komendy")));
			}  if (cmd.getName().equalsIgnoreCase("sb")) {
				p.chat("/skyblock");
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("sb")));
			}  if (cmd.getName().equalsIgnoreCase("kr")) {
				p.chat("/creative");
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("kr")));
			}  if (cmd.getName().equalsIgnoreCase("regulamin")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("regulamin")));
			}  if (cmd.getName().equalsIgnoreCase("swiaty")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("swiaty")));
			}  if (cmd.getName().equalsIgnoreCase("youtuber")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("youtuber")));
			}  if (cmd.getName().equalsIgnoreCase("video")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("video")));
			}  if (cmd.getName().equalsIgnoreCase("hosting")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("hosting")));
			}  if (cmd.getName().equalsIgnoreCase("nowygracz")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("nowygracz")));
			}  if (cmd.getName().equalsIgnoreCase("inne")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("inne")));
			}  if (cmd.getName().equalsIgnoreCase("tutoriale")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("tutoriale")));
			}  if (cmd.getName().equalsIgnoreCase("serwery")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("serwery")));
			}  if (cmd.getName().equalsIgnoreCase("rangs")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("rangs")));
			}  if (cmd.getName().equalsIgnoreCase("myskin")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("myskin")));
			}  if (cmd.getName().equalsIgnoreCase("shop")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("shop")));
			}  if (cmd.getName().equalsIgnoreCase("problems")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("problems")));
			}  if (cmd.getName().equalsIgnoreCase("kit")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("kit")));
			}  if (cmd.getName().equalsIgnoreCase("bestcommands")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("bestcommands")));
			}  if (cmd.getName().equalsIgnoreCase("rules")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("rules")));
			}  if (cmd.getName().equalsIgnoreCase("worlds")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("worlds")));
			}  if (cmd.getName().equalsIgnoreCase("hostings")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("hostings")));
			}  if (cmd.getName().equalsIgnoreCase("newplayer")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("newplayer")));
			}  if (cmd.getName().equalsIgnoreCase("other")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("other")));
			}  if (cmd.getName().equalsIgnoreCase("tutorials")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("tutorials")));
			}  if (cmd.getName().equalsIgnoreCase("servers")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("servers")));
			}  if (cmd.getName().equalsIgnoreCase("rang")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("rang")));
			}  if (cmd.getName().equalsIgnoreCase("meineskin")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("meineskin")));
			}  if (cmd.getName().equalsIgnoreCase("grundstueck")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("grundstueck")));
			}  if (cmd.getName().equalsIgnoreCase("laden")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("laden")));
			}  if (cmd.getName().equalsIgnoreCase("probleme")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("probleme")));		
			}  if (cmd.getName().equalsIgnoreCase("befehlen")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("befehlen")));
			}  if (cmd.getName().equalsIgnoreCase("regel")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("regel")));
			}  if (cmd.getName().equalsIgnoreCase("welten")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("welten")));
			}  if (cmd.getName().equalsIgnoreCase("woisthosting")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("woisthosting")));
			}  if (cmd.getName().equalsIgnoreCase("neuerspieler")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("neuerspieler")));
			}  if (cmd.getName().equalsIgnoreCase("andere")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("andere")));
			}  if (cmd.getName().equalsIgnoreCase("tutorialtrick")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("tutorialtrick")));
			}  if (cmd.getName().equalsIgnoreCase("serwers")) {
				sender.sendMessage(Utils.chat(plugin.getConfig().getString("serwers")));
			} 
			return true;
		//}else if(p.hasPermission("info.mod")) {
		////	if (cmd.getName().equalsIgnoreCase("eudiareload")) {
			//	plugin.getConfig();
			//	plugin.reloadConfig();
			//	p.sendMessage(ChatColor.RED + "Przeladowano config");
		//	}
		
		}
		else {
			p.sendMessage(ChatColor.RED + "Nie masz permow! You dont have permissions!");
		}
		return false;
	}
}

