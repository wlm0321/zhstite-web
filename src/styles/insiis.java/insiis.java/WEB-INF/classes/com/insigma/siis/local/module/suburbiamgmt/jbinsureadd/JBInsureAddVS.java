/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jbinsureadd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AB02DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsurancesDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelations;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JBInsureAddBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JBInsureAddDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class JBInsureAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInsuranceDTO> getPersonReg(Long aac001) throws AppException {
/*  68 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  69 */     return bs.getPeopleQTInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getJBdjcx(Long aac001) throws AppException {
/*  80 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/*  81 */     List<FindJBPeopleDTO> dtoLst = bs.getJBdjcx(aac001);
/*  82 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/*  83 */       return false;
/*     */     }
/*  85 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PropertyAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/*  96 */     PropertyAlterBS bs = new PropertyAlterBS();
/*  97 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAc43Aae140(Long aac001, String aae140) throws AppException {
/* 108 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 109 */     List<Ac20DTO> ac20list = bs.personinsurecheck(aac001, aae140);
/* 110 */     if (ac20list != null && !ac20list.isEmpty()) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001_bzd(Long aaz001) throws AppException {
/* 124 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 125 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<UnitsInsureDTO> getJBUnits(Long aaz001, String eac066) throws AppException {
/* 136 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 137 */     SysCal syscal = new SysCal();
/* 138 */     Long aae035 = syscal.getOpym();
/* 139 */     List<UnitsInsureDTO> unitList = bs.findUnits(aaz001, eac066, aae035);
/* 140 */     List<UnitsInsureDTO> unitInsureList = new ArrayList<UnitsInsureDTO>();
/* 141 */     for (int i = 0; i < unitList.size(); i++) {
/* 142 */       UnitsInsureDTO dto = new UnitsInsureDTO();
/* 143 */       if (((UnitsInsureDTO)unitList.get(i)).getAae140().equals("12") || ((UnitsInsureDTO)unitList.get(i)).getAae140().equals("17")) {
/* 144 */         CopyIgnoreProperty.copy(unitList.get(i), dto);
/* 145 */         unitInsureList.add(dto);
/*     */       } 
/*     */     } 
/* 148 */     return unitInsureList;
/*     */   }
/*     */   
/*     */   public void checkPersonInsuer(Long aaz001, Long aac001, String list3Data, String eac066) throws AppException {
/* 152 */     JSONArray list3List = JSONArray.fromObject(list3Data);
/* 153 */     List<PersonInsurancesDTO> list = new ArrayList<PersonInsurancesDTO>();
/* 154 */     for (int i = 0; i < list3List.size(); i++) {
/* 155 */       JSONObject jObj = list3List.getJSONObject(i);
/* 156 */       boolean checked = jObj.getBoolean("check");
/* 157 */       if (checked) {
/* 158 */         PersonInsurancesDTO dto = new PersonInsurancesDTO();
/* 159 */         if (jObj.containsKey("aae140")) {
/* 160 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 162 */         if (jObj.containsKey("ezd001")) {
/* 163 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 165 */         if (jObj.containsKey("aaz289")) {
/* 166 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/*     */         
/* 169 */         if (jObj.containsKey("eac086")) {
/* 170 */           dto.setEac086(jObj.getString("eac086"));
/*     */         }
/* 172 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 176 */     if (list != null && !list.isEmpty()) {
/* 177 */       (new InsuranceRelations()).Relation(aaz001, aac001, list, eac066);
/*     */     } else {
/* 179 */       throw new AppException("璇峰厛鍕鹃€夎鍙傚姞鐨勯櫓绉?);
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
/*     */   public Long save(JBInsureAddDTO dto) throws AppException {
/* 191 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 192 */     logDto.setAaa121(dto.getAaa121());
/* 193 */     JSONArray jList3 = JSONArray.fromObject(dto.getList3Data());
/* 194 */     List<AB02DTO> list3Lst = new ArrayList<AB02DTO>();
/* 195 */     for (int i = 0; i < jList3.size(); i++) {
/* 196 */       boolean checked; JSONObject jo = jList3.getJSONObject(i);
/*     */       
/* 198 */       if (jo.containsKey("check")) {
/* 199 */         checked = jo.getBoolean("check");
/*     */       } else {
/* 201 */         checked = false;
/*     */       } 
/* 203 */       if (checked) {
/* 204 */         AB02DTO ab02 = new AB02DTO();
/* 205 */         if (jo.containsKey("aab033"))
/* 206 */           ab02.setAab033(jo.getString("aab033")); 
/* 207 */         if (jo.containsKey("aae140"))
/* 208 */           ab02.setAae140(jo.getString("aae140")); 
/* 209 */         if (jo.containsKey("aaz289"))
/* 210 */           ab02.setAaz289(jo.getString("aaz289")); 
/* 211 */         if (jo.containsKey("aaa027"))
/* 212 */           ab02.setAaa027(jo.getString("aaa027")); 
/* 213 */         if (jo.containsKey("eac086"))
/* 214 */           ab02.setEac086(jo.getString("eac086")); 
/* 215 */         if (jo.containsKey("ezd001"))
/* 216 */           ab02.setEzd001(jo.getString("ezd001")); 
/* 217 */         if (jo.containsKey("aac013"))
/* 218 */           ab02.setAac013(jo.getString("aac013")); 
/* 219 */         if (jo.containsKey("aic020"))
/* 220 */           ab02.setAic020(Double.valueOf(jo.getDouble("aic020"))); 
/* 221 */         list3Lst.add(ab02);
/*     */       } 
/*     */     } 
/* 224 */     dto.setList3List(list3Lst);
/*     */     
/* 226 */     Long aaz002 = null;
/*     */     try {
/* 228 */       aaz002 = BusinessLogBS.initializeBusLog(dto.getAaa121(), "1");
/* 229 */     } catch (Exception e) {
/* 230 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 232 */     dto.setAaz002(aaz002);
/* 233 */     if (dto.getEac101().equals("") || dto.getEac101().equals(null)) {
/* 234 */       dto.setEac101("0");
/*     */     }
/* 236 */     if (dto.getAae006().equals("") || dto.getAae006().equals(null)) {
/* 237 */       dto.setAae006("--");
/*     */     }
/*     */     
/* 240 */     JBInsureAddBS bs = new JBInsureAddBS();
/* 241 */     bs.save(dto);
/* 242 */     AuditManager.addAudit(aaz002);
/* 243 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 259 */     JBInsureAddBS bs = new JBInsureAddBS();
/* 260 */     bs.audit(aaz002);
/* 261 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jbinsureadd\JBInsureAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
