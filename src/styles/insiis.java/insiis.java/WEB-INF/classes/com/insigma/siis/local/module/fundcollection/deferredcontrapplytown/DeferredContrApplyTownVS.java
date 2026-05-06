/*     */ package WEB.com.insigma.siis.local.module.fundcollection.deferredcontrapplytown;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeferredContrApplyTownVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  50 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getPersonnelInsuranceCompany(aac001);
/*  51 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/*  62 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  63 */     if (list == null || list.isEmpty())
/*  64 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濅俊鎭?"); 
/*  65 */     return list;
/*     */   }
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/*  69 */     return (new DeferredContrApplyBS()).getPersondiscontinue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/*  79 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  84 */     return (new StaffFill()).getEab014(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/*  95 */     JSONArray jList = JSONArray.fromObject(grid);
/*  96 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/*  97 */     dto.setAaa115(aaa115);
/*  98 */     dto.setAaa121(aaa121);
/*  99 */     dto.setEaz133(eaz133);
/* 100 */     for (int i = 0; i < jList.size(); i++) {
/* 101 */       JSONObject jObj = jList.getJSONObject(i);
/* 102 */       boolean checked = jObj.getBoolean("check");
/* 103 */       if (checked) {
/* 104 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 105 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 106 */         double aic020 = jObj.getDouble("aic020");
/* 107 */         double eaa048 = jObj.getDouble("eaa048");
/* 108 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 109 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 110 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 111 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 112 */         String aac003 = jObj.getString("aac003");
/* 113 */         String aae140 = jObj.getString("aae140");
/* 114 */         String ezd001 = jObj.getString("ezd001");
/* 115 */         String aab033 = jObj.getString("aab033");
/* 116 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 119 */     return (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/*     */   }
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
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/* 132 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 133 */     logDto.setAaa121(dto.getAaa121());
/* 134 */     List<Ac45DTO> list = (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 135 */     if (list == null || list.size() < 1) {
/* 136 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 139 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 140 */       dto.setSno(this.sno);
/* 141 */     } catch (Exception e) {
/* 142 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 144 */     (new DeferredContrApplyBS(this.sno)).save(list);
/* 145 */     if (dto.getAaa121().equalsIgnoreCase("A21094") || dto.getAaa121().equalsIgnoreCase("A21095") || dto.getAaa121().equalsIgnoreCase("A21096") || dto.getAaa121().equalsIgnoreCase("A21097")) {
/* 146 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 147 */       sxbs.alertEac151(((SubsequentCollectionDTO.Inner)dto.getList().get(0)).getAac001(), "EAC309", "1");
/*     */     } 
/* 149 */     if (dto.getEab009() != null || dto.getEab009() != "") {
/* 150 */       DeferredContrApplyBS bs = new DeferredContrApplyBS();
/* 151 */       bs.updateEab009(this.sno, dto.getEab009());
/*     */     } 
/* 153 */     AuditManager.addAudit(this.sno);
/* 154 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 159 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */ 
/*     */     
/* 162 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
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
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Query query = sess.createQuery("from Ac45 a where a.aaz308 in (select aa.aaz308 from Aa50 aa where a.aaz308=aa.aaz308 and aa.aaz002=:aaz002) ");
/* 180 */     query.setLong("aaz002", businessID.longValue());
/* 181 */     List<Ac45> ac45List = query.list();
/* 182 */     if (ac45List.size() > 0) {
/* 183 */       String aae140_m = null;
/* 184 */       String aae140_o = null;
/* 185 */       String aaa121 = null;
/* 186 */       for (int i = 0; i < ac45List.size(); i++) {
/*     */         
/* 188 */         Ac45 ac45 = ac45List.get(i);
/* 189 */         if ("20".equalsIgnoreCase(ac45.getAae140()))
/* 190 */           aae140_m = ac45.getAae140(); 
/* 191 */         if (Integer.valueOf(ac45.getAae140()).intValue() < 20)
/* 192 */           aae140_o = ac45.getAae140(); 
/* 193 */         aaa121 = ac45.getAaa121();
/*     */       } 
/* 195 */       if ("A20030".equalsIgnoreCase(aaa121) || "A20032".equalsIgnoreCase(aaa121)) {
/* 196 */         if (aae140_o != null) {
/* 197 */           PrintManager.addBillPrint("JX01010063", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 198 */           PrintManager.addBillPrint("JX01010069", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 199 */           PrintManager.addBillPrint("JX01019025", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/*     */         } 
/* 201 */         if (aae140_m != null)
/* 202 */           PrintManager.addBillPrint("JX01010062", "", "sno " + businessID + " aae140 " + aae140_m, true, 1); 
/* 203 */       } else if (aaa121.equalsIgnoreCase("A21094") || aaa121.equalsIgnoreCase("A21095") || aaa121.equalsIgnoreCase("A21096") || aaa121.equalsIgnoreCase("A21097") || aaa121.equalsIgnoreCase("A20134")) {
/*     */         
/* 205 */         PrintManager.addBillPrint("JX01019029", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 206 */         PrintManager.addBillPrint("JX01019031", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 207 */         PrintManager.addBillPrint("JX01019032", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/*     */       } else {
/* 209 */         PrintManager.addBillPrint("JX01010066", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 210 */         PrintManager.addBillPrint("JX01010070", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/* 211 */         PrintManager.addBillPrint("JX01019026", "", "sno " + businessID + " aae140 " + aae140_o, true, 1);
/*     */       } 
/*     */     } 
/* 214 */     PrintManager.addBillPrint("JX01010200", "", "sno " + businessID, true, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTreatment(Long aac001, Long eaz036, Long eaz037) throws AppException {
/* 219 */     StaffFill fill = new StaffFill();
/* 220 */     return fill.isTreatment(aac001, eaz036, eaz037);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredcontrapplytown\DeferredContrApplyTownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
