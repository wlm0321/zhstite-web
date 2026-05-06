/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.stopsixmonths;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopInfoDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class SixMonthsStopVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void sixstopsave(StopInfoDTO svdto) throws AppException {
/*    */     Date aae035;
/*    */     String akc021;
/* 27 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     SysCal syscal = new SysCal();
/* 30 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 31 */     PeopertyDTO dto_old = sxAlter.getPeopertyDTO(svdto.getAac001());
/* 32 */     String eac070 = "0";
/* 33 */     Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 34 */     query_ac02.setLong("aac001", svdto.getAac001().longValue());
/*    */     
/* 36 */     if (svdto.getAae030().longValue() != 0L) {
/* 37 */       aae035 = DateUtil.compactStringToDate(String.valueOf(svdto.getAae030() + "01"));
/*    */     } else {
/* 39 */       aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*    */     } 
/*    */     
/* 42 */     List<Ac02> ac02Lst = query_ac02.list();
/* 43 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 44 */       Ac02 ac02 = ac02Lst.get(0);
/* 45 */       eac070 = ac02.getEac070();
/*    */     } 
/*    */     
/*    */     try {
/* 49 */       akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(svdto.getAac001()), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 50 */     } catch (Exception e) {
/* 51 */       throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*    */     } 
/*    */ 
/*    */     
/* 55 */     sxbs.audit3(svdto.getAac001(), akc021);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\stopsixmonths\SixMonthsStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
