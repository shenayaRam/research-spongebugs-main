package com.sorald;
public class C194093{
public interface DaoProvider {
  <T> T provideDao(Class<T> daoType);
}

}
