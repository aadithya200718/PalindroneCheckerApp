# PalindroneCheckerApp
step class
START

DISPLAY "Enter a word or sentence:"
READ input_string

REMOVE all spaces from input_string
CONVERT input_string to lowercase

SET left = 0
SET right = length of input_string - 1

WHILE left < right DO
IF character at position left
is NOT equal to character at position right THEN
DISPLAY "It is NOT a palindrome"
STOP
ENDIF

    INCREMENT left by 1
    DECREMENT right by 1
ENDWHILE

DISPLAY "It is a palindrome"

END