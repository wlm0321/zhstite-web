/*    */ package WEB.com.insigma.siis.local.module.fundcollection.landpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentBS;
/*    */ import com.insigma.siis.local.module.fundcollection.landpayment.LandPayMentDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LandIncomeMentVS
/*    */   extends VSSupport
/*    */ {
/*    */   private Long sno;
/*    */   
/*    */   public boolean checkAac001Ac38(Long aac001) throws AppException {
/* 27 */     Query query = HBUtil.getHBSession().createQuery(
/* 28 */         "from Ac38 a where   a.aac001=:aac001 and a.aaa121='A21001'");
/* 29 */     query.setLong("aac001", aac001.longValue());
/* 30 */     List<Ac38> ac45Lst = query.list();
/* 31 */     if (ac45Lst == null || ac45Lst.isEmpty()) {
/* 32 */       return true;
/*    */     }
/* 34 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Object incomesave(LandPayMentDTO dto) throws AppException {
/* 41 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 42 */     logDto.setAaa121(dto.getAaa121());
/* 43 */     dto.setAac001(dto.getAac001_1());
/*    */     
/*    */     try {
/* 46 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 47 */       dto.setAaz002(this.sno);
/* 48 */     } catch (Exception e) {
/* 49 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 51 */     (new LandPayMentBS()).incomesave(dto);
/* 52 */     AuditManager.addAudit(this.sno);
/* 53 */     PrintManager.addBillPrint("JX01019009", "", "aac001 " + dto.getAac001(), true, 1);
/* 54 */     PrintManager.addBillPrint("JX01019010", "", "aac001 " + dto.getAac001(), true, 1);
/* 55 */     PrintManager.addBillPrint("JX01019011", "", "aac001 " + dto.getAac001(), true, 1);
/* 56 */     PrintManager.addBillPrint("JX01019012", "", "aac001 " + dto.getAac001(), true, 1);
/* 57 */     return this.sno;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\landpayment\LandIncomeMentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
