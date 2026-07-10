package com.example.lab2;


    public class TextNote extends Note {

        private String content;

        public  String getContent(){
            return content;
        }
        public  void  setContent(String content){
            this . content = content;
        }
        @Override
        public void  getSummary(){
            System.out.println(getTitle() + content + createdData);
        }
}
