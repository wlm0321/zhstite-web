/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.especialblacklistmgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspBlackListDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspecialBlackListMgmtBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspecialBlackListMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.EspecialBlackListMgmtQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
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
/*     */ public class EspecialBlackListMgmtVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   Long aaz308;
/*     */   
/*     */   public EspecialBlackListMgmtDTO espQuery(EspecialBlackListMgmtQueryDTO eblmqDTO) throws AppException {
/*  39 */     return (new EspecialBlackListMgmtBS()).espBlackListQuery(eblmqDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EspecialBlackListMgmtDTO queryEspItem(EspBlackListDTO eblDTO) throws AppException {
/*  48 */     return (new EspecialBlackListMgmtBS()).queryEspItem(eblDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveList(EspecialBlackListMgmtDTO eblmDTO) throws AppException {
/*  57 */     String jsonstr = eblmDTO.getGrid1Data();
/*  58 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  59 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  60 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  61 */       boolean checked = jObj.getBoolean("check");
/*  62 */       if (checked) {
/*  63 */         EspecialBlackListMgmtBS eblmBS = new EspecialBlackListMgmtBS();
/*  64 */         BusinessLogDTO logDto = new BusinessLogDTO();
/*  65 */         logDto.setAaa121("K10025");
/*  66 */         eblmDTO.setCheck(Boolean.valueOf(checked));
/*  67 */         eblmDTO.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  68 */         HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */         try {
/*  70 */           tmp = MedicalCommonBS.getQualification(Long.valueOf(jObj.getLong("aac001")), HBUtil.getSysdate());
/*  71 */         } catch (Exception e) {
/*  72 */           e.printStackTrace();
/*     */         } 
/*  74 */         eblmDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*  75 */         PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/*  76 */         eblmDTO.setAaz159(piBS.getPersonnelInsuranceOne(eblmDTO.getAac001().longValue(), eblmDTO.getEae020()).getAaz159());
/*  77 */         eblmDTO.setEaz028("11");
/*  78 */         eblmDTO.setEaz027(HBUtil.getSysdate());
/*  79 */         eblmDTO.setAae036(HBUtil.getSysdate());
/*  80 */         eblmDTO.setAaz002(BusinessLogBS.initializeBusLog("K10024", "2"));
/*  81 */         if (jObj.getLong("aaz308") == -1L) {
/*  82 */           eblmDTO.setAaz308(BusinessLogBS.initializeBusEvent(eblmDTO.getAaz002(), "KC52"));
/*  83 */           eblmBS.setAaz308(new Long(-1L));
/*     */         } else {
/*  85 */           eblmDTO.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/*  86 */           eblmBS.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/*     */         } 
/*  88 */         eblmDTO.setEaz025("4");
/*  89 */         eblmDTO.setEaa033(HBUtil.getSysdate());
/*  90 */         eblmDTO.setEaz026("1");
/*  91 */         eblmDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  92 */         eblmDTO.setAae016("1");
/*  93 */         this.aaz308 = eblmDTO.getAaz308();
/*  94 */         this.aaz002 = eblmDTO.getAaz002();
/*  95 */         eblmBS.saveBlackList(eblmDTO);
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
/* 106 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 125 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 127 */     catch (Exception e) {
/* 128 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */     
/*     */     try {
/* 132 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 134 */     catch (Exception e) {
/* 135 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\especialblacklistmgmt\EspecialBlackListMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
