import { Component, Input } from '@angular/core';
import { MessageModel } from '../../interface/messageModel';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-messages',
  imports: [FormsModule, CommonModule],
  templateUrl: './messages.html',
  styleUrl: './messages.scss'
})
export class Messages {

  @Input() message!: MessageModel;

}
