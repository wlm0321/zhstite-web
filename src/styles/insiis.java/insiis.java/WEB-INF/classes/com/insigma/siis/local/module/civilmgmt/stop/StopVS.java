/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.stop;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df01;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df05;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.module.civilmgmt.stop.StopDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StopVS
/*    */   extends VSSupport
/*    */ {
/*    */   public StopDTO canChange(Long aac001) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     StopDTO dto = new StopDTO();
/* 30 */     Df01 df01 = (Df01)sess.createQuery("from Df01 where aae116 = '0' and aac001 = " + aac001).uniqueResult();
/* 31 */     if (df01 == null) {
/* 32 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪姝ｅ父鍙戞斁鐨勪俊鎭紒");
/*    */     }
/* 34 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = " + aac001).uniqueResult();
/* 35 */     if (ac01 != null) {
/* 36 */       dto.setAae135(ac01.getAae135());
/* 37 */       dto.setAac003(ac01.getAac003());
/* 38 */       dto.setAac001(aac001);
/* 39 */       dto.setAaz001(df01.getAaz001());
/*    */     } 
/*    */     
/* 42 */     Ab01 ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = " + df01.getAaz001()).uniqueResult();
/* 43 */     if (ab01 != null) {
/* 44 */       dto.setAab001(ab01.getAab001());
/*    */     }
/*    */     
/* 47 */     Ae10 ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = " + df01.getAaz001()).uniqueResult();
/* 48 */     if (ae10 != null) {
/* 49 */       dto.setAab004(ae10.getAab004());
/*    */     }
/* 51 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(StopDTO dto) throws AppException {
/* 61 */     Long aaz002 = BusinessLogBS.initializeBusLog("df0002", "2");
/* 62 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "DF05");
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     String adf050 = "";
/* 65 */     String aae116 = "";
/* 66 */     if (dto.getAae160().equals("7003")) {
/* 67 */       adf050 = "02";
/* 68 */       aae116 = "1";
/* 69 */     } else if (dto.getAae160().equals("7004")) {
/* 70 */       adf050 = "03";
/* 71 */       aae116 = "2";
/*    */     } 
/* 73 */     Df01 df01 = (Df01)sess.createQuery("from Df01 where aae116 = '0' and aac001 = " + dto.getAac001()).uniqueResult();
/* 74 */     if (df01 != null) {
/* 75 */       df01.setAae116(aae116);
/* 76 */       sess.update(df01);
/*    */     } 
/* 78 */     Df05 df = new Df05();
/* 79 */     df.setAac001(dto.getAac001());
/* 80 */     df.setAae013(dto.getAae013());
/* 81 */     df.setAae035(Long.valueOf(Long.parseLong(dto.getAae035())));
/* 82 */     Date date = new Date();
/* 83 */     df.setAae036(date);
/* 84 */     df.setAae160(dto.getAae160());
/* 85 */     df.setAaz001(dto.getAaz001());
/* 86 */     df.setAaz308(aaz308);
/* 87 */     df.setAdf050(adf050);
/* 88 */     df.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 89 */     sess.save(df);
/* 90 */     sess.flush();
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\stop\StopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
