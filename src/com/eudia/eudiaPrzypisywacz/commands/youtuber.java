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

import com.eudia.eudiaPrzypisywacz.Main;


public class youtuber implements CommandExecutor{
	public youtuber(Main plugin) {
		plugin.getCommand("nagrywam").setExecutor(this);
		File customConfigFile = new File("plugins/eudiaPrzypisywacz", "youtuber.yml");
		try {
			customConfigFile.createNewFile();
			FileConfiguration cfg = YamlConfiguration.loadConfiguration(customConfigFile);
			cfg.set("username", "");
			cfg.save(customConfigFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}


	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "tylko w grze!");
			return true;
		}
		
		Player p = (Player) sender;
		if(p.hasPermission("eudia.lesnik")) 
		{
			if(cmd.getName().equalsIgnoreCase("nagrywam"))  
			{
				File file = new File("plugins/eudiaPrzypisywacz", "youtuber.yml");
				FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
				String starylesnik = cfg.getString("username");
				if (!starylesnik.isEmpty()){
					String command = "pex user "+starylesnik+" group set starszygracz";
					CommandSender console = Bukkit.getServer().getConsoleSender();
					Bukkit.dispatchCommand(console, command);
				}
					
				String command1 = "as unrent pw23";
				CommandSender console1 = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console1, command1);
				String command2 = "as setowner pw23 "+p.getDisplayName();
				CommandSender console2 = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console2, command2);
				String command3 ="pex user "+p.getDisplayName()+" group set yt";
				CommandSender console3 = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console3, command3);
				p.sendMessage(ChatColor.RED + "Zostales Glownym Youtuberem. GLOWNY YT moze byc tylko jeden, ten ktory wynajmuje ten pokoj. PRZEDLUZAJ CZAS wpisujac w pokoju as rent. Mozesz tez wynajac dzialke YT /warp ytdz. Jesli nie przedluzysz czasu wynajmu dzialki to ona automatycznie czysci sie z itemow, oraz automatycznie przypisuje ciebie do rangi starszygracz");
				cfg.set("username", p.getDisplayName() );
				try {
	                cfg.save(file);
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
			}
			return true; 	
		}
	
		else  {
			sender.sendMessage(ChatColor.RED + "Nie masz permission Youtuber");
		}
		return false;				
				
			

	}
}