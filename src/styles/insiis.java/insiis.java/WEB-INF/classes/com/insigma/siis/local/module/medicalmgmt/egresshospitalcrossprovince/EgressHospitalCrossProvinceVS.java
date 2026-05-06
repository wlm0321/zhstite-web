/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.egresshospitalcrossprovince;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressHospitalCrossProvinceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.module.task.taskzw20.TaskZw20VS;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ 
/*     */ public class EgressHospitalCrossProvinceVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void doSave(PatientRelocatedRegDTO prrdto) throws AppException {
/*  46 */     EgressHospitalCrossProvinceBS prrbs = new EgressHospitalCrossProvinceBS();
/*  47 */     if (prrdto.getFlag().equals("1")) {
/*  48 */       prrbs.goBack(prrdto);
/*     */     } else {
/*  50 */       BusinessLogDTO logDto = new BusinessLogDTO();
/*     */       
/*  52 */       logDto.setAaa121("K10014");
/*     */       try {
/*  54 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/*  55 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  56 */       } catch (Exception e) {
/*  57 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*  59 */       prrdto.setAaz002(this.aaz002);
/*  60 */       prrdto.setAaz308(this.aaz308);
/*  61 */       if (prrdto.getAaz267() != null && prrdto.getFlag().equals("3")) {
/*  62 */         prrbs.invalidRegister(prrdto.getAaz267());
/*     */       }
/*  64 */       prrbs.doSave(prrdto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  70 */       updateTelInfo(prrdto.getAac001(), prrdto.getEac101(), 
/*  71 */           prrdto.getAae0142());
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  85 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 107 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 109 */     catch (Exception e) {
/* 110 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(CheckRegDTO chrDTO) throws AppException {
/* 119 */     EgressHospitalCrossProvinceBS prrbs = new EgressHospitalCrossProvinceBS();
/* 120 */     return prrbs.getHisPatientInfo(chrDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfoverify(CheckRegDTO chrDTO) throws AppException {
/* 128 */     EgressHospitalCrossProvinceBS prrbs = new EgressHospitalCrossProvinceBS();
/* 129 */     return prrbs.getHisPatientInfoverify(chrDTO);
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 133 */     EgressHospitalCrossProvinceBS prrbs = new EgressHospitalCrossProvinceBS();
/* 134 */     return prrbs.checkPatRelReg(chrDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getKc42(PatientRelocatedRegDTO prrdto) {
/* 145 */     EgressHospitalCrossProvinceBS prrbs = new EgressHospitalCrossProvinceBS();
/* 146 */     return prrbs.getKc42(prrdto);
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
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 159 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 160 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 167 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 168 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/* 175 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 176 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/* 183 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 184 */     return bs.getAae005dy(aac001);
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
/*     */   public void updateTelInfo(Long aac001, String eac101, String aae014) throws AppException {
/* 197 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 198 */     bs.updateTelInfo(aac001, eac101, aae014);
/*     */   }
/*     */   
/*     */   public void doaudit(PatientRelocatedRegDTO dto) throws Exception {
/* 202 */     HBSession sess = HBUtil.getHBSession();
/* 203 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 204 */     if (dto.getAuditFlag().equals("1")) {
/* 205 */       for (int i = 0; i < jList.size(); i++) {
/* 206 */         JSONObject jo = jList.getJSONObject(i);
/* 207 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 208 */           Kc41 kc41 = new Kc41();
/* 209 */           kc41 = (Kc41)sess.load(Kc41.class, 
/* 210 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*     */           
/* 212 */           String eae024 = "0";
/* 213 */           String eae025 = "I";
/*     */           
/* 215 */           if (kc41.getAae016().equals("5")) {
/* 216 */             eae024 = "2";
/* 217 */             eae025 = "D";
/* 218 */             kc41.setAae016("2");
/* 219 */             kc41.setAae014(
/* 220 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 221 */             kc41.setAae015(HBUtil.getSysdate());
/* 222 */             sess.update(kc41);
/* 223 */           } else if (kc41.getAae016().equals("4")) {
/* 224 */             eae024 = "1";
/* 225 */             eae025 = "U";
/* 226 */             kc41.setAae016("1");
/* 227 */             sess.update(kc41);
/* 228 */             Kc41 kc41_1 = (Kc41)sess.createQuery(
/* 229 */                 "from Kc41 where aae016 = '6' and aac001= " + 
/* 230 */                 kc41.getAac001()).uniqueResult();
/* 231 */             if (kc41_1 != null) {
/* 232 */               kc41_1.setAae016("2");
/* 233 */               kc41.setAae014(
/* 234 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 235 */               kc41.setAae015(HBUtil.getSysdate());
/* 236 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/* 239 */             kc41.setAae016("1");
/* 240 */             kc41.setAae014(
/* 241 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 242 */             kc41.setAae015(HBUtil.getSysdate());
/* 243 */             sess.update(kc41);
/*     */ 
/*     */             
/* 246 */             if (kc41.getAae189() != null && !"".equals(kc41.getAae189())) {
/* 247 */               (new TaskZw20VS()).Bjzw8008(SysUtil.getCacheCurrentUser().getUser().getUsername(), kc41.getAae189(), "10");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 296 */     else if (dto.getAuditFlag().equals("2")) {
/* 297 */       for (int i = 0; i < jList.size(); i++) {
/* 298 */         JSONObject jo = jList.getJSONObject(i);
/* 299 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 300 */           Kc41 kc41 = new Kc41();
/* 301 */           String eae024 = "0";
/* 302 */           String eae025 = "I";
/* 303 */           kc41 = (Kc41)sess.load(Kc41.class, 
/* 304 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 305 */           if (kc41.getAae016().equals("5")) {
/* 306 */             eae024 = "2";
/* 307 */             eae025 = "D";
/* 308 */             kc41.setAae016("1");
/* 309 */             kc41.setAae014(
/* 310 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 311 */             kc41.setAae015(HBUtil.getSysdate());
/* 312 */             sess.update(kc41);
/* 313 */           } else if (kc41.getAae016().equals("4")) {
/* 314 */             eae024 = "1";
/* 315 */             eae025 = "U";
/* 316 */             kc41.setAae016("2");
/* 317 */             sess.update(kc41);
/* 318 */             Kc41 kc41_1 = (Kc41)sess.createQuery(
/* 319 */                 "from Kc41 where aae016 = '6' and aac001= " + 
/* 320 */                 kc41.getAac001()).uniqueResult();
/* 321 */             if (kc41_1 != null) {
/* 322 */               kc41_1.setAae016("1");
/* 323 */               kc41.setAae014(
/* 324 */                   SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 325 */               kc41.setAae015(HBUtil.getSysdate());
/* 326 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/* 329 */             kc41.setAae016("2");
/* 330 */             kc41.setAae014(
/* 331 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 332 */             kc41.setAae015(HBUtil.getSysdate());
/* 333 */             sess.update(kc41);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\egresshospitalcrossprovince\EgressHospitalCrossProvinceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
