/*     */ package WEB.com.insigma.siis.local.module.fundcollection.specialpersonback;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealterverify.PensionInsuredBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpecialPersonBackVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<Ac20DTO> getPersonnelEndowmentInfo(Long aac001, Long aaz001) throws AppException {
/*  45 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  46 */     List<Ac20DTO> ac20Lst = new ArrayList<Ac20DTO>();
/*  47 */     if (list == null || list.isEmpty()) {
/*  48 */       throw new AppException("璇ヤ汉鍛樻病鏈夊吇鑰佸弬淇濅俊鎭?");
/*     */     }
/*  50 */     for (int i = 0; i < list.size(); i++) {
/*  51 */       if (((Ac20DTO)list.get(i)).getAae140().equals("10")) {
/*  52 */         Ac20DTO dto = list.get(i);
/*  53 */         ac20Lst.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     if (ac20Lst != null && !ac20Lst.isEmpty()) {
/*  58 */       return ac20Lst;
/*     */     }
/*  60 */     throw new AppException("璇ヤ汉鍛樻病鏈夊吇鑰佸弬淇濅俊鎭?");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkEaz133(Long aaz001) throws AppException {
/*  66 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXing(Long aac001) throws AppException {
/*  76 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  77 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> lowEndowmentcalculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133, String aab034, Double aic020, Double aaa116) throws AppException {
/*  88 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  89 */     JSONArray jList = JSONArray.fromObject(grid);
/*  90 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/*  91 */     dto.setAaa115(aaa115);
/*  92 */     dto.setAaa121(aaa121);
/*  93 */     dto.setEaz133(eaz133);
/*  94 */     if (aaa116.doubleValue() != 0.0D) {
/*  95 */       aic020 = Double.valueOf(aic020.doubleValue() * aaa116.doubleValue());
/*     */     }
/*  97 */     for (int i = 0; i < jList.size(); i++) {
/*  98 */       JSONObject jObj = jList.getJSONObject(i);
/*  99 */       boolean checked = jObj.getBoolean("check");
/* 100 */       if (checked) {
/* 101 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 102 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 103 */         double eaa048 = jObj.getDouble("eaa048");
/* 104 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 105 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 106 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 107 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 108 */         String aac003 = jObj.getString("aac003");
/* 109 */         String aae140 = jObj.getString("aae140");
/* 110 */         String ezd001 = jObj.getString("ezd001");
/* 111 */         String aab033 = jObj.getString("aab033");
/* 112 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020.doubleValue(), eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 115 */     return bs.calculates(aab034, aic020, dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/* 123 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 124 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 125 */     logDto.setAaa121(dto.getAaa121());
/* 126 */     List<Ac45DTO> list = bs.calculates(dto.getAab034(), dto.getAic008(), dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 127 */     if (list == null || list.size() < 1) {
/* 128 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 131 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 132 */       dto.setSno(this.sno);
/* 133 */     } catch (Exception e) {
/* 134 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 136 */     (new PensionInsuredBS()).savesc(dto);
/* 137 */     (new DeferredContrApplyBS(this.sno)).savesp(list, dto.getAab034());
/* 138 */     AuditManager.addAudit(this.sno);
/* 139 */     PrintManager.addBillPrint("JX01010921", "", "sno " + this.sno, true, 1);
/* 140 */     PrintManager.addBillPrint("JX0100922", "", "sno " + this.sno, true, 1);
/*     */     
/* 142 */     PrintManager.addBillPrint("JX01019004", "", "sno " + this.sno, true, 1);
/* 143 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 148 */     HBSession sess = HBUtil.getHBSession();
/* 149 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 150 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002 ");
/* 151 */     query.setLong("aaz002", businessID.longValue());
/* 152 */     List<Aa50> listAa50 = query.list();
/* 153 */     if (listAa50.size() <= 0) {
/* 154 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 156 */     for (int i = 0; i < listAa50.size(); i++) {
/* 157 */       Aa50 aa50 = listAa50.get(i);
/* 158 */       if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 159 */         sxbs.load(aa50.getAaz308());
/* 160 */         sxbs.audit11();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 188 */     sess.flush();
/* 189 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */     
/* 191 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int checkAc38Info(Long aac001) throws AppException {
/* 200 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 201 */     return bs.checkAc38Info(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\specialpersonback\SpecialPersonBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
