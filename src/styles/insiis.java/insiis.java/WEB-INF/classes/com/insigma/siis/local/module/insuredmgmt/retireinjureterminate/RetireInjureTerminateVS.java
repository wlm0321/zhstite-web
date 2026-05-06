/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.retireinjureterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInjureTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class RetireInjureTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<RetireInjureTerminateDTO> getPersonInjureNeedTerminate(String sex) throws AppException {
/*  34 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  35 */     return bs.getPersonInjureNeedTerminate(sex);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(RetireInjureTerminateDTO retireInjureDto) throws AppException {
/*  45 */     Long aaz002 = null;
/*     */     try {
/*  47 */       aaz002 = BusinessLogBS.initializeBusLog("A20076", "1");
/*  48 */     } catch (Exception e) {
/*  49 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  52 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/*  53 */     PersonnelInsuranceBS personnelBs = new PersonnelInsuranceBS();
/*  54 */     SysCal syscal = new SysCal();
/*     */     
/*  56 */     JSONArray jList = JSONArray.fromObject(retireInjureDto.getMenData());
/*  57 */     JSONArray jList2 = JSONArray.fromObject(retireInjureDto.getWomenData());
/*  58 */     String aac050 = "31";
/*  59 */     String aae160 = "331";
/*  60 */     String aae035 = DateUtil.getYmdByYm(DateUtil.addMonths(syscal, -1, 3)).toString(); int i;
/*  61 */     for (i = 0; i < jList.size(); i++) {
/*  62 */       JSONObject jObj = jList.getJSONObject(i);
/*  63 */       boolean checked = jObj.getBoolean("check");
/*  64 */       if (checked) {
/*  65 */         Long aac001 = null;
/*  66 */         if (jObj.containsKey("aac001")) {
/*  67 */           aac001 = Long.valueOf(jObj.getString("aac001"));
/*     */         }
/*  69 */         Long aaz001 = null;
/*  70 */         if (jObj.containsKey("aaz001")) {
/*  71 */           aaz001 = Long.valueOf(jObj.getString("aaz001"));
/*     */         }
/*     */       } 
/*     */     } 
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
/*  94 */     for (i = 0; i < jList2.size(); i++) {
/*  95 */       JSONObject jObj = jList2.getJSONObject(i);
/*  96 */       boolean checked = jObj.getBoolean("check");
/*  97 */       if (checked) {
/*  98 */         Long aac001 = null;
/*  99 */         if (jObj.containsKey("aac001")) {
/* 100 */           aac001 = Long.valueOf(jObj.getString("aac001"));
/*     */         }
/* 102 */         Long aaz001 = null;
/* 103 */         if (jObj.containsKey("aaz001")) {
/* 104 */           aaz001 = Long.valueOf(jObj.getString("aaz001"));
/*     */         }
/*     */       } 
/*     */     } 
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
/* 127 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 141 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 163 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 164 */     } catch (Exception e) {
/* 165 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\retireinjureterminate\RetireInjureTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
