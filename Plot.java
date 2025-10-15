public class Plot{
public enum PlotType{
RES_5_MARLA,RES_10_MARLA,RES_1_KANAL,COMM_SHOP,COMM_OFFICE,PARKING;

}
String id;
private PlotType type;
int row;
int col;
boolean Available;

public static final int priceRES_5_MARLA=4000000;
public static final int priceRES_10_MARLA=7500000;
public static final int priceRES_1_KANAL=14000000;
public static final int priceCOMM_SHOP=3000000;
public static final int priceCOMM_OFFICE=5000000;
public static final int pricePARKING=200000;

Plot(int row,int col,int id,boolean Available,PlotType plottype){
this.row=row;
this.col=col;
this.id=makeId(row,col);
this.Available=true;
this.type=type;


}
String getId(){return id;}
PlotType getType(){return type;}
boolean getAvailable(){return Available;}
public String makeId(int row,int col){
return row+"-"+String.format("%3d",col);}

public int priceAccordingToType(PlotType type){
if(type==PlotType.RES_5_MARLA)
{return priceRES_5_MARLA;}
if(type==PlotType.RES_10_MARLA)
{return priceRES_10_MARLA;}
if(type==PlotType.RES_1_KANAL)
{return priceRES_1_KANAL;}
if(type==PlotType.COMM_SHOP)
{return priceCOMM_SHOP;}
if(type==PlotType.COMM_OFFICE)
{return priceCOMM_OFFICE;}
if(type==PlotType.PARKING)
{return pricePARKING;}
return 0;
}
public boolean book(){
if(!Available)
{Available=false;
return false;}
return true;}

public boolean cancel (){
if(Available)
{Available=true;
return true;}
return false;}
public String toString(){
return String.format("%s",makeId(row,col),Available?"AVAILABLE":"BOOKED");}
}