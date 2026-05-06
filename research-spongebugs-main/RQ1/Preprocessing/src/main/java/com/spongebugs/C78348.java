package com.sorald;
public class C78348{
public enum TaskStatusConstant2 {
       NEW("New"), ACCEPTED("Accepted"), REJECTED("Rejected"), REASSIGNED("Reassigned"), COMPLETED("Completed");

       private String value;

       private TaskStatusConstant2(String value) {
          this.value = value;
       }
       public String getStatus() {
          return value;
       }
}

}
