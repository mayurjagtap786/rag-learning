package com.example.rag.chunking;

import com.example.rag.model.Section;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class MarkdownParser {

    public List<Section> extractSection(String content){

        List<Section> sections = new ArrayList<>();
        if(content ==null || content.isBlank()){
            return sections;
        }
        String[] lines = content.split("\\R");

        String currentHeading = "Introduction";
        StringBuilder sectionContent = new StringBuilder();

        String documentId = "POL-REF-2026-02";
        for(String line : lines ) {
            String trimmedLine = line.trim();
            //Check markdown heading
            if (trimmedLine.matches("^#{1,6}\\s+.*")) {
                //System.out.println("HEADING FOUND :" + trimmedLine);
                if (sectionContent.length() > 0) {
                    sections.add(
                            new Section(documentId,
                                    currentHeading,
                                    sectionContent.toString().trim()
                            )
                    );
                }
                // Start new section
                currentHeading = trimmedLine.replaceFirst("^#{1,6}\\s+", "");
                sectionContent = new StringBuilder();
            } else {
                sectionContent.append(line).append("\n");
            }
        }
            //Save last section
            if(!sectionContent.isEmpty()){
                sections.add(
                        new Section(documentId,
                                currentHeading,
                                sectionContent.toString().trim()
                        )
                );
            }

        return sections;
    }
}