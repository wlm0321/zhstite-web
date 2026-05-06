/*     */ package WEB.com.insigma.siis.local.module.fundcollection.deferredcontrapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeferredContrApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FillmedYearApplyBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeferredContrApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(Long aac001) throws AppException {
/*  53 */     List<KeyAndValueDTO<Long, String>> list = (new ArchivesPublicBS()).getPersonnelInsuranceCompany(aac001);
/*  54 */     return list;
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
/*  65 */     List<Ac20DTO> list = (new ArchivesPublicBS()).getFillInsuranceInfo(aac001, aaz001, "1");
/*  66 */     if (list == null || list.isEmpty())
/*  67 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬淇濅俊鎭?"); 
/*  68 */     return list;
/*     */   }
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/*  72 */     return (new DeferredContrApplyBS()).getPersondiscontinue(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAab454(Long aaz001) throws AppException {
/*  82 */     return (new FillmedYearApplyBS()).getAab454(aaz001);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEab014(Long aaz001) throws AppException {
/*  87 */     return (new StaffFill()).getEab014(aaz001);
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
/*  98 */     JSONArray jList = JSONArray.fromObject(grid);
/*  99 */     SubsequentCollectionDTO dto = new SubsequentCollectionDTO();
/* 100 */     dto.setAaa115(aaa115);
/* 101 */     dto.setAaa121(aaa121);
/* 102 */     dto.setEaz133(eaz133);
/* 103 */     for (int i = 0; i < jList.size(); i++) {
/* 104 */       JSONObject jObj = jList.getJSONObject(i);
/* 105 */       boolean checked = jObj.getBoolean("check");
/* 106 */       if (checked) {
/* 107 */         Long eaz036 = Long.valueOf(jObj.getLong("eaz036"));
/* 108 */         Long eaz037 = Long.valueOf(jObj.getLong("eaz037"));
/* 109 */         double aic020 = jObj.getDouble("aic020");
/* 110 */         double eaa048 = jObj.getDouble("eaa048");
/* 111 */         Long aaz157 = Long.valueOf(jObj.getLong("aaz157"));
/* 112 */         Long aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/* 113 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 114 */         Long aaz159 = Long.valueOf(jObj.getLong("aaz159"));
/* 115 */         String aac003 = jObj.getString("aac003");
/* 116 */         String aae140 = jObj.getString("aae140");
/* 117 */         String ezd001 = jObj.getString("ezd001");
/* 118 */         String aab033 = jObj.getString("aab033");
/* 119 */         dto.setParameters(aaz159, aaz157, aaz001, aac001, aac003, aae140, ezd001, aic020, eaa048, aab033, eaz036, eaz037);
/*     */       } 
/*     */     } 
/* 122 */     return (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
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
/*     */   public Object save(SubsequentCollectionDTO dto) throws Exception {
/* 135 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 136 */     logDto.setAaa121(dto.getAaa121());
/* 137 */     List<Ac45DTO> list = (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/* 138 */     if (list == null || list.size() < 1) {
/* 139 */       throw new AppException("娌℃湁闇€瑕佺即璐圭殑淇℃伅锛?);
/*     */     }
/*     */     try {
/* 142 */       this.sno = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 143 */       dto.setSno(this.sno);
/* 144 */     } catch (Exception e) {
/* 145 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 147 */     (new DeferredContrApplyBS(this.sno)).save(list);
/* 148 */     if (dto.getAaa121().equalsIgnoreCase("A21094") || dto.getAaa121().equalsIgnoreCase("A21095") || dto.getAaa121().equalsIgnoreCase("A21096") || dto.getAaa121().equalsIgnoreCase("A21097") || dto.getAaa121().equalsIgnoreCase("A20134")) {
/* 149 */       ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 150 */       sxbs.alertEac151(((SubsequentCollectionDTO.Inner)dto.getList().get(0)).getAac001(), "EAC309", "1");
/*     */     } 
/* 152 */     if (dto.getEab009() != null || dto.getEab009() != "") {
/* 153 */       DeferredContrApplyBS bs = new DeferredContrApplyBS();
/* 154 */       bs.updateEab009(this.sno, dto.getEab009());
/*     */     } 
/*     */ 
/*     */     
/* 158 */     YgDTO dto1 = new YgDTO();
/* 159 */     dto1.setAaa121("A2301");
/* 160 */     dto1.setAac001(((Ac45DTO)list.get(0)).getAac001().toString());
/* 161 */     dto1.setFunctionid("A2301");
/* 162 */     dto1.setSyncStatus("I");
/* 163 */     dto1.setSystemid("003");
/* 164 */     dto1.setFromdata("0");
/* 165 */     dto1.setEae024("0");
/* 166 */     YgBS ygbs = new YgBS();
/* 167 */     ygbs.shenbao(dto1);
/*     */     
/*     */     try {
/* 170 */       Thread.sleep(2000L);
/* 171 */     } catch (InterruptedException e1) {
/*     */       
/* 173 */       e1.printStackTrace();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 178 */     YgDTO dto2 = new YgDTO();
/* 179 */     dto2.setAaa121("A2302");
/* 180 */     dto2.setAac001(((Ac45DTO)list.get(0)).getAac001().toString());
/* 181 */     dto2.setFunctionid("A2302");
/* 182 */     dto2.setSyncStatus("I");
/* 183 */     dto2.setSystemid("003");
/* 184 */     dto2.setFromdata("0");
/* 185 */     dto2.setEae024("0");
/* 186 */     YgBS ygbs2 = new YgBS();
/* 187 */     ygbs2.shouli(dto2);
/*     */ 
/*     */ 
/*     */     
/* 191 */     AuditManager.addAudit(this.sno);
/* 192 */     String aae140_m = null;
/* 193 */     String aae140_o = null;
/* 194 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 196 */       Ac45 ac45 = (Ac45)list.get(i);
/* 197 */       if ("20".equalsIgnoreCase(ac45.getAae140()))
/* 198 */         aae140_m = ac45.getAae140(); 
/* 199 */       if (Integer.valueOf(ac45.getAae140()).intValue() < 20)
/* 200 */         aae140_o = ac45.getAae140(); 
/*     */     } 
/* 202 */     if ("A20030".equalsIgnoreCase(dto.getAaa121()) || "A20032".equalsIgnoreCase(dto.getAaa121())) {
/* 203 */       if (aae140_o != null) {
/* 204 */         PrintManager.addBillPrint("JX01010063", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */         
/* 206 */         PrintManager.addBillPrint("JX01010069", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 207 */         PrintManager.addBillPrint("JX01019025", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */       } 
/* 209 */       if (aae140_m != null)
/* 210 */         PrintManager.addBillPrint("JX01010062", "", "sno " + this.sno + " aae140 " + aae140_m, true, 1); 
/* 211 */     } else if (dto.getAaa121().equalsIgnoreCase("A21094") || dto.getAaa121().equalsIgnoreCase("A21095") || dto.getAaa121().equalsIgnoreCase("A21096") || dto.getAaa121().equalsIgnoreCase("A21097") || 
/* 212 */       dto.getAaa121().equalsIgnoreCase("A20134")) {
/*     */       
/* 214 */       PrintManager.addBillPrint("JX01019029", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */       
/* 216 */       PrintManager.addBillPrint("JX01019031", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 217 */       PrintManager.addBillPrint("JX01019032", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */     }
/* 219 */     else if ("A20131".equalsIgnoreCase(dto.getAaa121()) || "A20132".equalsIgnoreCase(dto.getAaa121())) {
/* 220 */       PrintManager.addBillPrint("JX01039092", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 221 */       PrintManager.addBillPrint("JX01039093", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 222 */       PrintManager.addBillPrint("JX01039094", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */     } else {
/* 224 */       PrintManager.addBillPrint("JX01010066", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */       
/* 226 */       PrintManager.addBillPrint("JX01010070", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/* 227 */       PrintManager.addBillPrint("JX01019026", "", "sno " + this.sno + " aae140 " + aae140_o, true, 1);
/*     */     } 
/*     */     
/* 230 */     return this.sno;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 235 */     (new DeferredContrApplyBS(businessID)).audit((SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS());
/*     */ 
/*     */     
/* 238 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */     
/* 240 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 241 */     query.setLong("aaz002", businessID.longValue());
/* 242 */     List<Aa50> listAa50 = query.list();
/*     */     
/* 244 */     List<Ac45> list = new ArrayList<Ac45>();
/* 245 */     for (int i = 0; i < listAa50.size(); i++) {
/* 246 */       Aa50 aa50 = listAa50.get(i);
/* 247 */       if ("AC45".equalsIgnoreCase(aa50.getAaz309())) {
/* 248 */         list.addAll((new DeferredContrApplyBS()).getAc45(aa50.getAaz308()));
/*     */       }
/*     */     } 
/* 251 */     Long aac001 = null;
/* 252 */     for (int j = 0; j < list.size(); j++) {
/* 253 */       Ac45 ac45 = list.get(j);
/* 254 */       aac001 = ac45.getAac001();
/*     */     } 
/*     */     
/* 257 */     if (aac001 != null) {
/*     */       
/* 259 */       YgDTO dto = new YgDTO();
/* 260 */       dto.setAaa121("A2303");
/* 261 */       dto.setAac001(aac001.toString());
/* 262 */       dto.setFunctionid("A2303");
/* 263 */       dto.setSyncStatus("I");
/* 264 */       dto.setSystemid("003");
/* 265 */       dto.setFromdata("0");
/* 266 */       dto.setEae024("0");
/* 267 */       YgBS ygbs = new YgBS();
/*     */       try {
/* 269 */         ygbs.banli(dto);
/* 270 */       } catch (Exception e) {
/* 271 */         e.printStackTrace();
/*     */       } 
/*     */       
/*     */       try {
/* 275 */         Thread.sleep(2000L);
/* 276 */       } catch (InterruptedException e1) {
/*     */         
/* 278 */         e1.printStackTrace();
/*     */       } 
/*     */ 
/*     */       
/* 282 */       YgDTO dto2 = new YgDTO();
/* 283 */       dto2.setAaa121("A2304");
/* 284 */       dto2.setAac001(aac001.toString());
/* 285 */       dto2.setFunctionid("A2304");
/* 286 */       dto2.setSyncStatus("I");
/* 287 */       dto2.setSystemid("003");
/* 288 */       dto2.setFromdata("0");
/* 289 */       dto2.setEae024("0");
/* 290 */       YgBS ygbs2 = new YgBS();
/*     */       try {
/* 292 */         ygbs2.banjie(dto2);
/* 293 */       } catch (Exception e) {
/* 294 */         e.printStackTrace();
/*     */       } 
/*     */       
/*     */       try {
/* 298 */         Thread.sleep(2000L);
/* 299 */       } catch (InterruptedException e1) {
/*     */         
/* 301 */         e1.printStackTrace();
/*     */       } 
/*     */ 
/*     */       
/* 305 */       YgDTO dto3 = new YgDTO();
/* 306 */       dto3.setAaa121("A2305");
/* 307 */       dto3.setAac001(aac001.toString());
/* 308 */       dto3.setFunctionid("A2305");
/* 309 */       dto3.setSyncStatus("I");
/* 310 */       dto3.setSystemid("003");
/* 311 */       dto3.setFromdata("0");
/* 312 */       dto3.setEae024("0");
/* 313 */       YgBS ygbs3 = new YgBS();
/*     */       try {
/* 315 */         ygbs3.songda(dto3);
/* 316 */       } catch (Exception e) {
/* 317 */         e.printStackTrace();
/*     */       } 
/*     */     } 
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
/*     */   public boolean isTreatment(Long aac001, Long eaz036, Long eaz037) throws AppException {
/* 338 */     StaffFill fill = new StaffFill();
/* 339 */     return fill.isTreatment(aac001, eaz036, eaz037);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\deferredcontrapply\DeferredContrApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
