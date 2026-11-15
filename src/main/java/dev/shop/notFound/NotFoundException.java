package dev.shop.notFound;

public class NotFoundException extends RuntimeException{

    public NotFoundException(Long id, String entity) {
        super("Could not find " + entity + " , id :" + id);
    }
}
