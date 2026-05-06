/*     */ package WEB.com.insigma.siis.local.module.fundcollection.freelancefillyear2020;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FreelanceFillYearBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMed;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFillMedCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.freelancefillyear2020.FreelanceFillYear2020DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FreelanceFillYear2020VS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  37 */     return this.sno;
/*     */   }
/*     */   public void setSno(Long sno) {
/*  40 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  49 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getMedInsuranceCompany(aac001);
/*  50 */     if (list == null || list.size() < 1)
/*     */     {
/*  52 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  54 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakyibao(Long aac001) {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='20' and aac031='1' and aac001=" + aac001).list();
/*  65 */     if (li_ac20.size() > 0) {
/*  66 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("20")) {
/*  67 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶簩";
/*     */       }
/*  69 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("24")) {
/*  70 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶竴";
/*     */       }
/*  72 */       return null;
/*     */     } 
/*  74 */     return null;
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
/*     */   public Ac20 getInsur(Long aac001, String aae140) {
/*  86 */     return (new FreelanceFillYearBS()).getInsur(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20 injoy(Long aac001) throws AppException {
/*  95 */     return (new FreelanceFillYearBS()).injoy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/* 105 */     return (new FreelanceFillYearBS()).getMedicareMonth(aac001);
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
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String aaa115, String eaa035, String eaz133) throws AppException {
/* 130 */     JSONArray jList = JSONArray.fromObject(grid);
/* 131 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 132 */     dto.setAaa115(aaa115);
/* 133 */     dto.setAaa121(aaa121);
/* 134 */     dto.setEaz133(eaz133);
/* 135 */     for (int i = 0; i < jList.size(); i++) {
/* 136 */       JSONObject jObj = jList.getJSONObject(i);
/* 137 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 138 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 139 */       double aic020 = jObj.getDouble("aic020");
/* 140 */       double eaa048 = jObj.getDouble("eaa048");
/* 141 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 142 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 143 */       String aac003 = jObj.getString("aac003");
/* 144 */       String aae140 = jObj.getString("aae140");
/* 145 */       String ezd001 = jObj.getString("ezd001");
/* 146 */       String aab033 = jObj.getString("aab033");
/* 147 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 148 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */     
/* 151 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(FreelanceFillYear2020DTO dto) throws AppException {
/* 158 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 159 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/* 161 */     if (!"125741".equals(dto.getAaz001()) && 125741L != dto.getAaz001().longValue()) {
/* 162 */       throw new AppException("蹇呴』鍦?00997000鍗曚綅涓嬭繘琛岃ˉ缂?");
/*     */     }
/*     */     
/* 165 */     SubsequentCollectionDTO collectiondto = new SubsequentCollectionDTO();
/* 166 */     BeanUtil.propertyCopy(dto, collectiondto);
/* 167 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 168 */     for (int i = 0; i < jList.size(); i++) {
/* 169 */       JSONObject jObj = jList.getJSONObject(i);
/* 170 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 171 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 172 */       double aic020 = jObj.getDouble("aic020");
/* 173 */       double eaa048 = jObj.getDouble("eaa048");
/* 174 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 175 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 176 */       String aac003 = jObj.getString("aac003");
/* 177 */       String aae140 = jObj.getString("aae140");
/* 178 */       String ezd001 = jObj.getString("ezd001");
/*     */       
/* 180 */       String aab033 = dto.getAab033();
/* 181 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 182 */       collectiondto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */ 
/*     */     
/* 186 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(collectiondto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */     
/* 188 */     if (list == null || list.size() < 1)
/* 189 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 190 */     for (Ac45DTO ac45dto : list) {
/* 191 */       ac45dto.setAaz001(dto.getAaz001());
/* 192 */       ac45dto.setEab009(dto.getEab009());
/*     */     } 
/*     */     
/*     */     try {
/* 196 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 197 */       collectiondto.setSno(this.sno);
/* 198 */     } catch (Exception e) {
/* 199 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 201 */     (new FreelanceFillYearBS(this.sno)).save(list);
/* 202 */     AuditManager.addAudit(this.sno);
/* 203 */     PrintManager.addBillPrint("JX01010091", "", "sno " + this.sno, true, 1);
/* 204 */     PrintManager.addBillPrint("JX01010092", "", "sno " + this.sno, true, 2);
/* 205 */     PrintManager.addBillPrint("JX01010093", "", "sno " + this.sno, true, 3);
/* 206 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 210 */     (new FillmedYearApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS());
/* 211 */     PrintManager.addBillPrint("JX01010093", "", "sno " + OpLogManager.getOpseno(), true, 1);
/* 212 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\freelancefillyear2020\FreelanceFillYear2020VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
