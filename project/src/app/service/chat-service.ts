import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ChatService {

  private url = "http://localhost:8080/chat";

  constructor(private http: HttpClient) { }

  sendMessage(message: string): Observable<any> {
    return this.http.get<any>(`${this.url}?userMessage=${encodeURIComponent(message)}`);
  }
}
