package com.hotel.hotelService.exception;

public class ResourceNotFoundException extends RuntimeException{
  public  ResourceNotFoundException(String s){
      super(s);
  }

        public  ResourceNotFoundException() {
            super("Resource is not found");
        }
}
