/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocateMonthlyDrgsPrint;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AllcoateMonthlyDrgsPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<String> divideIntoGroupsByAaz107(String aaz272) throws AppException {
/* 24 */     List<String> list = new ArrayList<String>();
/* 25 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 27 */     List<String> listaaa = new ArrayList<String>();
/* 28 */     String[] ss = aaz272.split(",");
/* 29 */     for (int i = 0; i < ss.length; i++) {
/* 30 */       listaaa.add(ss[i]);
/*    */     }
/* 32 */     SQLQuery query = sess.createSQLQuery(" Select a.Aaz107  From (Select Aaz107  From (Select Aaz107 From Kf20  Where Aaz272 In (:aaz272) Union All Select Aaz107 From Kf24 Where Aaz272 In (:aaz272)) Group By Aaz107) a, Kb01 b Where a.Aaz107 = b.Aaz107 Order By To_Number(Akb030), To_Number(Ekf004), To_Number(Akb031) ");
/* 33 */     query.setParameterList("aaz272", listaaa);
/* 34 */     Iterator ite = query.list().iterator();
/*    */     
/* 36 */     List<String> list1 = new ArrayList<String>();
/* 37 */     if (!ite.hasNext())
/* 38 */       throw new AppException("鏈壘鍒板尰闄㈢紪鐮?); 
/* 39 */     while (ite.hasNext()) {
/* 40 */       Object obj = ite.next();
/* 41 */       String aaz107_1 = obj.toString();
/* 42 */       list1.add(aaz107_1);
/*    */     } 
/*    */     
/* 45 */     for (int j = 0; j < list1.size(); j++) {
/* 46 */       SQLQuery query1 = sess.createSQLQuery(" Select a.aaz272,b.aae044 From kf20 a left join kb01 b on a.aaz107=b.aaz107 Where a.aaz272 In (:aaz272) And a.aaz107=:aaz107 union all Select a.aaz272,b.aae044 From kf24 a left join kb01 b on a.aaz107=b.aaz107 Where a.aaz272 In (:aaz272) And a.aaz107=:aaz107  ");
/* 47 */       query1.setParameterList("aaz272", listaaa);
/* 48 */       query1.setLong("aaz107", Long.valueOf(list1.get(j)).longValue());
/* 49 */       Iterator<Object[]> ite1 = query1.list().iterator();
/*    */       
/* 51 */       String aaz272_1 = "";
/* 52 */       String aaz272_2 = "";
/* 53 */       String aae044_1 = "";
/* 54 */       if (!ite1.hasNext())
/* 55 */         throw new AppException("鏈壘鍒扮粨绠梚d"); 
/* 56 */       while (ite1.hasNext()) {
/* 57 */         Object[] obj = ite1.next();
/* 58 */         aaz272_1 = obj[0].toString();
/* 59 */         aaz272_2 = String.valueOf(aaz272_2) + "," + aaz272_1;
/*    */         
/* 61 */         aae044_1 = obj[1].toString();
/*    */       } 
/*    */       
/* 64 */       list.add(String.valueOf(aae044_1) + aaz272_2);
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 74 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocateMonthlyDrgsPrint\AllcoateMonthlyDrgsPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
