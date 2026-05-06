/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.patientrelocatedreg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.HisPatientRelocatedDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc45;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PatientRelocatedRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void invalidRegister(String aa) {}
/*     */   
/*     */   public void doSave(PatientRelocatedRegDTO prrdto) throws Exception {
/*  49 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/*  50 */     if (prrdto.getFlag().equals("1")) {
/*  51 */       prrbs.goBack(prrdto);
/*     */     } else {
/*     */       try {
/*  54 */         if (prrdto.getAka083().equals("31")) {
/*  55 */           this.aaz002 = BusinessLogBS.initializeBusLog("K10010", "2");
/*     */         } else {
/*  57 */           this.aaz002 = BusinessLogBS.initializeBusLog("K10015", "2");
/*     */         } 
/*  59 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/*  60 */       } catch (Exception e) {
/*  61 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/*  63 */       prrdto.setAaz002(this.aaz002);
/*  64 */       prrdto.setAaz308(this.aaz308);
/*  65 */       if (prrdto.getAaz267() != null) {
/*  66 */         prrbs.invalidRegister(prrdto.getAaz267());
/*     */       }
/*  68 */       prrbs.doSave(prrdto);
/*     */       
/*  70 */       updateTelInfo(prrdto.getAac001(), prrdto.getEac101(), prrdto.getAae0142());
/*     */       
/*  72 */       saveEac015(prrdto.getAac001(), prrdto.getAae006());
/*     */       
/*  74 */       if (prrdto.getFlaglbf() != null && prrdto.getFlaglbf().equals("27")) {
/*  75 */         AuditManager.addAudit(this.aaz002);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  86 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 105 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 107 */     catch (Exception e) {
/* 108 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doAudit(PatientRelocatedRegDTO prrdto) throws Exception {
/* 117 */     JSONArray jList = JSONArray.fromObject(prrdto.getGrid1Data());
/* 118 */     for (int i = 0; i < jList.size(); i++) {
/* 119 */       JSONObject jo = jList.getJSONObject(i);
/* 120 */       if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 121 */         Long aaz267 = Long.valueOf(jList.getJSONObject(i).getLong("aaz267"));
/* 122 */         PatientRelocatedRegBS bs = new PatientRelocatedRegBS();
/* 123 */         bs.load(aaz267);
/* 124 */         if (prrdto.getAuditFlag().equals("1")) {
/* 125 */           bs.doAudit();
/*     */         } else {
/* 127 */           bs.noAudit();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientInfo(CheckRegDTO chrDTO) throws AppException {
/* 137 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 138 */     return prrbs.getHisPatientInfo(chrDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HisPatientRelocatedDTO getHisPatientVerifyInfo(CheckRegDTO chrDTO) throws AppException {
/* 145 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 146 */     return prrbs.getHisPatientVerifyInfo(chrDTO);
/*     */   }
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 150 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 151 */     return prrbs.checkPatRelReg(chrDTO);
/*     */   }
/*     */   
/*     */   public Kc41 isTheBody(PatientRelocatedRegDTO prrdto) throws AppException {
/* 155 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 156 */     return prrbs.isTheBody(prrdto);
/*     */   }
/*     */   
/*     */   public Kc45 getKc45(PatientRelocatedRegDTO prrdto) throws AppException {
/* 160 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 161 */     return prrbs.getKc45(prrdto);
/*     */   }
/*     */   
/*     */   public List getKc48(PatientRelocatedRegDTO prrdto) throws AppException {
/* 165 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 166 */     return prrbs.getKc48(prrdto);
/*     */   }
/*     */   
/*     */   public List getKc49(PatientRelocatedRegDTO prrdto) throws AppException {
/* 170 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 171 */     return prrbs.getKc49(prrdto);
/*     */   }
/*     */   public String getEffectAae030(String aae030) throws AppException {
/* 174 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 175 */     return prrbs.getEffectAae030(aae030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 182 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 183 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 189 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 190 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/* 196 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 197 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/* 204 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 205 */     return bs.getAae005dy(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTelInfo(Long aac001, String eac101, String aae014) throws AppException {
/* 216 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 217 */     bs.updateTelInfo(aac001, eac101, aae014);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getKc54Eac015(Long aac001) throws AppException {
/* 228 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 229 */     return bs.getKc54Eac015(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveEac015(Long aac001, String eac015) throws AppException {
/* 238 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 239 */     bs.saveEac015(aac001, eac015);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\patientrelocatedreg\PatientRelocatedRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
