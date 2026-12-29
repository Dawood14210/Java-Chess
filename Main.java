import java.util.*;

public class Main{
	public static void main(String[] args){
		Scanner in=new Scanner(System.in);
		String[][] board={{"R1","H1","B1","Q1","  ","B1","H1","R1"},
						  {"P1","P1","P1","P1","P1","P1","P1","P1"},
						  {"  ","  ","  ","  ","K1","  ","  ","  "},
						  {"  ","  ","  ","  ","  ","  ","P2","  "},
						  {"  ","  ","  ","  ","K2","  ","  ","  "},
						  {"  ","  ","  ","  ","  ","  ","  ","  "},
						  {"P2","P2","P2","P2","P2","P2","P2","P2"},
						  {"R2","H2","B2","Q2","K2","B2","H2","R2"}};
		printBoard(board);
		String selectedPiece="";

		while (true) {
			boolean exitLoopPlayer1=false;
			boolean exitLoopPlayer2=false;
			System.out.println("Q to quit");
			String quit=in.nextLine();
			if(quit.equals("Q"))
				break;
			while (!exitLoopPlayer1){
				int[] player1MoveBefore;
				int[] player1MoveAfter;
				if(isInCheck(board, "2"))
					System.out.println("You are in Check");
				//Selecting piece to move
				while(true){
					System.out.print("Select Piece to Move Player1: ");
					String player1Before=in.next();
					if(isMoveValidBefore(player1Before, board,"1")){
						player1MoveBefore=moveInterpretor(player1Before);
						if(board[player1MoveBefore[1]][player1MoveBefore[0]].equals("  "))
							System.out.println("There is no piece here");
						else{
							selectedPiece=board[player1MoveBefore[1]][player1MoveBefore[0]];
							board[player1MoveBefore[1]][player1MoveBefore[0]]="  ";
							break;
						}
					}
					else
						System.out.println("Invalid Move");
				}
				//Where to move the piece
				while (true) {
					System.out.print("Enter Move Player1(-99 to select piece again):");
					String player1After=in.next();
					if(player1After.equals("-99")){
						board[player1MoveBefore[1]][player1MoveBefore[0]]=selectedPiece;
						break;
					}
					if(isMoveValidAfter(player1After, board,"1",player1MoveBefore,selectedPiece)){
						player1MoveAfter=moveInterpretor(player1After);
						board[player1MoveAfter[1]][player1MoveAfter[0]]=selectedPiece;
						selectedPiece="";
						exitLoopPlayer1=true;
						break;
					}
					else
						System.out.println("Invalid Move");
				}
			}
			printBoard(board);
			while (!exitLoopPlayer2){
				int[] player2MoveBefore;
				int[] player2MoveAfter;
				if(isInCheck(board, "1"))
					System.out.println("You are in Check");
				//Selecting piece to move
				while(true){
					System.out.print("Select Piece to Move Player2: ");
					String player2Before=in.next().toLowerCase();
					if(isMoveValidBefore(player2Before, board,"2")){
						player2MoveBefore=moveInterpretor(player2Before);
						if(board[player2MoveBefore[1]][player2MoveBefore[0]].equals("  "))
							System.out.println("There is no piece here");
						else{
							selectedPiece=board[player2MoveBefore[1]][player2MoveBefore[0]];
							board[player2MoveBefore[1]][player2MoveBefore[0]]="  ";
							break;
						}
					}
					else
						System.out.println("Invalid Move");
				}
				//Where to move the piece
				while (true) {
					System.out.print("Enter Move Player2(-99 to select piece again):");
					String player2After=in.next().toLowerCase();
					if(player2After.equals("-99")){
						board[player2MoveBefore[1]][player2MoveBefore[0]]=selectedPiece;
						break;
					}
					if(isMoveValidAfter(player2After, board,"2",player2MoveBefore,selectedPiece)){
						player2MoveAfter=moveInterpretor(player2After);
						board[player2MoveAfter[1]][player2MoveAfter[0]]=selectedPiece;
						selectedPiece="";
						exitLoopPlayer2=true;
						break;
					}
					else
						System.out.println("Invalid Move");
				}
			}
			printBoard(board);		
		}
		in.close();
	}
	
