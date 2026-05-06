/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.ReplacementModule;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.comm.entity.Aa10;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReplacementModuleBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/* 18 */     List<Aa10> list = new ArrayList<Aa10>();
/* 19 */     HBSession session = HBUtil.getHBSession();
/* 20 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*    */ 
/*    */       
/* 23 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/* 24 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 25 */     for (Object[] obj : it) {
/* 26 */       if (obj != null) {
/* 27 */         Aa10 aa10 = new Aa10();
/* 28 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/* 29 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/* 30 */         list.add(aa10);
/*    */       } 
/*    */     } 
/* 33 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\ReplacementModule\ReplacementModuleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
