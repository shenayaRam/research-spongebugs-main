package com.sorald;

public class boolHolder {
    private boolean accountUpdated = false;

    public void doYourThing() {
       // Do a lot of preliminary stuff
       updateAccount();
   }

   private void updateAccount() {
       try {
           // try to update account
           this.accountUpdated = true;
       } catch (Exception e) {
           // Handle any exceptions that occur during the account update process
           System.out.println("Error updating account: " + e.getMessage());
       }
   }
}