	public static void printBoard(String[][] board){
		int count=0;
		int ch=97;
		System.out.print(" ");
		for(int i=0;i<8;i++){
			System.out.printf("   %c ",(char)ch);
			ch++;
		}
		System.out.println();
		for(int i=0;i<16;i++){	
			if(i%2==0){
				System.out.print(" +----+----+----+----+----+----+----+----+");
			}
			else{
				System.out.print(i/2+1);
				for(int j=0;j<8;j++){
					System.out.print("| "+board[count][j]+" ");
				}
				count++;
				System.out.print("|");
			}
			System.out.println();
		}
		System.out.println(" +----+----+----+----+----+----+----+----+");
	}
	public static boolean isMoveValidBefore(String moveString,String[][] board,String player){
		if(moveString.length()!=2){
			return false;
		}
		int[] move=moveInterpretor(moveString);
		
		if(!board[move[1]][move[0]].contains(player) && !board[move[1]][move[0]].equals("  ")){
			System.out.println("Choose Your Own Piece!!!");
			return false;
		}
		if(move[1]>=0 && move[1]<=7 && move[0]>=0 && move[0]<=7)
			return true;
		else
			return false;
		
	}

	public static boolean isMoveValidAfter(String moveString,String[][] board,String player,int[] moveBefore, String selectedPiece){
		boolean isValid=false;
		//copying the board
		String[][] copy = new String[board.length][];
		for(int i=0;i<8;i++){
			copy[i]=Arrays.copyOf(board[i],board[i].length);
		}
		int[] move=moveInterpretor(moveString);
		copy[move[1]][move[0]]=selectedPiece;
		
		if(moveString.length()!=2){
			return false;
		}
		
		if(board[move[1]][move[0]].contains(player) || board[move[1]][move[0]].contains("K")){
			return false;
		}
		if(move[1]>=0 && move[1]<=7 && move[0]>=0 && move[0]<=7){
			selectedPiece=""+selectedPiece.charAt(0);
			switch (selectedPiece) {
				case "P":
					isValid = pawnMoves(board, move,moveBefore,player);
					break;
				case "R":
					isValid = rookMoves(board, move, moveBefore, player);
					break;
				case "B":
					isValid = bishopMoves(board, move, moveBefore, player);
					break;
				case "K":
					isValid = kingMoves(board, move, moveBefore, player);
					break;
				case "Q":
					isValid = queenMoves(board, move, moveBefore, player);
					break;
				case "H":
					isValid = knightMoves(board, move, moveBefore, player);
					break;
			}
		}
		else
			return false;
		if(isValid){
			String opponent="1";
			if(player.equals("1"))
				opponent="2";
			if(!isInCheck(copy, opponent)){
				return true;
			}
			else{
				System.out.println("Your King is in check.");
				return false;
			}
		}
			return false;
		
	}
	//Translate move to its x and y values(a1={0,0})
	public static int[] moveInterpretor(String moveString){
		int move[]=new int[2];
		String[] parts=moveString.split("");
		move[1]=Integer.valueOf(parts[1])-1;
		switch (parts[0]) {
			case "a":
				move[0]=0;
				break;
			case "b":
				move[0]=1;
				break;
			case "c":
				move[0]=2;
				break;
			case "d":
				move[0]=3;
				break;
			case "e":
				move[0]=4;
				break;
			case "f":
				move[0]=5;
				break;
			case "g":
				move[0]=6;
				break;
			case "h":
				move[0]=7;
				break;
			default:
				move[0]=-99;
				break;
		}
		return move;
	}

	//pawn
	public static boolean pawnMoves(String[][] board,int[] move,int[] moveBefore,String player){
		int moveSpaces=1;
		if(player=="1"){
			for(int i=0;i<8;i++){
				if(moveBefore[0]==i && moveBefore[1]==1){
					moveSpaces=2;
					break;
				}
			}
			if(move[1]<=moveBefore[1]+moveSpaces && move[1]>moveBefore[1]){
				if(move[0]==moveBefore[0]){
					if(board[move[1]][move[0]].equals("  ") && board[moveBefore[1]+1][moveBefore[0]].equals("  "))
						return true;
					else
						return false;
				}
				else{
					if(move[1]==moveBefore[1]+1){
						if(moveBefore[0]!=7 && !board[moveBefore[1]+1][moveBefore[0]+1].equals("  ") && !board[moveBefore[1]+1][moveBefore[0]+1].contains(player)){
						return true;
						}
						else if(moveBefore[0]!=0 && !board[moveBefore[1]+1][moveBefore[0]-1].equals("  ") && !board[moveBefore[1]+1][moveBefore[0]-1].contains(player)){
							return true;
						}
						else
							return false;
					}
					else
						return false;
				}
			}
			else{
				return false;
			}
		}
		else{
			for(int i=0;i<8;i++){
				if(moveBefore[0]==i && moveBefore[1]==6){
					moveSpaces=2;
					break;
				}
			}
			if(move[1]>=moveBefore[1]-moveSpaces && move[1]<moveBefore[1]){
				if(move[0]==moveBefore[0]){
					if(board[move[1]][move[0]].equals("  ") && board[moveBefore[1]-1][moveBefore[0]].equals("  "))
						return true;
					else
						return false;
				}
				else{
					if(move[1]==moveBefore[1]-1){
						if(moveBefore[0]!=7 && !board[moveBefore[1]-1][moveBefore[0]+1].equals("  ") && !board[moveBefore[1]-1][moveBefore[0]+1].contains(player)){
						return true;
						}
						else if(moveBefore[0]!=0 && !board[moveBefore[1]-1][moveBefore[0]-1].equals("  ") && !board[moveBefore[1]-1][moveBefore[0]-1].contains(player)){
							return true;
						}
						else
							return false;
					}
					else
						return false;
				}
			}
			else{
				return false;
			}
		}
	}

