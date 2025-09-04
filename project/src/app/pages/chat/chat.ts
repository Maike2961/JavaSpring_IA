import { MessageModel } from './../../interface/messageModel';
import { Component } from '@angular/core';
import { Inputs } from '../../components/inputs/inputs';
import { Messages } from '../../components/messages/messages';
import { CommonModule } from '@angular/common';
import { ChatService } from '../../service/chat-service';


@Component({
  selector: 'app-chat',
  imports: [Inputs, Messages, CommonModule],
  templateUrl: './chat.html',
  styleUrl: './chat.scss'
})
export class Chat{

  messages: MessageModel[] = [];

  constructor(private service: ChatService){}

  MessageEvent(message: MessageModel){

    this.messages.push(message)

    if(message.sender == 'user'){

      const tempbot: MessageModel = { sender: 'bot', content: '...' }
      this.messages.push(tempbot)

      this.service.sendMessage(message.content).subscribe((response) =>{

        this.messages = this.messages.filter(x => x.content !== "...")

        const botSender: MessageModel = {
          sender: 'bot',
          content: response.reply
        }
        this.messages.push(botSender)
    });
    }}
}
