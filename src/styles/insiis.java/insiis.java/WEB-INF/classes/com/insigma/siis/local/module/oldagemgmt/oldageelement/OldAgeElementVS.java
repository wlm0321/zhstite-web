/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.oldageelement;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementLoadDTO;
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
/*     */ public class OldAgeElementVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OldAgeElementDTO> retriveElementsInfo(Long aac001) throws AppException {
/*  35 */     return (new OldAgeElementBS()).retriveElementsInfo(aac001);
/*     */   }
/*     */   
/*     */   public OldAgeElementLoadDTO loadAzz001Info(Long aac001) throws AppException {
/*  39 */     return (new OldAgeElementBS()).loadAzz001Info(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double retriveEae026Value(Long aae001) throws AppException {
/*  49 */     Long time = Long.valueOf(aae001.longValue() * 100L + 1L);
/*  50 */     return Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("02", time));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double retriveEic002Value(Double aic020, Double eae026) throws AppException {
/*  60 */     return Double.valueOf(Arith.div(aic020.doubleValue(), eae026.doubleValue(), 5));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgeElementDTO> newElementInfo(Long aac001, Long aae042) throws AppException {
/*  71 */     PeopleInsuranceDTO dto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus1(aac001);
/*  72 */     Long aaz159 = dto.getAaz159();
/*  73 */     return (new OldAgeElementBS()).newElementInfo(aac001, aaz159, aae042);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void newAccountInfo(Long aac001, Long aae042) throws AppException {
/*  83 */     PeopleInsuranceDTO dto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus1(aac001);
/*  84 */     Long aaz159 = dto.getAaz159();
/*  85 */     OldageAccountBS.calculatertAccount(aaz159, aae042, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OldAgeElementDTO oldAgeElementDTO) throws AppException {
/*  96 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10013", "2");
/*  97 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA2");
/*  98 */     String jsonstr = oldAgeElementDTO.getGridItemData();
/*  99 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 100 */     List<OldAgeElementDTO> elementLst = new ArrayList<OldAgeElementDTO>();
/* 101 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 102 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 103 */       oldAgeElementDTO = new OldAgeElementDTO();
/* 104 */       oldAgeElementDTO.setAaz002(aaz002);
/* 105 */       oldAgeElementDTO.setAaz308(aaz308);
/* 106 */       oldAgeElementDTO.setAac001(Long.valueOf(jObj.getString("aac001")));
/* 107 */       oldAgeElementDTO.setAaz001(Long.valueOf(jObj.getString("aaz001")));
/* 108 */       oldAgeElementDTO.setAae001(Long.valueOf(jObj.getString("aae001")));
/* 109 */       oldAgeElementDTO.setAic020(Double.valueOf(jObj.getString("aic020")));
/* 110 */       oldAgeElementDTO.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 111 */       oldAgeElementDTO.setEae026(Double.valueOf(Double.parseDouble(jObj.getString("eae026"))));
/* 112 */       oldAgeElementDTO.setEic002(Double.valueOf(jObj.getString("eic002")));
/* 113 */       oldAgeElementDTO.setEic003(Double.valueOf(jObj.getString("eic003")));
/* 114 */       elementLst.add(oldAgeElementDTO);
/*     */     } 
/*     */     
/* 117 */     OldAgeElementBS oldAgeElementBS = new OldAgeElementBS();
/* 118 */     oldAgeElementBS.setElementLst(elementLst);
/* 119 */     oldAgeElementBS.save();
/* 120 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 128 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 141 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\oldageelement\OldAgeElementVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
