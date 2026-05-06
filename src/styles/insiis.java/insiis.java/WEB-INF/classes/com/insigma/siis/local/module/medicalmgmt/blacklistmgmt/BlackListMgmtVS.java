/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.blacklistmgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListMgmtBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.bs.BlackListQueryDTO;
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
/*     */ public class BlackListMgmtVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private Long aaz308;
/*     */   
/*     */   public BlackListMgmtDTO queryInfo(BlackListQueryDTO blqDTO) throws AppException {
/*  32 */     return (new BlackListMgmtBS()).blackListQuery(blqDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveInfo(BlackListMgmtDTO blmDTO) throws AppException {
/*     */     try {
/*  42 */       this.aaz002 = BusinessLogBS.initializeBusLog("K10024", "2");
/*  43 */     } catch (Exception e) {
/*  44 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  46 */     blmDTO.setAaz002(this.aaz002);
/*  47 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  49 */       tmp = MedicalCommonBS.getQualification(blmDTO.getAac001(), HBUtil.getSysdate());
/*  50 */     } catch (Exception e) {
/*  51 */       e.printStackTrace();
/*     */     } 
/*  53 */     blmDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/*  54 */     PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/*  55 */     blmDTO.setAaz159(piBS.getPersonnelInsuranceOne2(blmDTO.getAac001().longValue(), (String)tmp.get(Integer.valueOf(3))).getAaz159());
/*  56 */     blmDTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  57 */     blmDTO.setAae036(HBUtil.getSysdate());
/*  58 */     BlackListMgmtBS bmBS = new BlackListMgmtBS();
/*  59 */     if (blmDTO.getFlag().equals("2")) {
/*  60 */       String jsonstr = blmDTO.getGrid1Data();
/*  61 */       JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  62 */       for (int i = 0; i < jsonArray.size(); i++) {
/*  63 */         JSONObject jObj = jsonArray.getJSONObject(i);
/*  64 */         boolean checked = jObj.getBoolean("check");
/*  65 */         if (checked) {
/*  66 */           blmDTO.setAaz307(Long.valueOf(jObj.getLong("aaz308")));
/*  67 */           blmDTO.setAaz308(BusinessLogBS.initializeBusEvent(blmDTO.getAaz002(), "KC52"));
/*  68 */           blmDTO.setEaa033(Long.valueOf(jObj.getLong("eaa033")));
/*  69 */           blmDTO.setEaa034(Long.valueOf(jObj.getLong("eaa034")));
/*  70 */           blmDTO.setEaz028("12");
/*  71 */           bmBS.saveBlackList(blmDTO);
/*     */         }
/*     */       
/*     */       }
/*     */     
/*  76 */     } else if (blmDTO.getFlag().equals("1")) {
/*  77 */       blmDTO.setAaz307(Long.valueOf(0L));
/*  78 */       blmDTO.setAaz308(BusinessLogBS.initializeBusEvent(blmDTO.getAaz002(), "KC52"));
/*  79 */       blmDTO.setEaz028("11");
/*  80 */       bmBS.saveBlackList(blmDTO);
/*     */     } else {
/*     */       
/*  83 */       blmDTO.setAaz307(blmDTO.getAaz308());
/*  84 */       blmDTO.setAaz308(BusinessLogBS.initializeBusEvent(blmDTO.getAaz002(), "KC52"));
/*  85 */       blmDTO.setEaz028("13");
/*  86 */       bmBS.saveBlackList(blmDTO);
/*     */     } 
/*  88 */     AuditManager.addAudit(this.aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  96 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 111 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */     }
/* 113 */     catch (Exception e) {
/* 114 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */   public Long getAaz002() {
/* 118 */     return this.aaz002;
/*     */   }
/*     */   public void setAaz002(Long aaz002) {
/* 121 */     this.aaz002 = aaz002;
/*     */   }
/*     */   public Long getAaz308() {
/* 124 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 127 */     this.aaz308 = aaz308;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\blacklistmgmt\BlackListMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
