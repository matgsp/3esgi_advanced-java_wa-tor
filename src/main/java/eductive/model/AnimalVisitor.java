package eductive.model;

/**
 * Lets code outside the model tell species apart through double dispatch
 * instead of {@code instanceof}: each animal knows which visit method to call.
 */
public interface AnimalVisitor<T> {

    T visitTuna(Tuna tuna);

    T visitShark(Shark shark);
}
