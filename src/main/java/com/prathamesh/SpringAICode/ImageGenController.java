package com.prathamesh.SpringAICode;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
public class ImageGenController
{
    private ChatClient chatClient;
    private OpenAiImageModel openAiImageModel;

    public ImageGenController(OpenAiImageModel openAiImageModel , OpenAiChatModel chatModel)
    {
        this.openAiImageModel = openAiImageModel;
        this.chatClient=ChatClient.create(chatModel);
    }

//    @GetMapping("image/{query}")
//    public String genImage(@PathVariable String query)
//    {
//        ImagePrompt prompt=new ImagePrompt(query);
//
//        ImageResponse response=openAiImageModel.call(prompt);
//
//        return response.getResult().getOutput().getUrl();
//    }


    @GetMapping("image/{query}")
    public String genImage(@PathVariable String query)
    {
        ImagePrompt prompt=new ImagePrompt(query , OpenAiImageOptions.builder()
                .height(1024)
                .quality("hd")
                .width(1024)
                .style("natural")
                .build());

        ImageResponse response=openAiImageModel.call(prompt);

        return response.getResult().getOutput().getUrl();
    }

    @PostMapping("image/describe")
    public String descImage(@RequestParam String query , @RequestParam MultipartFile file)
    {
        return chatClient.prompt()
                .user(us->us.text(query)
                        .media(MimeTypeUtils.IMAGE_JPEG , file.getResource()))
                .call()
                .content();
    }
}
