package vakiliner.chatcomponentapi.base;

import java.util.UUID;
import vakiliner.chatcomponentapi.common.ChatMessageType;
import vakiliner.chatcomponentapi.component.ChatComponent;
import vakiliner.chatcomponentapi.component.ChatTextComponent;

public interface ChatCommandSender {
	String getName();

	boolean isConsole();

	@Deprecated
	default void sendMessage(ChatComponent component) {
		this.sendSystemMessage(component);
	}

	void sendSystemMessage(ChatComponent component);

	default void sendSystemMessage(String message) {
		this.sendSystemMessage(new ChatTextComponent(message));
	}

	void sendMessage(ChatComponent component, ChatMessageType type, UUID uuid);
}
