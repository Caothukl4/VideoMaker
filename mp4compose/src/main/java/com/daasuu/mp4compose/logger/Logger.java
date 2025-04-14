package com.daasuu.mp4compose.logger;


public interface Logger {


    void debug(String tag, String message);


    void error(String tag, String message, Throwable error);


    void warning(String tag, String message);

}
