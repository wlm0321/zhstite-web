/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.civilbatchadjust;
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
/*    */ public class CivilBatchAdjustBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/* 16 */     List<Aa10> list = new ArrayList<Aa10>();
/* 17 */     HBSession session = HBUtil.getHBSession();
/* 18 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*    */ 
/*    */       
/* 21 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/* 22 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 23 */     for (Object[] obj : it) {
/* 24 */       if (obj != null) {
/* 25 */         Aa10 aa10 = new Aa10();
/* 26 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/* 27 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/* 28 */         list.add(aa10);
/*    */       } 
/*    */     } 
/* 31 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\civilbatchadjust\CivilBatchAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
