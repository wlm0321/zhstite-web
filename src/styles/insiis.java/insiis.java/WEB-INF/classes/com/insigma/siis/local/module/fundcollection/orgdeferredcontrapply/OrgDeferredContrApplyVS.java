/*     */ package WEB.com.insigma.siis.local.module.fundcollection.orgdeferredcontrapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Fill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgDeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.orgdeferredcontrapply.OrgDeferredContrApplyDTO;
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
/*     */ public class OrgDeferredContrApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OrgPerInfoDTO> getPersonnelInsuranceInfo(Long aaz001, String aae140) throws AppException {
/*  33 */     OrgDeferredContrApplyBS bs = new OrgDeferredContrApplyBS();
/*  34 */     return bs.getPersonnelInsuranceInfo(aaz001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/*  44 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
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
/*     */   public List<Long> getPerson(Long aaz001, String aae140, Long aae041, Long aae042) throws AppException {
/*  57 */     OrgDeferredContrApplyBS bs = new OrgDeferredContrApplyBS();
/*  58 */     return bs.getPerson(aaz001, aae140, aae041, aae042);
/*     */   }
/*     */   
/*     */   public List<Ac45DTO> calculate(String grid, String aaa121, String eaa035, String aab033) throws AppException {
/*  62 */     JSONArray jList = JSONArray.fromObject(grid);
/*  63 */     Fill fill = new Fill();
/*  64 */     List<Fill.Parameters> lists = null;
/*     */     
/*  66 */     for (int i = 0; i < jList.size(); i++) {
/*  67 */       JSONObject jObj = jList.getJSONObject(i);
/*  68 */       boolean checked = jObj.getBoolean("check");
/*  69 */       if (checked) {
/*  70 */         double aae180 = jObj.getDouble("aae180");
/*  71 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*  72 */         String aae140 = jObj.getString("aae140");
/*  73 */         Long aae041 = Long.valueOf(jObj.getLong("aae041"));
/*  74 */         Long aae042 = Long.valueOf(jObj.getLong("aae042"));
/*     */         
/*  76 */         lists = fill.getParameterList(aae041, aae042, aae180, aaz157, null, aae140, aab033, null, eaa035);
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     List<Ac45DTO> list = fill.calculateExtends(aaa121, lists, false, "0");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  85 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgDeferredContrApplyDTO dto) throws AppException {
/*  95 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/*     */ 
/*     */     
/*  98 */     Long aaz001 = dto.getAaz001();
/*  99 */     String aaa121 = dto.getAaa121();
/* 100 */     String aae140 = dto.getAae140();
/* 101 */     String eaa035 = dto.getEaa035();
/* 102 */     String aab033 = dto.getAab033();
/* 103 */     FillmedYearApplyBS fillyearbs = new FillmedYearApplyBS();
/* 104 */     OrgDeferredContrApplyBS bs = new OrgDeferredContrApplyBS();
/* 105 */     String aab454 = fillyearbs.getAab454(aaz001);
/* 106 */     if (!aab033.equals("3") && !aab033.equals("1") && !aab033.equals("0")) {
/* 107 */       if (!aab454.equals("1") && !aab454.equals("2")) {
/* 108 */         String aab033_org = bs.getAab033(aae140, aaz001);
/* 109 */         if (aab033_org.equals("2") || aab033_org.equals("4")) {
/* 110 */           aab033 = aab033_org;
/*     */         }
/*     */       } else {
/*     */         
/* 114 */         aab033 = "2";
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 119 */     Fill fill = new Fill();
/*     */     
/* 121 */     List<Fill.Parameters> lists = null;
/* 122 */     for (int i = 0; i < jList.size(); i++) {
/* 123 */       JSONObject jObj = jList.getJSONObject(i);
/* 124 */       boolean checked = jObj.getBoolean("check");
/* 125 */       if (checked) {
/* 126 */         double aae180 = jObj.getDouble("aae180");
/* 127 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/*     */         
/* 129 */         Long aae041 = Long.valueOf(jObj.getLong("aae041"));
/* 130 */         Long aae042 = Long.valueOf(jObj.getLong("aae042"));
/*     */         
/* 132 */         lists = fill.getParameterList(aae041, aae042, aae180, aaz157, null, aae140, aab033, null, eaa035);
/* 133 */         if (aae140.equals("20")) {
/* 134 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 135 */           Long aaz157_dabin = bs.get(aaz001, aac001);
/* 136 */           lists = fill.getParameterList(aae041, aae042, aae180, aaz157_dabin, null, "21", "6", null, eaa035);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 141 */     Long sno = fill.save(aaa121, lists, "0");
/* 142 */     AuditManager.addAudit(sno);
/*     */   }
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 146 */     Fill f = new Fill();
/* 147 */     f.setSno(businessID);
/* 148 */     f.audit();
/* 149 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/* 150 */     (new FillmedYearApplyBS()).printFill(businessID);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\orgdeferredcontrapply\OrgDeferredContrApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
