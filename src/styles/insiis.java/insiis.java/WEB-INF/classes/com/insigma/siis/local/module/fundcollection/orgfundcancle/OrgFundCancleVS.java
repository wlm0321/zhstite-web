/*     */ package WEB.com.insigma.siis.local.module.fundcollection.orgfundcancle;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgFundDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgFundCancleDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgFundCancleEventBS;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class OrgFundCancleVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<OrgFundDTO> getOrgAd10Info(Long aaz001, String aae140, String start, String end, String flag) throws AppException {
/*  34 */     Long aae002begin = null;
/*  35 */     Long aae002end = null;
/*  36 */     if (start != null && !start.equalsIgnoreCase("")) {
/*  37 */       aae002begin = DateUtil.strDateToNum(start);
/*     */     }
/*  39 */     if (end != null && !end.equalsIgnoreCase("")) {
/*  40 */       aae002end = DateUtil.strDateToNum(end);
/*     */     }
/*  42 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*  43 */     return bs.getOrgAd10Info(aaz001, aae140, aae002begin, aae002end, flag);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgFundCancleDTO orgdto) throws AppException {
/*     */     Long aaz002;
/*     */     try {
/*  51 */       aaz002 = BusinessLogBS.initializeBusLog("A10011", "1");
/*  52 */     } catch (Exception e) {
/*  53 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  55 */     List<OrgFundCancleDTO> list = new ArrayList<OrgFundCancleDTO>();
/*  56 */     OrgFundCancleEventBS bs = new OrgFundCancleEventBS();
/*  57 */     JSONArray jList = JSONArray.fromObject(orgdto.getAd10Data());
/*  58 */     for (int i = 0; i < jList.size(); i++) {
/*  59 */       JSONObject jObj = jList.getJSONObject(i);
/*  60 */       boolean checked = jObj.getBoolean("check");
/*  61 */       if (checked) {
/*  62 */         OrgFundCancleDTO dto = new OrgFundCancleDTO();
/*  63 */         dto.setAab033(jObj.getString("aab033"));
/*  64 */         dto.setEad001(Long.valueOf(jObj.getLong("ead001")));
/*  65 */         dto.setAae140(jObj.getString("aae140"));
/*  66 */         dto.setAaz001(orgdto.getAaz001());
/*  67 */         dto.setAae020(orgdto.getAae020());
/*  68 */         dto.setAae022(orgdto.getAae022());
/*  69 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  72 */     orgdto.setAaz002(aaz002);
/*  73 */     bs.setOrgFundlist(list);
/*  74 */     bs.setOrgFundCancleDTO(orgdto);
/*  75 */     bs.save();
/*  76 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 109 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 110 */     } catch (Exception e) {
/* 111 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\orgfundcancle\OrgFundCancleVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
