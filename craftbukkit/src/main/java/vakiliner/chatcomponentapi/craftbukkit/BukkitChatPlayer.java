package vakiliner.chatcomponentapi.craftbukkit;

import java.net.SocketAddress;
import java.util.UUID;
import org.bukkit.entity.Player;
import vakiliner.chatcomponentapi.base.ChatPlayer;
import vakiliner.chatcomponentapi.base.ChatServer;
import vakiliner.chatcomponentapi.common.ChatGameMode;
import vakiliner.chatcomponentapi.common.ChatMessageType;
import vakiliner.chatcomponentapi.component.ChatComponent;

public class BukkitChatPlayer extends BukkitChatOfflinePlayer implements ChatPlayer {
	public BukkitChatPlayer(BukkitParser parser, Player player) {
		super(parser, player);
	}

	@Override
	public Player getPlayer() {
		return (Player) super.getPlayer();
	}

	@Override
	public ChatServer getServer() {
		return this.parser.toChatServer(this.getPlayer().getServer());
	}

	@Override
	public ChatComponent getDisplayName() {
		return this.parser.getDisplayName(this.getPlayer());
	}

	@SuppressWarnings("deprecation")
	@Override
	public ChatGameMode getGameMode() {
		return ChatGameMode.getByValue(this.getPlayer().getGameMode().getValue());
	}

	@Override
	public SocketAddress getAddress() {
		return this.getPlayer().getAddress();
	}

	@Override
	public void kick(ChatComponent reason) {
		this.parser.kickPlayer(this.getPlayer(), reason);
	}

	@Override
	public void sendSystemMessage(ChatComponent component) {
		this.parser.sendSystemMessage(this.getPlayer(), component);
	}

	@Override
	public void sendSystemMessage(String message) {
		this.parser.sendSystemMessage(this.getPlayer(), message);
	}

	@Override
	public void sendMessage(ChatComponent component, ChatMessageType type, UUID uuid) {
		this.parser.sendMessage(this.getPlayer(), component, type, uuid);
	}
}
