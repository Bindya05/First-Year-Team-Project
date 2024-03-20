# _Team45_csc1035_coursework2_

## Summary
This coursework develops a Java application for generating and taking quizzes interactively. We use JUnit 4.13.2 to test the code and please click [here](https://github.com/junit-team/junit4/releases/tag/r4.13.2) to download the package.

## How to use
### Main Menu


The script QuestionManager.java holds an executable main method, which launches a command line interface. From there, you can pick one of eight options:

- 1 ) Add Question to Quiz data
- 2 ) Modify Question in Quiz data
- 3 ) Remove Question from Quiz data
- 4 ) List all current Quiz Questions
- 5 ) Exit the CLI and save all Quiz data
- 6 ) Generate two TXT files containing all questions in a pen-and-paper format (the files will automatically save to questions.txt and answers.txt)
- 7 ) Run the interactive Quiz
- 8 ) Run the interactive Quiz in Revision Mode, which tests you on new or previously incorrect questions

### Username Input

Usernames should be your name, separated by a space (first name and surname only) and the birthday is formatted DDMM

### Interactive Quiz

A quiz question may have one or multiple correct answers, or may require you to input a small amount of text.

## Testing

There are several unit test classes that make use of the JUnit library to run. These are in the test directory.

