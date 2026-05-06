/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.recovery;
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
/*    */ import com.insigma.siis.local.module.civilmgmt.recovery.RecoveryDTO;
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
/*    */ 
/*    */ public class RecoveryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public RecoveryDTO canChange(Long aac001) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     RecoveryDTO dto = new RecoveryDTO();
/* 31 */     Df01 df01 = (Df01)sess.createQuery("from Df01 where aae116 in ('1','2') and aac001 = " + aac001).uniqueResult();
/* 32 */     if (df01 == null) {
/* 33 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏆傚仠鎴栫粓姝㈠彂鏀剧殑淇℃伅锛?);
/*    */     }
/* 35 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001 = " + aac001).uniqueResult();
/* 36 */     if (ac01 != null) {
/* 37 */       dto.setAae135(ac01.getAae135());
/* 38 */       dto.setAac003(ac01.getAac003());
/* 39 */       dto.setAac001(aac001);
/* 40 */       dto.setAaz001(df01.getAaz001());
/*    */     } 
/*    */     
/* 43 */     Ab01 ab01 = (Ab01)sess.createQuery("from Ab01 where aaz001 = " + df01.getAaz001()).uniqueResult();
/* 44 */     if (ab01 != null) {
/* 45 */       dto.setAab001(ab01.getAab001());
/*    */     }
/*    */     
/* 48 */     Ae10 ae10 = (Ae10)sess.createQuery("from Ae10 where aaz001 = " + df01.getAaz001()).uniqueResult();
/* 49 */     if (ae10 != null) {
/* 50 */       dto.setAab004(ae10.getAab004());
/*    */     }
/* 52 */     return dto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RecoveryDTO dto) throws AppException {
/* 62 */     Long aaz002 = BusinessLogBS.initializeBusLog("df0002", "2");
/* 63 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "DF05");
/* 64 */     HBSession sess = HBUtil.getHBSession();
/* 65 */     String adf050 = "";
/* 66 */     String aae116 = "";
/* 67 */     if (dto.getAae160().equals("7002")) {
/* 68 */       adf050 = "04";
/* 69 */       aae116 = "0";
/*    */     } 
/* 71 */     Df01 df01 = (Df01)sess.createQuery("from Df01 where aae116 in ('1','2') and aac001 = " + dto.getAac001()).uniqueResult();
/* 72 */     if (df01 != null) {
/* 73 */       df01.setAae116(aae116);
/* 74 */       sess.update(df01);
/*    */     } 
/* 76 */     Df05 df = new Df05();
/* 77 */     df.setAac001(dto.getAac001());
/* 78 */     df.setAae013(dto.getAae013());
/* 79 */     df.setAae035(Long.valueOf(Long.parseLong(dto.getAae035())));
/* 80 */     Date date = new Date();
/* 81 */     df.setAae036(date);
/* 82 */     df.setAae160(dto.getAae160());
/* 83 */     df.setAaz001(dto.getAaz001());
/* 84 */     df.setAaz308(aaz308);
/* 85 */     df.setAdf050(adf050);
/* 86 */     df.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 87 */     sess.save(df);
/* 88 */     sess.flush();
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\recovery\RecoveryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
