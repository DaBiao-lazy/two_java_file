package CplexTSP;

import ilog.concert.IloLinearNumExpr;
import ilog.concert.IloNumExpr;
import ilog.concert.IloNumVar;
import ilog.concert.IloRange;
import ilog.cplex.IloCplex;

public class Test1 {
    public static void main(String[] args) {
        /*
        目标函数：max z=2x+3y
        约束条件：x+2y<=8
                4x<=16
                4y<=12
         边界：  x>=0, y>=0
         */
        IloCplex model = null;
        try {
            //模型
            model = new IloCplex();
            model.setName("Test1-cplex-java");

            String[] varName = {"x", "y"};
            double[] lb = {0.0, 0.0};
            double[] ub = {Double.MAX_VALUE, Double.MAX_VALUE};

            //决策变量
            IloNumVar[] X = model.numVarArray(2, lb, ub, varName);

            //目标函数
            double[] objvals = {2.0, 3.0};
            IloLinearNumExpr iloLinearNumExpr = model.scalProd(X, objvals);
            model.addMaximize(iloLinearNumExpr);

            //约束条件
            IloRange[] rng = new IloRange[3];
            IloNumExpr C1 = model.sum(
                    model.prod(1.0, X[0]),
                    model.prod(2.0, X[1])
            );
            rng[0] = model.addLe(C1, 8.0, "c1");

            IloNumExpr C2 = model.prod(4.0, X[0]);
            rng[1] = model.addLe(C2, 16.0, "c2");

            IloNumExpr C3 = model.prod(4.0, X[1]);
            rng[2] = model.addLe(C3, 12.0, "c3");

            //导出模型文件
            model.exportModel("./Test1-cplex-java.lp");

            //求解
            if (model.solve()) {
                System.out.println("解的状态：" + model.getStatus());
                System.out.println("目标函数值：" + model.getObjValue());
                //决策变量的值
                double[] x = model.getValues(X);
                double[] dj = model.getReducedCosts(X);
                for (int i = 0; i < x.length; i++) {
                    System.out.println("决策变量x" + i + ":=" + x[i] + "   " + "机会成本/缩减成本" + dj[i]);
                }

                double[] slack = model.getSlacks(rng);
                double[] pi = model.getDuals(rng);
                for (int i = 0; i < rng.length; i++) {
                    System.out.println("松弛变量slack" + i + ":=" + slack[i] + "   " + "影子价格/对偶价格" + pi[i]);
                }
            } else {
                System.out.println("求解失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("异常" + e.getMessage());
        }finally {
            //资源释放
            if (model != null) {
                model.end();
            }
        }
    }
}
