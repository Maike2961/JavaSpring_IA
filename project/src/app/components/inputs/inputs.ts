import { CommonModule } from '@angular/common';
import { Component, Input, Output, EventEmitter } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MessageModel } from '../../interface/messageModel';

@Component({
  selector: 'app-inputs',
  imports: [CommonModule, FormsModule],
  templateUrl: './inputs.html',
  styleUrl: './inputs.scss'
})
export class Inputs {
  message: string = ""

  @Input() placeholder: string = 'Type a message...';
  @Output() onMessage = new EventEmitter<MessageModel>();


  onSubmit(){
    if(!this.message){
      alert("Escreva uma mensagem")
      return
    }

    const message: MessageModel = {
      sender: 'user',
      content: this.message
    }

    this.onMessage.emit(message)

    this.message = ''
  }
}
