package CplexTSP;

import ilog.concert.IloNumVar;
import ilog.concert.IloNumVarType;
import ilog.concert.IloSemiContVar;
import ilog.cplex.IloCplex;


/*
决策变量的定义
 */
public class Test2 {
    public static void main(String[] args) {
        IloCplex model = null;
        try {
            model = new IloCplex();
            //0-10的单个连续型的决策变量
            IloNumVar  iloNumVar = model.numVar(0, 10);
            //定义决策变量x1,x1>=0,连续的
            IloNumVar  iloNumVar2 = model.numVar(0, Double.MAX_VALUE,"x1");
            //定义整型决策变量 >=0
            IloNumVar iloNumVar3= model.numVar(0, Double.MAX_VALUE, IloNumVarType.Int);
            //定义整型决策变量y1>=0
            IloNumVar iloNumVar4 = model.numVar(0, Double.MAX_VALUE,IloNumVarType.Int,"y1");
            //定义布尔决策变量 z1等于0或1
            IloNumVar iloNumVar5 =model.numVar(0, 1,IloNumVarType.Bool,"z1");

            //定义5个决策变量 每个决策变量的范围 0-10
            IloNumVar[] iloNumVars= model.numVarArray(5,0,10);

            //定义多个决策变量 并起名
            String[] varName = {"x", "y"};
            double[] lb = {0.0, 0.0};
            double[] ub = {Double.MAX_VALUE, Double.MAX_VALUE};
            IloNumVar[] X = model.numVarArray(2, lb, ub, varName);

            //定义多个决策变量 默认名称
            IloNumVar[] iloNumVars1=model.numVarArray(2,0,Double.MAX_VALUE);
            
            //半连续的决策变量 取值5-10或0
            IloSemiContVar iloSemiContVar = model.semiContVar(5, 10, IloNumVarType.Int.Float);

            //半连续的决策变量 整型 两个决策变量 并起名称
            IloSemiContVar[] iloSemiContVars = model.semiContVarArray(3, 10, 100, IloNumVarType.Int, varName);
        } catch (Exception e) {

        } finally {
            if (model != null) {
                model.end();
            }
        }
    }
}
