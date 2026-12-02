import java.io.*;
import java.util.StringTokenizer;




public class MainCheck
{
/*
  public static void main(String[] args) throws IOException
  {
      BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
      PrintWriter pw = new PrintWriter(System.out);




      StringTokenizer st = new StringTokenizer(r.readLine());
      int rows = Integer.parseInt(st.nextToken());
      int columns = Integer.parseInt(st.nextToken());
      int[][] board = new int[rows][columns];
     
      for(int row = 0; row < rows; row++)
      {
          st = new StringTokenizer(r.readLine());
          for(int col = 0; col < columns; col++)
          {
              board[row][col] = Integer.parseInt(st.nextToken());
          }
      }
     
      pw.write(String.valueOf(checker(board, 0, 0)));
      pw.close();
  }
*/


  public static boolean checker(int[][] board, int startX, int startY)
  {
      int rows = board.length;
      int cols = board[0].length;
      boolean[][] see = new boolean[rows][cols];
      boolean[][] flags = new boolean[rows][cols];
    
      see[startY][startX] = true;
    
      if (board[startY][startX] == 0)
      {
          zeroExpander(see, board, startX, startY);
      }


      boolean changed = true;;
      while (changed)
      {
          changed = false;
          for (int y = 0; y < rows;y++)
          {
              for (int x = 0; x < cols; x++)
              {
                  if (see[y][x] && board[y][x] != -1)
                  {
                      if (expander(see, flags, board, x, y))
                      {
                          changed = true;
                      }
                  }
              }
          }
      }
     
      for (int y = 0; y < rows; y++)
      {
          for (int x = 0; x < cols; x++)
          {
              if (board[y][x] != -1 && !see[y][x])
              {
                  return false;
              }
          }
      }
    
      return true;
  }




  public static boolean expander(boolean[][] see, boolean[][] flags, int[][] board, int x, int y)
  {
      int rows = board.length;
      int cols = board[0].length;
      boolean changed = false;
      int clue = board[y][x];
      int hiddenCount = 0;
      int flagCount = 0;




      for (int dy = -1; dy <= 1; dy++)
      {
          for (int dx = -1; dx <= 1; dx++)
          {
              int targetY = y + dy;
              int targetX = x + dx;
              if (targetY >= 0 && targetY < rows && targetX >= 0 && targetX < cols)
              {
                  if (!see[targetY][targetX] && !flags[targetY][targetX])
                  {
                      hiddenCount++;
                  }
                  if (flags[targetY][targetX])
                  {
                      flagCount++;
                  }
              }
          }
      }
      if (hiddenCount > 0 && hiddenCount ==(clue - flagCount))
      {
          for (int dy = -1; dy <= 1; dy++)
          {
              for (int dx = -1; dx <= 1; dx++)
              {
                  int targetY = y + dy;
                  int targetX = x + dx;




                  if (targetY >= 0 && targetY < rows && targetX >= 0 && targetX < cols)
                  {
                      if (!see[targetY][targetX] && !flags[targetY][targetX])
                      {
                          flags[targetY][targetX] = true;
                          changed = true;
                      }
                  }
              }
          }
      }
     
      if (flagCount == clue && hiddenCount > 0)
      {
          for (int dy = -1; dy <= 1;dy++)
          {
              for (int dx = -1; dx <= 1; dx++)
              {
                  int targetY = y + dy;
                  int targetX = x + dx;




                  if (targetY >= 0 && targetY < rows && targetX >= 0 && targetX < cols)
                  {
                      if (!see[targetY][targetX] && !flags[targetY][targetX])
                      {
                          see[targetY][targetX] = true;
                          changed = true;
                        
                          if (board[targetY][targetX] == 0)
                          {
                              zeroExpander(see, board, targetX, targetY);
                          }
                      }
                  }
              }
          }
      }




      return changed;
  }


public static int[][] zeroExpander(boolean[][] see, int[][] board, int startX, int startY)
  {
      int rows = board.length;;
      int cols = board[0].length;
      if (board[startY][startX] == 0)
      {
          for (int dy = -1; dy <= 1;dy++)
          {
              for (int dx = -1; dx <= 1;dx++)
              {
                  int targetY = startY + dy;
                  int targetX = startX + dx;
                
                  if (targetY >= 0 && targetY < rows && targetX >= 0 && targetX < cols)
                  {
                      if (!see[targetY][targetX])
                      {
                          see[targetY][targetX] =true;
                          if (!(board[targetY][targetX] != 0))
                          {
                              zeroExpander(see, board, targetX, targetY);
                          }
                      }
                  }
              }
          }
      }
      return board;
  }










}



















