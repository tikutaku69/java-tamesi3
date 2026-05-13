package com.example;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CommandLineQiitaIine {
    public static void main(String[] args) throws IOException, InterruptedException {
        // qiitaAPIから情報取得
        String url = "https://qiita.com/api/v2/items?query=tag:java&per_page=20";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());
//        System.out.println(response.body());

        ObjectMapper mapper = new ObjectMapper();

        // JSON文字列 → JsonNodeに変換
        JsonNode root = mapper.readTree(response.body());

        // 配列なのでループ
        for (JsonNode item : root) {
            Integer likes_count = item.get("likes_count").asInt();
            if (likes_count < 1) {
                continue;
            }

            String title = item.get("title").asText();
            String qiita_url = item.get("url").asText();
            System.out.println("title: " + title);
            System.out.println("url: " + qiita_url);
            System.out.println("likes_count: " + likes_count);
        }
    }
}