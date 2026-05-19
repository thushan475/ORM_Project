module lk.orm.project01 {
    // ---- JavaFX ----
    requires javafx.controls;
    requires javafx.fxml;

    // ---- Hibernate ----
    requires org.hibernate.orm.core;
    requires jakarta.persistence;

    // ---- Java ----
    requires java.naming;
    requires java.sql;

    // ---- BCrypt ----
    requires jbcrypt;

    // ---- Logging ----
    requires org.slf4j;

    // ---- Opens for JavaFX FXML reflection ----
    opens lk.orm.project01.tm         to javafx.fxml, javafx.base;
    opens lk.orm.project01.controller to javafx.fxml;
    opens lk.orm.project01.dto        to javafx.base;

    // ---- Opens for Hibernate reflection ----
    opens lk.orm.project01.entity to org.hibernate.orm.core;

    // ---- Exports ----
    exports lk.orm.project01.tm;
    exports lk.orm.project01.controller;
    exports lk.orm.project01.entity;
    exports lk.orm.project01.dto;
    exports lk.orm.project01.bo;
    exports lk.orm.project01.dao;
    exports lk.orm.project01.config;
    exports lk.orm.project01.exception;
    exports lk.orm.project01.util;
}
