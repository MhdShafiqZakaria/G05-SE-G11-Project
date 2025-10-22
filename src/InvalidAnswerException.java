/*InvalidAnswerException.java
 * Thrown when a user's answer has the wrong format or is out of range. */
// Implement by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by NUR ALIAH RUSYDINA BINTI AYUB 97657
// Tested by CASEY ERVIN ANAK CLIFTON 98409
// Tested by NORMAN YUSOFF BIN SHAMSUL FANSURY 97640
// Tested by MOHAMAD SHAFIQ BIN MUHAMAD ZAKARIA 97529
public class InvalidAnswerException extends Exception 
{
    /** @param message explanation of why the answer is invalid*/
    public InvalidAnswerException(String message) 
    {
        super(message);
    }
}
