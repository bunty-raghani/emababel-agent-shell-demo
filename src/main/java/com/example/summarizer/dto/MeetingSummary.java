package com.example.summarizer.dto;

import java.util.List;

public record MeetingSummary(List<String> keyPoints, List<String> actionItems) {
}
