package Telegram_Bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "NehoraiExamWorkshopBot"; // 🔁 שים את שם הבוט שלך כאן
    }

    @Override
    public String getBotToken() {
        return "7958667928:AAG2iraRBpc1S_ngbhwkHU1imr7NXo2e8Tk"; // 🔁 שים את הטוקן שלך כאן
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();

            if (text.equals("/start")) {
                sendResponse(chatId, "Please enter your username:");
            } else {
                // תגובה רגילה להודעות אחרות

                String pass = SendGetRequest.ApiRequestGetMessage(update.getMessage().getText());
                sendResponse(chatId, "Your password is: " + pass);
            }
        }
    }

    private void sendResponse(long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId);
        message.setText(text);

        try {
            execute(message);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
