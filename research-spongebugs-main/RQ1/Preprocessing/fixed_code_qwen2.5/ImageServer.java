Socket socket = new Socket("localhost", 8000);
try (InputStream fileInputStream = new FileInputStream(file)) { // Use try-with-resources or close this "FileInputStream" in a "finally" clause. (BUG, critical)
    byte[] fileBytes = new byte[(int)file.length()]; // Remove this unused "content" local variable. (CODE_SMELL, minor)
    int content;
    while ((content = fileInputStream.read(fileBytes)) != -1) { // Use try-with-resources or close this "FileInputStream" in a "finally" clause. (BUG, critical)
        outputStream.write(fileBytes, 0, (int)file.length()); // Remove this useless assignment to local variable "content". (CODE_SMELL, major)
    }
    System.out.println("file size is "+ fileBytes.length);
    for(byte a : fileBytes){System.out.println(a);}           

} catch (IOException e) {
    e.printStackTrace();
}


This code uses try-with-resources and closes the `FileInputStream` in a `finally` block to ensure that resources are properly released, even if an exception occurs. This helps prevent resource leaks and ensures that the server can handle multiple connections efficiently.