	//Rook
	public static boolean rookMoves(String[][] board,int[] move,int[] moveBefore,String player){
		
		if(move[0]==moveBefore[0] || move[1]==moveBefore[1]){
			//upper side
			for(int i=moveBefore[1];i<8;i++){
				if(board[i][move[0]].equals("  ")){
					if(move[1]==i)
						return true;
					if(!board[i][move[0]].equals("  "))
						break;
				}
				else{
					if(move[1]==i && !board[i][move[0]].contains(player)){
						return true;
					}
				}
			}
			//lowerside
			for(int i=moveBefore[1];i>=0;i--){
				if(board[i][move[0]].equals("  ")){
					if(move[1]==i)
						return true;
					if(!board[i][move[0]].equals("  "))
						break;
				}
				else{
					if(move[1]==i && !board[i][move[0]].contains(player)){
						return true;
					}
				}
			}

			//Right side
			for(int i=moveBefore[0];i<8;i++){
				if(board[move[1]][i].equals("  ")){
					if(move[0]==i)
						return true;
					if(!board[move[1]][i].equals("  "))
						break;
				}
				else{
					if(move[0]==i && !board[move[1]][i].contains(player)){
						return true;
					}
				}
			}

			//left side
			for(int i=moveBefore[0];i>=0;i--){
				if(board[move[1]][i].equals("  ")){
					if(move[0]==i)
						return true;
					if(!board[move[1]][i].equals("  "))
						break;
				}
				else{
					if(move[0]==i && !board[move[1]][i].contains(player)){
						return true;
					}
				}
			}
		}
		return false;
	}

	//bishop
	public static boolean bishopMoves(String[][] board,int[] move,int[] moveBefore,String player){
		//lower right side
		for(int i=1;i<8;i++){
			if(moveBefore[0]+i<8 && moveBefore[1]+i<8){
				if(board[moveBefore[1]+i][moveBefore[0]+i].equals("  ")){
					if(move[1]==moveBefore[1]+i && move[0]==moveBefore[0]+i)
						return true;

				}
				else{
					if(move[1]==moveBefore[1]+i && move[0]==moveBefore[0]+i && !board[i][move[0]].contains(player)){
						return true;
					}
					break;
				}
			}
		}
		//lower left side
		for(int i=0;i<8;i++){
			if(moveBefore[0]-i>=0 && moveBefore[1]+i<8){
				if(board[moveBefore[1]+i][moveBefore[0]-i].equals("  ")){
					if(move[1]==moveBefore[1]+i && move[0]==moveBefore[0]-i)
						return true;
				}
				else{
					if(move[1]==moveBefore[1]+i && move[0]==moveBefore[0]-i && !board[i][move[0]].contains(player)){
						return true;
					}
					break;
				}
			}
		}
		//Top right side
		if(moveBefore[0]!=7)
			for(int i=0;i<8;i++){
				if(moveBefore[1]-i>=0 && moveBefore[0]+i<8){
					if(board[moveBefore[1]-i][moveBefore[0]+i].equals("  ")){
						if(move[1]==moveBefore[1]-i && move[0]==moveBefore[0]+i)
							return true;
					}
					else{
						if(move[1]==moveBefore[1]-i && move[0]==moveBefore[0]+i && !board[i][move[0]].contains(player)){
							return true;
						}
						break;
					}
				}
			}
		//Top left side
		if(moveBefore[0]!=0)
			for(int i=0;i<8;i++){
				if(moveBefore[0]-i>=0 && moveBefore[1]-i>=0){
					if(board[moveBefore[1]-i][moveBefore[0]-i].equals("  ")){
						if(move[1]==moveBefore[1]-i && move[0]==moveBefore[0]-i)
							return true;
					}
					else{
						if(move[1]==moveBefore[1]-i && move[0]==moveBefore[0]-i && !board[i][move[0]].contains(player)){
							return true;
						}
						break;
					}
				}
			}
		return false;
	}

