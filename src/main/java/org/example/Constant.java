package org.example;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Constant {
    private int good_return=0;          //Constant C-GOOD-RETURN
    private int row_not_found=100;      //Constant C-ROW-NOT-FOUND
    private int null_return=-305;       //Constant C-NULL-RETURN
    private int multiple_rows=-811;     //Constant C-MULTIPLE-ROWS
    private char discount='D';          //Constant C-DISCOUNT
    private char multiplier='M';        //Constant C-MULTIPLIER
    private char net_cost='N';          //Constant C-NET-COST

}
