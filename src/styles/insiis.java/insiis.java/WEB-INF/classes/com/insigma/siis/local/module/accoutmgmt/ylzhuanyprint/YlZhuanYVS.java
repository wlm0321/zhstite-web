/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.ylzhuanyprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.accountmanage.entity.Ylprint;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa50;
/*    */ import com.insigma.siis.local.module.accoutmgmt.ylzhuanyprint.YlZhuanYForm;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class YlZhuanYVS
/*    */   extends VSSupport {
/*    */   public Long save(YlZhuanYForm ylfrom) throws Exception {
/*    */     Long aaz002;
/*    */     try {
/* 20 */       aaz002 = BusinessLogBS.initializeBusLog("A14928", "1");
/* 21 */     } catch (Exception e) {
/* 22 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 24 */     HBSession session = HBUtil.getHBSession();
/* 25 */     Ylprint ylprint = new Ylprint();
/* 26 */     ylprint.setXlh(Long.valueOf(HBUtil.getSequence("SQ_PRINTXLH")));
/* 27 */     ylprint.setAaz002(aaz002);
/* 28 */     ylprint.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 29 */     ylprint.setAae036(HBUtil.getSysdate());
/* 30 */     ylprint.setAaz002s(Long.valueOf(Long.parseLong(ylfrom.getAaz002())));
/* 31 */     session.save(ylprint);
/* 32 */     session.flush();
/* 33 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 41 */     HBSession session = HBUtil.getHBSession();
/* 42 */     Query query_aa50 = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 43 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 44 */     List<Aa50> list_aa50 = query_aa50.list();
/* 45 */     for (int i = 0; i < list_aa50.size(); i++);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 54 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\ylzhuanyprint\YlZhuanYVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
