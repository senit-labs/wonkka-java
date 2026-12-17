package app.wonkka;

/**
 * The query of a list that is read page by page. Every generated {@code ...ListParams} type is
 * one, which is what lets {@link Wonkka#paginate} move its cursor.
 */
public interface CursorParams<P extends CursorParams<P>> {
  String cursor();

  P cursor(String cursor);
}
