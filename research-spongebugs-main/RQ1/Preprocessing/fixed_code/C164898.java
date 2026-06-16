package com.sorald;

import java.util.*;

class C164898{
// <end issue>
public static int countToTen(int last_answer) {
  last_answer++;

  if (last_answer != 10) {
    return countToTen(last_answer);
  } else {
    return last_answer;
  }
}
}