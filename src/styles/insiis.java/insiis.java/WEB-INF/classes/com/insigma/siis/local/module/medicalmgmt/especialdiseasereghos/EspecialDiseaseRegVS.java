/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasereghos;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EgDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialDiseaseRegBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialDiseaseRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.EspecialDiseaseReghosBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ public class EspecialDiseaseRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public void doaudit(EspecialDiseaseRegDTO dto) throws Exception {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  62 */     if (dto.getSh().equals("1")) {
/*  63 */       for (int i = 0; i < jList.size(); i++) {
/*  64 */         JSONObject jo = jList.getJSONObject(i);
/*  65 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  66 */           Kc41 kc41 = new Kc41();
/*  67 */           String eae024 = "0";
/*  68 */           String eae025 = "I";
/*  69 */           kc41 = (Kc41)sess.load(Kc41.class, 
/*  70 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*  71 */           if (kc41.getAae016().equals("5")) {
/*  72 */             kc41.setAae016("2");
/*  73 */             sess.update(kc41);
/*  74 */           } else if (kc41.getAae016().equals("4")) {
/*  75 */             kc41.setAae016("1");
/*  76 */             sess.update(kc41);
/*  77 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/*  78 */             if (kc41_1 != null) {
/*  79 */               kc41_1.setAae016("2");
/*  80 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/*  83 */             kc41.setAae016("1");
/*  84 */             sess.update(kc41);
/*     */           }
/*     */         
/*     */         } 
/*     */       } 
/*  89 */     } else if (dto.getSh().equals("2")) {
/*  90 */       for (int i = 0; i < jList.size(); i++) {
/*  91 */         JSONObject jo = jList.getJSONObject(i);
/*  92 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  93 */           Kc41 kc41 = new Kc41();
/*  94 */           String eae024 = "0";
/*  95 */           String eae025 = "I";
/*  96 */           kc41 = (Kc41)sess.load(Kc41.class, 
/*  97 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*  98 */           if (kc41.getAae016().equals("5")) {
/*  99 */             eae024 = "2";
/* 100 */             eae025 = "D";
/* 101 */             kc41.setAae016("1");
/* 102 */             sess.update(kc41);
/* 103 */           } else if (kc41.getAae016().equals("4")) {
/* 104 */             eae024 = "1";
/* 105 */             eae025 = "U";
/* 106 */             kc41.setAae016("2");
/* 107 */             sess.update(kc41);
/* 108 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/* 109 */             if (kc41_1 != null) {
/* 110 */               kc41_1.setAae016("1");
/* 111 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/* 114 */             kc41.setAae016("2");
/* 115 */             sess.update(kc41);
/*     */           } 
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
/*     */   public void save1(EspecialDiseaseRegDTO edrDTO) throws Exception {
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     List<Kc41> kc41Lst = sess.createQuery("from Kc41 where aae016 in ('6','0','4','5') and aka083='33' and aac001= " + edrDTO.getAac001()).list();
/* 133 */     if (kc41Lst.size() > 0) {
/* 134 */       throw new AppException("璇ヤ汉鍛樻湁鏈鏍哥殑淇℃伅锛侊紒");
/*     */     }
/* 136 */     EspecialDiseaseReghosBS eBS = new EspecialDiseaseReghosBS();
/*     */     
/* 138 */     updateTelInfo(edrDTO.getAac001(), edrDTO.getEac101(), edrDTO.getAae0142());
/* 139 */     if (edrDTO.getFlag().equals("2")) {
/* 140 */       eBS.go_Back(edrDTO);
/* 141 */     } else if (edrDTO.getFlag().equals("3")) {
/* 142 */       eBS.updateInfo(edrDTO);
/*     */     } else {
/*     */       
/* 145 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 146 */       logDto.setAaa121("K10011");
/*     */       try {
/* 148 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10011", "2");
/* 149 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 150 */       } catch (Exception e) {
/* 151 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/* 153 */       edrDTO.setAaz002(this.aaz002);
/* 154 */       edrDTO.setAaz308(this.aaz308);
/* 155 */       if (edrDTO.getAaz267() != null) {
/* 156 */         eBS.goBack1(edrDTO);
/*     */       } else {
/* 158 */         edrDTO.setEka010("1");
/*     */       } 
/*     */       
/* 161 */       updateTelInfo(edrDTO.getAac001(), edrDTO.getEac101(), edrDTO.getAae0142());
/* 162 */       eBS.saveInfo1(edrDTO);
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
/*     */   public EgDTO checkMsgInfo(Long aac001, String flag) throws AppException {
/* 176 */     EspecialDiseaseReghosBS edrBS = new EspecialDiseaseReghosBS();
/* 177 */     return edrBS.isTheBody(aac001, flag);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsgInfos(Long aac001) throws AppException {
/* 185 */     EspecialDiseaseRegBS edrBS = new EspecialDiseaseRegBS();
/* 186 */     return edrBS.isTheBodys(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 191 */     return (new EspecialDiseaseRegBS()).getAka035KeyAndValue(oiDTO);
/*     */   }
/*     */   
/*     */   public EgDTO checkAka120(String aka120, Long aac001) throws AppException {
/* 195 */     return (new EspecialDiseaseRegBS()).checkAka120(aka120, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 203 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 204 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 210 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 211 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/* 217 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 218 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/* 225 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 226 */     return bs.getAae005dy(aac001);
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
/* 237 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 238 */     bs.updateTelInfo(aac001, eac101, aae014);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasereghos\EspecialDiseaseRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
