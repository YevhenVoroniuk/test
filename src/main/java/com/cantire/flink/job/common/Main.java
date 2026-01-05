package com.cantire.flink.job.common;

import java.util.ArrayList;
import java.util.List;

/**
 * @author YevhenVoroniuk
 */
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    SAY_HELLO();
  }

  public static void SAY_HELLO() {
    int k = 5;
    System.out.println("Hello");
  }

  private static int min(int a, int b) {
    return a < b ? a : b;
  }

  private static int max(int v1, int v2, int v3, int v4, int v5, int v6) {
    return v1;
  }
}