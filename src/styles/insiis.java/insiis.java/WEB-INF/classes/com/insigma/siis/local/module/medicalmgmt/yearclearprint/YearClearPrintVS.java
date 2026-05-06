/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.yearclearprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YearClearPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<String> divideIntoGroupsByAaz107(String aaz272) throws AppException {
/* 21 */     List<String> list = new ArrayList<String>();
/* 22 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 24 */     List<String> listaaa = new ArrayList<String>();
/* 25 */     String[] ss = aaz272.split(",");
/* 26 */     for (int i = 0; i < ss.length; i++) {
/* 27 */       listaaa.add(ss[i]);
/*    */     }
/* 29 */     SQLQuery query = sess
/* 30 */       .createSQLQuery(" Select a.Aaz107 From (Select Aaz107 From (Select Aaz107 From Kf25 Where Aaz272 In (:aaz272)) Group By Aaz107) a, Kb01 b  Where a.Aaz107 = b.Aaz107 Order By To_Number(Akb030), To_Number(Ekf004), To_Number(Akb031) ");
/*    */     
/* 32 */     query.setParameterList("aaz272", listaaa);
/* 33 */     Iterator ite = query.list().iterator();
/* 34 */     List<String> list1 = new ArrayList<String>();
/* 35 */     if (!ite.hasNext())
/* 36 */       throw new AppException("鏈壘鍒板尰闄㈢紪鐮?); 
/* 37 */     while (ite.hasNext()) {
/* 38 */       Object obj = ite.next();
/* 39 */       String aaz107_1 = obj.toString();
/* 40 */       list1.add(aaz107_1);
/*    */     } 
/*    */     
/* 43 */     for (int j = 0; j < list1.size(); j++) {
/* 44 */       SQLQuery query1 = sess
/* 45 */         .createSQLQuery(" Select a.aaz272,b.aae044 From kf25 a left join kb01 b on a.aaz107=b.aaz107 Where a.aaz272 In (:aaz272) And a.aaz107=:aaz107 ");
/* 46 */       query1.setParameterList("aaz272", listaaa);
/* 47 */       query1.setLong("aaz107", Long.valueOf(list1.get(j)).longValue());
/* 48 */       Iterator<Object[]> ite1 = query1.list().iterator();
/* 49 */       String aaz272_1 = "";
/* 50 */       String aaz272_2 = "";
/* 51 */       String aae044_1 = "";
/* 52 */       if (!ite1.hasNext())
/* 53 */         throw new AppException("鏈壘鍒扮粨绠梚d"); 
/* 54 */       while (ite1.hasNext()) {
/* 55 */         Object[] obj = ite1.next();
/* 56 */         aaz272_1 = obj[0].toString();
/* 57 */         aaz272_2 = String.valueOf(aaz272_2) + "," + aaz272_1;
/*    */         
/* 59 */         aae044_1 = obj[1].toString();
/*    */       } 
/*    */       
/* 62 */       list.add(String.valueOf(aae044_1) + aaz272_2);
/*    */     } 
/* 64 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\yearclearprint\YearClearPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
