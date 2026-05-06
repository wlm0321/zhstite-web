/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.egresshospitalize;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressHospitalizeBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgressHospitalizeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.PatientRelocatedRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.RetCodeDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc42;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import java.sql.SQLException;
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
/*     */ public class EgressHospitalizeVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void doaudit(EgressHospitalizeDTO dto) throws Exception {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  67 */     if (dto.getSh().equals("1")) {
/*  68 */       for (int i = 0; i < jList.size(); i++) {
/*  69 */         JSONObject jo = jList.getJSONObject(i);
/*  70 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  71 */           Kc41 kc41 = new Kc41();
/*  72 */           kc41 = (Kc41)sess.load(Kc41.class, 
/*  73 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*  74 */           String eae024 = "0";
/*  75 */           String eae025 = "I";
/*  76 */           if (kc41.getAae016().equals("5")) {
/*  77 */             eae024 = "2";
/*  78 */             eae025 = "D";
/*  79 */             kc41.setAae016("2");
/*  80 */             sess.update(kc41);
/*  81 */           } else if (kc41.getAae016().equals("4")) {
/*  82 */             eae024 = "1";
/*  83 */             eae025 = "U";
/*  84 */             kc41.setAae016("1");
/*  85 */             sess.update(kc41);
/*  86 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/*  87 */             if (kc41_1 != null) {
/*  88 */               kc41_1.setAae016("2");
/*  89 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/*  92 */             kc41.setAae016("1");
/*  93 */             sess.update(kc41);
/*     */           } 
/*  95 */           YgBS bs = new YgBS();
/*  96 */           YgDTO ygdto = new YgDTO();
/*  97 */           ygdto.setAaa121("K10075");
/*  98 */           ygdto.setAac001(kc41.getAac001().toString());
/*  99 */           ygdto.setEae024(eae024);
/* 100 */           ygdto.setFunctionid("1f5260b3d98971d31590d0383aca6fcf");
/* 101 */           ygdto.setFromdata("0");
/* 102 */           ygdto.setSyncStatus(eae025);
/* 103 */           ygdto.setSystemid("005");
/*     */           
/* 105 */           bs.banli(ygdto);
/*     */         }
/*     */       
/*     */       } 
/* 109 */     } else if (dto.getSh().equals("2")) {
/* 110 */       for (int i = 0; i < jList.size(); i++) {
/* 111 */         JSONObject jo = jList.getJSONObject(i);
/* 112 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 113 */           Kc41 kc41 = new Kc41();
/* 114 */           String eae024 = "0";
/* 115 */           String eae025 = "I";
/* 116 */           kc41 = (Kc41)sess.load(Kc41.class, 
/* 117 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 118 */           if (kc41.getAae016().equals("5")) {
/* 119 */             eae024 = "2";
/* 120 */             eae025 = "D";
/* 121 */             kc41.setAae016("1");
/* 122 */             sess.update(kc41);
/* 123 */           } else if (kc41.getAae016().equals("4")) {
/* 124 */             eae024 = "1";
/* 125 */             eae025 = "U";
/* 126 */             kc41.setAae016("2");
/* 127 */             sess.update(kc41);
/* 128 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/* 129 */             if (kc41_1 != null) {
/* 130 */               kc41_1.setAae016("1");
/* 131 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/* 134 */             kc41.setAae016("2");
/* 135 */             sess.update(kc41);
/*     */           } 
/* 137 */           YgBS bs = new YgBS();
/* 138 */           YgDTO ygdto = new YgDTO();
/* 139 */           ygdto.setAaa121("K10075");
/* 140 */           ygdto.setAac001(kc41.getAac001().toString());
/* 141 */           ygdto.setEae024(eae024);
/* 142 */           ygdto.setFunctionid("1f5260b3d98971d31590d0383aca6fcf");
/* 143 */           ygdto.setFromdata("0");
/* 144 */           ygdto.setSyncStatus(eae025);
/* 145 */           ygdto.setSystemid("005");
/* 146 */           bs.banli(ygdto);
/*     */         } 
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
/*     */   public Long save(EgressHospitalizeDTO ehDTO) throws Exception {
/* 163 */     String eae024 = "0";
/* 164 */     String eae025 = "I";
/* 165 */     Long aaz267 = null;
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 in ('6','0','4','5') and aac001= " + ehDTO.getAac001()).uniqueResult();
/* 168 */     if (kc41_1 != null) {
/* 169 */       throw new AppException("璇ヤ汉鍛樻湁鏈鏍哥殑淇℃伅锛侊紒");
/*     */     }
/* 171 */     EgressHospitalizeBS eBS = new EgressHospitalizeBS();
/* 172 */     if (ehDTO.getFlag().equals("2")) {
/* 173 */       eBS.go_Back(ehDTO);
/* 174 */       eae024 = "2";
/* 175 */       eae025 = "U";
/*     */     } else {
/* 177 */       if (ehDTO.getAaz267() != null) {
/* 178 */         eBS.goBack1(ehDTO);
/* 179 */         eae024 = "1";
/* 180 */         eae025 = "T";
/*     */       } else {
/* 182 */         ehDTO.setEka010("0");
/*     */       } 
/* 184 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 185 */       logDto.setAaa121("K10014");
/*     */       try {
/* 187 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10014", "2");
/* 188 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 189 */       } catch (Exception e) {
/* 190 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/* 192 */       ehDTO.setAaz002(this.aaz002);
/* 193 */       ehDTO.setAaz308(this.aaz308);
/* 194 */       aaz267 = eBS.saveInfo1(ehDTO);
/*     */       
/* 196 */       updateTelInfo(ehDTO.getAac001(), ehDTO.getEac101(), ehDTO.getAae0142());
/*     */ 
/*     */       
/* 199 */       if ((ehDTO.getAae013().equals("1") || ehDTO.getAae013().equals("棣栬瘖")) && ehDTO.getAae013() != null) {
/* 200 */         PrintManager.addBillPrint("JX03010033", "", "aaz267 " + aaz267 + " aae013 1 ", true, 1);
/*     */       } else {
/*     */         
/* 203 */         PrintManager.addBillPrint("JX03010035", "", "aaz267 " + aaz267 + " aae013 2 ", true, 1);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 208 */     YgBS bs = new YgBS();
/* 209 */     YgDTO ygdto = new YgDTO();
/* 210 */     ygdto.setAaa121("K10014");
/* 211 */     ygdto.setAac001(ehDTO.getAac001().toString());
/* 212 */     ygdto.setEae024(eae024);
/* 213 */     ygdto.setFunctionid("4028c72016cc598e0116cc77bf1e0004");
/* 214 */     ygdto.setFromdata("0");
/* 215 */     ygdto.setSyncStatus(eae025);
/* 216 */     ygdto.setSystemid("005");
/* 217 */     bs.shouli(ygdto);
/* 218 */     return aaz267;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checklbf(CheckRegDTO chrDTO) throws AppException {
/* 227 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 228 */     RetCodeDTO dto = new RetCodeDTO();
/* 229 */     dto.setLbfflag(prrbs.checklbf(chrDTO.getAae030(), chrDTO.getAac001(), chrDTO.getEae020()));
/* 230 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsg(Long aac001, String aae140) throws AppException, SQLException {
/* 237 */     EgressHospitalizeBS prrbs = new EgressHospitalizeBS();
/* 238 */     return prrbs.isTheBody(aac001, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsgs(Long aac001, String aae140) throws AppException, SQLException {
/* 246 */     EgressHospitalizeBS prrbs = new EgressHospitalizeBS();
/* 247 */     return prrbs.isTheBodys(aac001, aae140);
/*     */   }
/*     */ 
/*     */   
/*     */   public Kc42 getKc20(Long aaz267) {
/* 252 */     EgressHospitalizeBS prrbs = new EgressHospitalizeBS();
/* 253 */     return prrbs.getKc20(aaz267);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetCodeDTO checkPatRelReg(CheckRegDTO chrDTO) throws AppException {
/* 259 */     PatientRelocatedRegBS prrbs = new PatientRelocatedRegBS();
/* 260 */     return prrbs.checkPatRelReg(chrDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 267 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 268 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 274 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 275 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/* 281 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 282 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/* 289 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 290 */     return bs.getAae005dy(aac001);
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
/* 301 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 302 */     bs.updateTelInfo(aac001, eac101, aae014);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\egresshospitalize\EgressHospitalizeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
