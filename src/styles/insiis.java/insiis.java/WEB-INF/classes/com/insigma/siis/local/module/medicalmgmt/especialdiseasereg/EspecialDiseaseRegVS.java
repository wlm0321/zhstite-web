/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialdiseasereg;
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
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.module.task.taskzw20.TaskZw20VS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  69 */     if (dto.getSh().equals("1")) {
/*  70 */       for (int i = 0; i < jList.size(); i++) {
/*  71 */         JSONObject jo = jList.getJSONObject(i);
/*  72 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/*  73 */           Kc41 kc41 = new Kc41();
/*  74 */           String eae024 = "0";
/*  75 */           String eae025 = "I";
/*  76 */           kc41 = (Kc41)sess.load(Kc41.class, 
/*  77 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*  78 */           if (kc41.getAae016().equals("5")) {
/*  79 */             kc41.setAae016("2");
/*  80 */             sess.update(kc41);
/*  81 */           } else if (kc41.getAae016().equals("4")) {
/*  82 */             kc41.setAae016("1");
/*  83 */             sess.update(kc41);
/*  84 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/*  85 */             if (kc41_1 != null) {
/*  86 */               kc41_1.setAae016("2");
/*  87 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/*  90 */             kc41.setAae016("1");
/*  91 */             sess.update(kc41);
/*     */           } 
/*     */           
/*  94 */           if (kc41.getAae189() != null && !"".equals(kc41.getAae189())) {
/*  95 */             (new TaskZw20VS()).Bjzw8008(SysUtil.getCacheCurrentUser().getUser().getUsername(), kc41.getAae189(), "10");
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
/* 130 */           YgBS bs = new YgBS();
/* 131 */           YgDTO ygdto = new YgDTO();
/* 132 */           ygdto.setAaa121("K10076");
/* 133 */           ygdto.setAac001(kc41.getAac001().toString());
/* 134 */           ygdto.setEae024(eae024);
/* 135 */           ygdto.setFunctionid("634ff0c80fe082eb505d61b3ae78536f");
/* 136 */           ygdto.setFromdata("0");
/* 137 */           ygdto.setSyncStatus(eae025);
/* 138 */           ygdto.setSystemid("005");
/* 139 */           bs.banli(ygdto);
/*     */         }
/*     */       
/*     */       } 
/* 143 */     } else if (dto.getSh().equals("2")) {
/* 144 */       for (int i = 0; i < jList.size(); i++) {
/* 145 */         JSONObject jo = jList.getJSONObject(i);
/* 146 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 147 */           Kc41 kc41 = new Kc41();
/* 148 */           String eae024 = "0";
/* 149 */           String eae025 = "I";
/* 150 */           kc41 = (Kc41)sess.load(Kc41.class, 
/* 151 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/* 152 */           if (kc41.getAae016().equals("5")) {
/* 153 */             eae024 = "2";
/* 154 */             eae025 = "D";
/* 155 */             kc41.setAae016("1");
/* 156 */             sess.update(kc41);
/* 157 */           } else if (kc41.getAae016().equals("4")) {
/* 158 */             eae024 = "1";
/* 159 */             eae025 = "U";
/* 160 */             kc41.setAae016("2");
/* 161 */             sess.update(kc41);
/* 162 */             Kc41 kc41_1 = (Kc41)sess.createQuery("from Kc41 where aae016 = '6' and aac001= " + kc41.getAac001()).uniqueResult();
/* 163 */             if (kc41_1 != null) {
/* 164 */               kc41_1.setAae016("1");
/* 165 */               sess.update(kc41_1);
/*     */             } 
/*     */           } else {
/* 168 */             kc41.setAae016("2");
/* 169 */             sess.update(kc41);
/*     */           } 
/* 171 */           YgBS bs = new YgBS();
/* 172 */           YgDTO ygdto = new YgDTO();
/* 173 */           ygdto.setAaa121("K10076");
/* 174 */           ygdto.setAac001(kc41.getAac001().toString());
/* 175 */           ygdto.setEae024(eae024);
/* 176 */           ygdto.setFunctionid("634ff0c80fe082eb505d61b3ae78536f");
/* 177 */           ygdto.setFromdata("0");
/* 178 */           ygdto.setSyncStatus(eae025);
/* 179 */           ygdto.setSystemid("005");
/* 180 */           bs.banli(ygdto);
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
/* 195 */     String eae024 = "0";
/* 196 */     String eae025 = "I";
/* 197 */     HBSession sess = HBUtil.getHBSession();
/* 198 */     List<Kc41> kc41Lst = sess.createQuery("from Kc41 where aae016 in ('6','0','4','5') and aka083='33' and aac001= " + edrDTO.getAac001()).list();
/* 199 */     if (kc41Lst.size() > 0) {
/* 200 */       throw new AppException("璇ヤ汉鍛樻湁鏈鏍哥殑淇℃伅锛侊紒");
/*     */     }
/* 202 */     EspecialDiseaseRegBS eBS = new EspecialDiseaseRegBS();
/* 203 */     if (edrDTO.getFlag().equals("2")) {
/* 204 */       eBS.go_Back(edrDTO);
/* 205 */       eae024 = "2";
/* 206 */       eae025 = "D";
/*     */     } else {
/* 208 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 209 */       logDto.setAaa121("K10011");
/*     */       try {
/* 211 */         this.aaz002 = BusinessLogBS.initializeBusLog("K10011", "2");
/* 212 */         this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "KC41");
/* 213 */       } catch (Exception e) {
/* 214 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */       } 
/* 216 */       edrDTO.setAaz002(this.aaz002);
/* 217 */       edrDTO.setAaz308(this.aaz308);
/* 218 */       if (edrDTO.getAaz267() != null) {
/* 219 */         eBS.goBack1(edrDTO);
/* 220 */         eae024 = "1";
/* 221 */         eae025 = "U";
/*     */       } else {
/* 223 */         edrDTO.setEka010("0");
/*     */       } 
/*     */       
/* 226 */       updateTelInfo(edrDTO.getAac001(), edrDTO.getEac101(), edrDTO.getAae0142());
/* 227 */       eBS.saveInfo1(edrDTO);
/*     */     } 
/*     */     
/* 230 */     YgBS bs = new YgBS();
/* 231 */     YgDTO ygdto = new YgDTO();
/* 232 */     ygdto.setAaa121("K10011");
/* 233 */     ygdto.setAac001(edrDTO.getAac001().toString());
/* 234 */     ygdto.setEae024(eae024);
/* 235 */     ygdto.setFunctionid("4028c72016f541540116f66bf2c90005");
/* 236 */     ygdto.setFromdata("0");
/* 237 */     ygdto.setSyncStatus(eae025);
/* 238 */     ygdto.setSystemid("005");
/* 239 */     bs.shouli(ygdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsgInfo(Long aac001) throws AppException {
/* 249 */     EspecialDiseaseRegBS edrBS = new EspecialDiseaseRegBS();
/* 250 */     return edrBS.isTheBody(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EgDTO checkMsgInfos(Long aac001) throws AppException {
/* 258 */     EspecialDiseaseRegBS edrBS = new EspecialDiseaseRegBS();
/* 259 */     return edrBS.isTheBodys(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO> getAka035KeyAndValue(OrgInstitusectionDTO oiDTO) throws AppException {
/* 264 */     return (new EspecialDiseaseRegBS()).getAka035KeyAndValue(oiDTO);
/*     */   }
/*     */   
/*     */   public EgDTO checkAka120(String aka120, Long aac001) throws AppException {
/* 268 */     return (new EspecialDiseaseRegBS()).checkAka120(aka120, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/* 276 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 277 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/* 283 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 284 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTelToAcc001(Long aac001) throws AppException {
/* 290 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 291 */     return bs.getTelToAcc001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae005dy(Long aac001) throws AppException {
/* 298 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 299 */     return bs.getAae005dy(aac001);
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
/* 310 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 311 */     bs.updateTelInfo(aac001, eac101, aae014);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialdiseasereg\EspecialDiseaseRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
