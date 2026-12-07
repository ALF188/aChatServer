import com.alfindustries.achatserver.util.MessageList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ListTest {

    /**
     * Verifies the message list is limited to 500 messages.
     */
    @Test
    void messageListOverflow() {
        MessageList messageList = new MessageList();

        for (int i = 0; i <= 510; i++) {
            messageList.addMessage("test");
        }

        assertEquals(500, messageList.getMessageList().size());
    }
}
