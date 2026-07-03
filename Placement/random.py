import random

def rock_paper_scissors():
    choices = ['rock','paper','scissor']
    computer_choice = random.choice(choices)

    player_choice = input("Enter rock, paper, or scissor :").lower()
    print(f"Computer Choose : {computer_choice}")

    if (player_choice == computer_choice):
        print("It's Tie")
    elif (player_choice == 'rock' and computer_choice == 'scissor') or\
        (player_choice == 'paper' and computer_choice == 'rock') or\
        (player_choice == 'scissor' and computer_choice == 'paper'):
        print("You Win!")
    else:
        print("You Lose!")

    play_again = input("Do You Want to Play again? (yes/no)").lower()
    if play_again == 'yes':
        rock_paper_scissors() 
    
rock_paper_scissors()