	//King moves
	public static boolean kingMoves(String[][] board,int[] move,int[] moveBefore,String player){
		if(!board[move[1]][move[0]].contains(player)){
			if(move[0]==moveBefore[0]+1 || move[0]==moveBefore[0]-1 || move[0]==moveBefore[0]){
				if(move[1]==moveBefore[1]+1 || move[1]==moveBefore[1]-1 || move[1]==moveBefore[1])
					return true;
			}
		}

		return false;
	}
	//Queen Moves
	public static boolean queenMoves(String[][] board,int[] move,int[] moveBefore,String player){
		if(rookMoves(board, move, moveBefore, player)){
			return true;
		}
		else if(bishopMoves(board, move, moveBefore, player)){
			return true;
		}
		else if(kingMoves(board, move, moveBefore, player)){
			return true;
		}

		return false;
	}
	//Knight moves
	public static boolean knightMoves(String[][] board,int[] move,int[] moveBefore,String player){
		if(board[move[1]][move[0]].contains(player))
			return false;
		if(move[1]==moveBefore[1]+2 && move[0]==moveBefore[0]+1)
			return true;
		else if(move[1]==moveBefore[1]+2 && move[0]==moveBefore[0]-1)
			return true;
		else if(move[1]==moveBefore[1]-2 && move[0]==moveBefore[0]+1)
			return true;
		else if(move[1]==moveBefore[1]-2 && move[0]==moveBefore[0]-1)
			return true;
		else if(move[1]==moveBefore[1]+1 && move[0]==moveBefore[0]+2)
			return true;
		else if(move[1]==moveBefore[1]-1 && move[0]==moveBefore[0]+2)
			return true;
		else if(move[1]==moveBefore[1]+1 && move[0]==moveBefore[0]-2)
			return true;
		else if(move[1]==moveBefore[1]-1 && move[0]==moveBefore[0]-2)
			return true;

		return false;
	}
	//pawn Check
	public static boolean pawnCheck(String[][] board,int[] position,String opponent){
		int playerSign=1;
		if(opponent=="1")
			playerSign=-1;
		if(position[1]!=0 && position[1]!=7 && (board[position[0]+playerSign][position[1]+playerSign].contains("K"+opponent) || board[position[0]+playerSign][position[1]-playerSign].contains("K"+opponent)))
			return true;
		else if(position[1]==0 && playerSign==1 && board[position[0]+1][position[1]+1].contains("K"+opponent))
			return true;
		else if(position[1]==0 && playerSign==-1 && board[position[0]-1][position[1]+1].contains("K"+opponent))
			return true;
		else if(position[1]==7 && playerSign==1 && board[position[0]+1][position[1]-1].contains("K"+opponent))
			return true;
		else if(position[1]==7 && playerSign==-1 && board[position[0]-1][position[1]-1].contains("K"+opponent))
			return true;
		else
			return false;
	}
	//rook Check
	public static boolean rookCheck(String[][] board,int[] position,String opponent){
		//bottom
		for(int i=position[0]+1;i<8;i++){
			if(board[i][position[1]].contains("K"+opponent))
				return true;
			else if(!board[i][position[1]].equals("  "))
				break;
		}
		//top
		for(int i=position[0]-1;i>=0;i--){
			if(board[i][position[1]].contains("K"+opponent))
				return true;
			else if(!board[i][position[1]].equals("  "))
				break;
		}
		//right
		for(int i=position[1]+1;i<8;i++){
			if(board[position[0]][i].contains("K"+opponent))
				return true;
			else if(!board[position[0]][i].equals("  "))
				break;
		}
		//left
		for(int i=position[1]-1;i>=0;i--){
			if(board[position[0]][i].contains("K"+opponent))
				return true;
			else if(!board[position[0]][i].equals("  "))
				break;
		}
		return false;
	}
	//Bishop check
	public static boolean bishopCheck(String[][] board,int[] position,String opponent){
		//bottom right
		for(int i=1;i<8;i++){
			if(position[0]+i<8 && position[1]+i<8){
				if(board[position[0]+i][position[1]+i].contains("K"+opponent))
					return true;
				else if(!board[position[0]+i][position[1]+i].equals("  "))
					break;
			}
		}
		//bottom left
		for(int i=1;i<8;i++){
			if(position[0]+i<8 && position[1]-i>=0){
				if(board[position[0]+i][position[1]-i].contains("K"+opponent))
					return true;
				else if(!board[position[0]+i][position[1]-i].equals("  "))
					break;
			}
		}
		//top right
		for(int i=1;i<8;i++){
			if(position[0]-i>=0 && position[1]+i<8){
				if(board[position[0]-i][position[1]+i].contains("K"+opponent))
					return true;
				else if(!board[position[0]-i][position[1]+i].equals("  "))
					break;
			}
		}
		//top left
		for(int i=1;i<8;i++){
			if(position[0]-i>=0 && position[1]-i>=0){
				if(board[position[0]-i][position[1]-i].contains("K"+opponent))
					return true;
				else if(!board[position[0]-i][position[1]-i].equals("  "))
					break;
			}
		}

		return false;
	}
	//Queen check
	public static boolean queenCheck(String[][] board,int[] position,String opponent){
		if(rookCheck(board, position, opponent) || bishopCheck(board, position, opponent))
			return true;

		return false;
		
	}
	//knight Check
	public static boolean knightCheck(String[][] board,int[] position,String opponent){

		if(position[0]+2<8 && position[1]+1<8 && board[position[0]+2][position[1]+1].contains("K"+opponent))
			return true;
		if(position[0]+1<8 && position[1]+2<8 && board[position[0]+1][position[1]+2].contains("K"+opponent))
			return true;
		if(position[0]-1>=0 && position[1]+2<8 && board[position[0]-1][position[1]+2].contains("K"+opponent))
			return true;
		if(position[0]-2>=0 && position[1]+1<8 && board[position[0]-2][position[1]+1].contains("K"+opponent))
			return true;
		if(position[0]-2>=0 && position[1]-1>=0 && board[position[0]-2][position[1]-1].contains("K"+opponent))
			return true;
		if(position[0]-1>=0 && position[1]-2>=0 && board[position[0]-1][position[1]-2].contains("K"+opponent))
			return true;
		if(position[0]+1<8 && position[1]-2>=0 && board[position[0]+1][position[1]-2].contains("K"+opponent))
			return true;
		if(position[0]+2<8 && position[1]-1>=0 && board[position[0]+2][position[1]-1].contains("K"+opponent))
			return true;

		return false;
	}
	//King check
	public static boolean kingCheck(String[][] board,int[] position,String opponent){
		if(position[0]+1<8 && board[position[0]+1][position[1]].contains("K"+opponent))
			return true;
		if(position[0]+1<8 && position[1]+1<8 && board[position[0]+1][position[1]+1].contains("K"+opponent))
			return true;
		if(position[0]+1<8 && position[1]-1>=0 && board[position[0]+1][position[1]-1].contains("K"+opponent))
			return true;
		if(position[1]+1<8 && board[position[0]][position[1]+1].contains("K"+opponent))
			return true;
		if(position[1]-1>=0 && board[position[0]][position[1]-1].contains("K"+opponent))
			return true;
		if(position[0]-1>=0 && board[position[0]-1][position[1]].contains("K"+opponent))
			return true;
		if(position[0]-1>=0 && position[1]-1>=0 && board[position[0]-1][position[1]-1].contains("K"+opponent))
			return true;
		if(position[0]-1>=0 && position[1]+1<8 && board[position[0]-1][position[1]+1].contains("K"+opponent))
			return true;
		
		return false;
	}
	//checking if player is in check
	public static boolean isInCheck(String[][] board,String player){
		for(int row=0;row<8;row++){
			for(int col=0;col<8;col++){
				if(board[row][col].contains(player)){
					String piece=""+board[row][col].charAt(0);
					int[] position ={row,col};
					String opponent="1";
					if(player=="1")
						opponent="2";
					switch (piece) {
						case "P":
								if(pawnCheck(board, position, opponent)){
									return true;
								}
								break;
						case "R":
								if(rookCheck(board, position, opponent)){
									return true;
								}
								break;
						case "B":
								if(bishopCheck(board, position, opponent)){
									return true;
								}
								break;
						case "Q":
								if(queenCheck(board, position, opponent)){
									return true;
								}
								break;
						case "H":
								if(knightCheck(board, position, opponent)){
									return true;
								}
								break;
						case "K":
								if(kingCheck(board, position, opponent)){
									return true;
								}
								break;
					}
				}
			}
		}
		return false;
	}
}