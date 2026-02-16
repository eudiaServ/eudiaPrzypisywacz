package com.eudia.eudiaPrzypisywacz.commands;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.eudia.eudiaPrzypisywacz.Main;

public class przypisz implements CommandExecutor
{
	private Main plugin;

	public przypisz(Main plugin) 
	{
		this.plugin = plugin;
		plugin.getCommand("plot").setExecutor(this);
		plugin.getCommand("dziolka").setExecutor(this);
		plugin.getCommand("dzialki").setExecutor(this);
		plugin.getCommand("dzialka").setExecutor(this);
		plugin.getCommand("cuboid").setExecutor(this);
		// TODO Auto-generated constructor stub
	}
	@Override
	
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) 
	{
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "Only for players!");
			return true;
		}
		// TODO Auto-generated method stub
		Player p = (Player) sender;
		if(p.hasPermission("przyp.use")) 
		{
		
			if(cmd.getName().equalsIgnoreCase("plot") || cmd.getName().equalsIgnoreCase("cuboid") || cmd.getName().equalsIgnoreCase("dziolka") || cmd.getName().equalsIgnoreCase("dzialka") || cmd.getName().equalsIgnoreCase("dzialki")) 
			{
				p.chat("/as find buy 100");
				p.sendMessage(ChatColor.RED + "Aby wrocic wpisz /dom, ewentualnie ustaw sam /sethome i wroc poleceniem /home");
				Double PoleX = p.getPlayer().getLocation().getX();
				Double PoleY = p.getPlayer().getLocation().getY();
				Double PoleZ = (p.getPlayer().getLocation().getZ())+2;
				String command = "teleport "+p.getDisplayName()+" "+PoleX+" "+PoleY+" "+PoleZ; 
				String command1 = "pex user "+p.getDisplayName()+" group set starszygracz";
				CommandSender console = Bukkit.getServer().getConsoleSender();
		    	Bukkit.dispatchCommand(console, command);
		    	p.chat("/as buy");
		    	p.chat("/ghome set dom");
		    	Bukkit.dispatchCommand(console, command1);
			}
			return true;
		} else p.sendMessage(ChatColor.RED + "Juz masz dzialke, wpisz /dom, lub /as me  - gdzie jest nazwa dzialki, a pozniej /as tp nazwa");
		return false;
	}
	



}

			