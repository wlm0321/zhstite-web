/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.querybusiness;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.CommQueryBS;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class QueryBusinessVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData querybusiness(int start, int limit) throws AppException {
/* 18 */     HBSession session = HBUtil.getHBSession();
/*    */ 
/*    */     
/* 21 */     String userid = SysUtil.getCacheCurrentUser().getUser().getUserid();
/*    */ 
/*    */     
/* 24 */     List<String> list_aaa100 = session.createSQLQuery("select aaa100 from sysuserarearef where userid='" + userid + "'").list();
/* 25 */     if (list_aaa100 != null && list_aaa100.size() > 0) {
/* 26 */       CommQueryBS bs = new CommQueryBS();
/* 27 */       String sql = "";
/* 28 */       String startSql = "";
/* 29 */       if (list_aaa100.contains("AAB301")) {
/*    */         
/* 31 */         startSql = "'鏌ョ湅:queryinfo_q|娴佺▼:loginfo'";
/* 32 */       } else if (list_aaa100.contains("EAB009")) {
/* 33 */         startSql = "'鏌ョ湅:queryinfo_z|娴佺▼:loginfo'";
/*    */       } else {
/* 35 */         startSql = "'鏌ョ湅:queryinfo'|娴佺▼:loginfo";
/*    */       } 
/* 37 */       sql = "select decode(hkc312,'1',hkc315," + startSql + ") aaa,a.hkc311,a.aac001,a.hkc001,a.functionid,a.opseno,b.aac003,b.aae135," + 
/* 38 */         "a.hkc310,a.hkc037,a.hkc184,a.hkc052,aae011,to_char(aae217,'yyyy-mm-dd') aae217 " + 
/* 39 */         "from hk25 a,ac01 b,sysuser c where a.aac001=b.aac001 and a.hkc313='0' and a.hkc312='1' and a.hkc314='1' and a.aae011=c.username" + 
/* 40 */         " and c.userid in(Select distinct a.userid From Sysuserarearef a," + 
/* 41 */         "(select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030') " + 
/* 42 */         " and aae100 = '1' ) t start with  t.aaa102 In " + 
/* 43 */         "(Select areaid From Sysuserarearef Where " + 
/* 44 */         " userid ='" + userid + "')" + 
/* 45 */         " connect by prior t.aaa102 = t.aaa105) b " + 
/* 46 */         " where a.aaa100=b.aaa100 and a.areaid=b.aaa102)";
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 65 */       return bs.query(sql, "SQL", start, limit);
/*    */     } 
/* 67 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\querybusiness\QueryBusinessVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
