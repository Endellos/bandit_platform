package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.AnswerInviteCommand;
import be.kdg.integ5.lobby.commands.MakeRoomCommand;

import java.util.UUID;

public interface RoomCommandUseCase {
    UUID createRoom(MakeRoomCommand makeRoomCommand);
    void acceptInvite(AnswerInviteCommand answerInviteCommand);
    void declineInvite(AnswerInviteCommand answerInviteCommand);
}
