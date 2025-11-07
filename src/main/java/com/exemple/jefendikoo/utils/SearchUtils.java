package com.exemple.jefendikoo.utils;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Path;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Component
public class SearchUtils {

    public static void addStringContainsPredicate(BooleanBuilder builder, Path<String> path, String value) {
        if (value != null && !value.isEmpty()) {
        }
    }

    public static void addEqualsPredicate(BooleanBuilder builder, Path<?> path, Object value) {

    }

    public static void addDateAfterPredicate(BooleanBuilder builder, Path<java.time.LocalDate> path, String dateStr) {
        if (dateStr != null && !dateStr.isEmpty()) {

        }
    }

    public static void addDateBeforePredicate(BooleanBuilder builder, Path<java.time.LocalDate> path, String dateStr) {
        if (dateStr != null && !dateStr.isEmpty()) {

        }
    }

    public static void addNumberGreaterThanOrEqualPredicate(BooleanBuilder builder, Path<? extends Number> path, String value) {
        if (value != null && !value.isEmpty()) {

        }
    }

    public static void addNumberLessThanOrEqualPredicate(BooleanBuilder builder, Path<? extends Number> path, String value) {
        if (value != null && !value.isEmpty()) {

        }
    }
}