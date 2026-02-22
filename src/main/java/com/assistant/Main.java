package com.assistant;

import java.io.IOException;

class Main {
    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("Usage : java com/assistant/Main <filepath>");
            return;
        }

        System.out.println("AI Document Reader");

        String filePath = args[0];

        System.out.println("File Path : " + filePath);

        try {
            String content = FileReaderUtil.readFile(filePath);
            System.out.println("File Content :-\n" + content);
            String summary = AIService.summarize(content);
            System.out.println("File Summary :-\n" + summary);
        } catch(Exception e) {
            System.out.println("Error Reading File : " + e.getMessage());
        }
    }
}