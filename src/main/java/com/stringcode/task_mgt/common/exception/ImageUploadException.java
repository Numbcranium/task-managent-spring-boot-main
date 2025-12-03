package com.stringcode.task_mgt.common.exception;

public class ImageUploadException extends RuntimeException {
    public ImageUploadException(String message) { super(message); }
    public ImageUploadException(String message, Throwable cause) { super(message, cause); }
}
