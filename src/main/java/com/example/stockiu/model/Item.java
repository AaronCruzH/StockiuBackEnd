package com.example.stockiu.model;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Entity
@Table(name = "item")
public class Item {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @Column(name = "amount", nullable = false)
    private Integer amount;

    @Column(name = "data", columnDefinition = "json", nullable = false, length = 99)

    private String data;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public List<String> extractFacts() {
        Pattern pattern = Pattern.compile("\"fact\":\"(.*?)\"");
        Matcher matcher = pattern.matcher(data);
        List<String> factsList = new ArrayList<>();

        while (matcher.find()) {
            String fact = matcher.group(1);
            factsList.add(fact);
        }

        return factsList;

//        return factsList.toArray(new String[0]);
    }

    public List<String> extractDescriptions() {
        Pattern pattern = Pattern.compile("\"description\":\"(.*?)\"");
        Matcher matcher = pattern.matcher(data);
        List<String> descriptionsList = new ArrayList<>();

        while (matcher.find()) {
            String description = matcher.group(1);
            descriptionsList.add(description);
        }

        return descriptionsList;
    }
}