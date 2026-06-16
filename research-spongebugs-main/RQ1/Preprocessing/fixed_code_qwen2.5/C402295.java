package com.sorald;
public class C402295 {
    public void copyFile_dd() throws InterruptedException, SecurityException {
        try {
            Process su;

            su = Runtime.getRuntime().exec("su");

            String cmd = "dd if=/mnt/sdcard/test.dat of=/mnt/sdcard/test1.dat \n"+ "exit\n";
            su.getOutputStream().write(cmd.getBytes());

            int result = su.waitFor();
            if (result != 0) {
                throw new SecurityException();
            }

// Either re-interrupt this method or rethrow the "InterruptedException" that can be caught here. (BUG, major)
        } catch (InterruptedException e) {
            e.printStackTrace();
            //throw new SecurityException();
        }
    }
}