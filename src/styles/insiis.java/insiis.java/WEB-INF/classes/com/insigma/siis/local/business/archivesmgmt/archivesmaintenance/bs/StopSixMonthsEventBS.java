/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.Ac23DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.stopsixmonths.StopInfoDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StopSixMonthsEventBS
/*    */   extends BSSupport
/*    */ {
/*    */   public Object save(StopInfoDTO dto) throws AppException {
/* 33 */     HBSession session = HBUtil.getHBSession();
/* 34 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 35 */     eventDto.setAaz002(dto.getAaz002());
/* 36 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 37 */     ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 38 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/*    */     
/* 40 */     List<Ac23DTO> list = dto.getList();
/* 41 */     for (int i = 0; i < list.size(); i++) {
/* 42 */       Long aaz308 = ((Ac23DTO)list.get(i)).getAaz308();
/* 43 */       Long aac001 = ((Ac23DTO)list.get(i)).getAac001();
/* 44 */       String eac160 = ((Ac23DTO)list.get(i)).getEac160();
/* 45 */       Ac23 ac23 = bs.findStopInfo(aaz308);
/* 46 */       ac23.setEad164("1");
/* 47 */       ac23.setAaz002(dto.getAaz002());
/* 48 */       ac23.setEac160(eac160);
/* 49 */       session.update(ac23);
/* 50 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(ac23.getAae030() + "01"));
/* 51 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*    */       
/* 53 */       String eac070 = "0";
/* 54 */       Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 55 */       query_ac02.setLong("aac001", aac001.longValue());
/* 56 */       List<Ac02> ac02Lst = query_ac02.list();
/* 57 */       if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 58 */         Ac02 ac02 = ac02Lst.get(0);
/* 59 */         eac070 = ac02.getEac070();
/*    */       } 
/* 61 */       if (eac160.equals("1")) {
/*    */         String akc021; try {
/* 63 */           akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 64 */         } catch (Exception e) {
/* 65 */           throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*    */         } 
/*    */ 
/*    */         
/* 69 */         sxbs.audit3(aac001, akc021);
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 81 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\StopSixMonthsEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
