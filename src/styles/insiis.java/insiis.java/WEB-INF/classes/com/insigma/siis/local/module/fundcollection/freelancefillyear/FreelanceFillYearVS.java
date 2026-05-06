/*     */ package WEB.com.insigma.siis.local.module.fundcollection.freelancefillyear;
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
/*     */ import com.insigma.siis.local.module.fundcollection.freelancefillyear.FreelanceFillYearDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class FreelanceFillYearVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public Long getSno() {
/*  36 */     return this.sno;
/*     */   }
/*     */   public void setSno(Long sno) {
/*  39 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  48 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getMedInsuranceCompany(aac001);
/*  49 */     if (list == null || list.size() < 1)
/*     */     {
/*  51 */       throw new AppException("鏈壘鍒颁汉鍛樺弬淇濆崟浣嶏紒");
/*     */     }
/*  53 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String cheakyibao(Long aac001) {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='20' and aac031='1' and aac001=" + aac001).list();
/*  64 */     if (li_ac20.size() > 0) {
/*  65 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("20")) {
/*  66 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶簩";
/*     */       }
/*  68 */       if (((Ac20)li_ac20.get(0)).getEzd001().equals("24")) {
/*  69 */         return "璇ヤ汉鍛樺凡鍙傚姞缁熶竴";
/*     */       }
/*  71 */       return null;
/*     */     } 
/*  73 */     return null;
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
/*  85 */     return (new FreelanceFillYearBS()).getInsur(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac20 injoy(Long aac001) throws AppException {
/*  94 */     return (new FreelanceFillYearBS()).injoy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac10> getMedicareMonth(Long aac001) {
/* 104 */     return (new FreelanceFillYearBS()).getMedicareMonth(aac001);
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
/* 129 */     JSONArray jList = JSONArray.fromObject(grid);
/* 130 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 131 */     dto.setAaa115(aaa115);
/* 132 */     dto.setAaa121(aaa121);
/* 133 */     dto.setEaz133(eaz133);
/* 134 */     for (int i = 0; i < jList.size(); i++) {
/* 135 */       JSONObject jObj = jList.getJSONObject(i);
/* 136 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 137 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 138 */       double aic020 = jObj.getDouble("aic020");
/* 139 */       double eaa048 = jObj.getDouble("eaa048");
/* 140 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 141 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 142 */       String aac003 = jObj.getString("aac003");
/* 143 */       String aae140 = jObj.getString("aae140");
/* 144 */       String ezd001 = jObj.getString("ezd001");
/* 145 */       String aab033 = jObj.getString("aab033");
/* 146 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 147 */       dto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */     
/* 150 */     return (new StaffFillMed()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(FreelanceFillYearDTO dto) throws AppException {
/* 157 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 158 */     logDto.setAaa121(dto.getAaa121());
/*     */     
/* 160 */     if (!"125741".equals(dto.getAaz001()) && 125741L != dto.getAaz001().longValue()) {
/* 161 */       throw new AppException("蹇呴』鍦?00997000鍗曚綅涓嬭繘琛岃ˉ缂?");
/*     */     }
/*     */     
/* 164 */     SubsequentCollectionDTO collectiondto = new SubsequentCollectionDTO();
/* 165 */     BeanUtil.propertyCopy(dto, collectiondto);
/* 166 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 167 */     for (int i = 0; i < jList.size(); i++) {
/* 168 */       JSONObject jObj = jList.getJSONObject(i);
/* 169 */       Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 170 */       Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 171 */       double aic020 = jObj.getDouble("aic020");
/* 172 */       double eaa048 = jObj.getDouble("eaa048");
/* 173 */       Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 174 */       Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 175 */       String aac003 = jObj.getString("aac003");
/* 176 */       String aae140 = jObj.getString("aae140");
/* 177 */       String ezd001 = jObj.getString("ezd001");
/*     */       
/* 179 */       String aab033 = dto.getAab033();
/* 180 */       Long eac003 = Long.valueOf(jObj.getLong("eac003"));
/* 181 */       collectiondto.setParameters(aaz159, aaz157, aac003, aae140, ezd001, aic020, eaa048, aab033, eac003, eaz036, eaz037);
/*     */     } 
/*     */ 
/*     */     
/* 185 */     List<Ac45DTO> list = (new StaffFillMed()).calculate(collectiondto, (SubsequentCollectionCalculateIntFace)new StaffFillMedCollectionBS(), false);
/*     */     
/* 187 */     if (list == null || list.size() < 1)
/* 188 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?); 
/* 189 */     for (Ac45DTO ac45dto : list) {
/* 190 */       ac45dto.setAaz001(dto.getAaz001());
/* 191 */       ac45dto.setEab009(dto.getEab009());
/* 192 */       ac45dto.setAaa121("A20033");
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\freelancefillyear\FreelanceFillYearVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
