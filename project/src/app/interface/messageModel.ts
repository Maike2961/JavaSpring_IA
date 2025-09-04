export interface MessageModel {
    sender: "user" | "bot";
    content: string;
}