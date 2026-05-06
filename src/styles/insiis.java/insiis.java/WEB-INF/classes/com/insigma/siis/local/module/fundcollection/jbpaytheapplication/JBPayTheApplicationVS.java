/*     */ package WEB.com.insigma.siis.local.module.fundcollection.jbpaytheapplication;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.JBSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class JBPayTheApplicationVS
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
/*     */   
/*     */   public int checkAc43Aae140(Long aac001, String aae140) throws AppException {
/*  63 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  64 */     return bs.findinsurecheck(aac001, aae140);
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
/*     */   public List<Ac20DTO> getPersonnelInsuranceInfo(Long aac001, Long aaz001) throws AppException {
/*  76 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  77 */     if (list == null || list.isEmpty())
/*  78 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濅俊鎭?"); 
/*  79 */     return list;
/*     */   }
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/*  83 */     return (new DeferredContrApplyBS()).getPersondiscontinue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/*  93 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  98 */     return (new StaffFill()).getEab014(aaz001);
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
/* 109 */     JSONArray jList = JSONArray.fromObject(grid);
/* 110 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 111 */     dto.setAaa115(aaa115);
/* 112 */     dto.setAaa121(aaa121);
/* 113 */     dto.setEaz133(eaz133);
/* 114 */     for (int i = 0; i < jList.size(); i++) {
/* 115 */       JSONObject jObj = jList.getJSONObject(i);
/* 116 */       boolean checked = jObj.getBoolean("check");
/* 117 */       if (checked) {
/* 118 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 119 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 120 */         double aic020 = jObj.getDouble("aic020");
/* 121 */         double eaa048 = jObj.getDouble("eaa048");
/* 122 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 123 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 124 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 125 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 126 */         String aac003 = jObj.getString("aac003");
/* 127 */         String aae140 = jObj.getString("aae140");
/* 128 */         String ezd001 = jObj.getString("ezd001");
/* 129 */         String aab033 = jObj.getString("aab033");
/*     */         
/* 131 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 134 */     return (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new JBSubsequentCollectionBS(), true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long computebt(Long eaz036, Long eaz037, Long aac001) throws AppException {
/* 143 */     HBSession sess = HBUtil.getHBSession();
/* 144 */     Long l = Long.valueOf(1L);
/* 145 */     SysCal syscal = new SysCal();
/* 146 */     Long aae003 = syscal.getOpym();
/* 147 */     List<Ac43> list = sess.createQuery("from Ac43 where aac001=:aac001 and aae140='12' order by aae003").setLong("aac001", aac001.longValue()).list();
/* 148 */     if (((Ac43)list.get(list.size() - 1)).getAae003().longValue() / 100L - eaz036.longValue() / 100L == 14L) {
/* 149 */       l = Long.valueOf(2L);
/*     */     }
/* 151 */     if (((Ac43)list.get(list.size() - 1)).getAae003().longValue() / 100L - eaz036.longValue() / 100L > 14L) {
/* 152 */       throw new AppException("缂磋垂鎬诲勾闄愯秴杩?5骞达紒");
/*     */     }
/* 154 */     for (int i = 0; i < list.size(); i++) {
/* 155 */       if (i + 1 < list.size() && (
/* 156 */         (Ac43)list.get(i)).getAae003().longValue() / 100L + 1L != ((Ac43)list.get(i + 1)).getAae003().longValue() / 100L && ((Ac43)list.get(i)).getAae003().longValue() / 100L != ((Ac43)list.get(i + 1)).getAae003().longValue() / 100L) {
/* 157 */         l = Long.valueOf(0L);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 162 */     if (list.size() > 0 && (
/* 163 */       (Ac43)list.get(0)).getAae003().longValue() / 100L > 2009L) {
/* 164 */       l = Long.valueOf(0L);
/*     */     }
/*     */     
/* 167 */     if (eaz036.longValue() / 100L == eaz037.longValue() / 100L && eaz036.longValue() / 100L == aae003.longValue() / 100L - 1L) {
/* 168 */       l = Long.valueOf(1L);
/*     */     }
/* 170 */     return l;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(SubsequentCollectionDTO dto) throws AppException {
/* 177 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 178 */     logDto.setAaa121(dto.getAaa121());
/* 179 */     List<Ac45DTO> list = (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new JBSubsequentCollectionBS(), true);
/* 180 */     for (int i = 0; i < list.size(); i++) {
/* 181 */       ((Ac45DTO)list.get(i)).setEzd017(dto.getEzd017());
/*     */     }
/*     */     
/* 184 */     if (list == null || list.size() < 1) {
/* 185 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 188 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 189 */       dto.setSno(this.sno);
/* 190 */     } catch (Exception e) {
/* 191 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 193 */     (new DeferredContrApplyBS(this.sno)).save(list);
/* 194 */     AuditManager.addAudit(this.sno);
/* 195 */     String aae140_m = null;
/* 196 */     String aae140_o = null;
/* 197 */     for (int j = 0; j < list.size(); j++) {
/*     */       
/* 199 */       Ac45 ac45 = (Ac45)list.get(j);
/* 200 */       if ("20".equalsIgnoreCase(ac45.getAae140()))
/* 201 */         aae140_m = ac45.getAae140(); 
/* 202 */       if (Integer.valueOf(ac45.getAae140()).intValue() < 20) {
/* 203 */         aae140_o = ac45.getAae140();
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
/* 220 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 225 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new JBSubsequentCollectionBS());
/*     */ 
/*     */     
/* 228 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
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
/* 241 */     PrintManager.addBillPrint("JX01010112", "", "sno " + businessID, true, 1);
/* 242 */     PrintManager.addBillPrint("JX01010114", "", "sno " + businessID, true, 1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\jbpaytheapplication\JBPayTheApplicationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
