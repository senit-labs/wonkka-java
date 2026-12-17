package app.wonkka;

import java.util.List;

/** One page of a list. Every generated list type ({@code ProductList}, ...) is one. */
public interface Page<T> {
  List<T> data();

  /** What to send as {@code cursor} for the next page; null on the last one. */
  String nextCursor();
}
