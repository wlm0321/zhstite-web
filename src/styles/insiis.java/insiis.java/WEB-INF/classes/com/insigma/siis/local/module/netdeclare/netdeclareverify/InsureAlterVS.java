/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netdeclareverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareBS;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class InsureAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(ArchiveregDTO archiveregDto, String aaa121) throws AppException {
/*  64 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  65 */     logDto.setAaa121(aaa121);
/*  66 */     Long aaz002 = null;
/*     */     
/*     */     try {
/*  69 */       aaz002 = BusinessLogBS.initializeBusLog(aaa121, "1");
/*  70 */     } catch (Exception e) {
/*  71 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  74 */     PersonInsuAlterEventBS personAlterBs = new PersonInsuAlterEventBS();
/*  75 */     PersonInsuRegEventBS insuBs = new PersonInsuRegEventBS();
/*  76 */     PersonCollectionRelationEventBS collectionBs = new PersonCollectionRelationEventBS();
/*  77 */     PersonPublicBS personBs = new PersonPublicBS();
/*  78 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*  79 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/*  80 */     int checkflag = 0;
/*     */     
/*  82 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/*  83 */     List<ArchiveregDTO> insureLst = bs.getPersonnelInsuranceInfo(
/*  84 */         Long.valueOf(archiveregDto.getAac001()));
/*     */     
/*  86 */     for (int j = 0; j < jList.size(); j++) {
/*  87 */       JSONObject jObj = jList.getJSONObject(j);
/*  88 */       boolean checked = jObj.getBoolean("check");
/*  89 */       String aaz157 = null;
/*  90 */       if (jObj.containsKey("aaz157")) {
/*  91 */         aaz157 = jObj.getString("aaz157");
/*     */       }
/*     */       
/*  94 */       if (!checked && aaz157 != null && !aaz157.equalsIgnoreCase("")) {
/*  95 */         checkflag++;
/*     */       }
/*     */     } 
/*  98 */     if (checkflag >= insureLst.size()) {
/*  99 */       throw new AppException("鍗曚綅鍙樻洿涓氬姟鏃犳硶鍋氫汉鍛樺噺灏戜笟鍔?涓嶈兘鍕炬帀璇ヤ汉鍛橀櫓绉嶇殑鎵€鏈夊鎵樺叧绯?);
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
/* 243 */     audit(aaz002);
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
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 260 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 309 */       NetDeclareBS bs = new NetDeclareBS();
/* 310 */       HBSession sess = HBUtil.getHBSession();
/* 311 */       Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC05' and rownum=1)");
/* 312 */       query_ac05.setLong("aaz002", aaz002.longValue());
/* 313 */       Ac05 ac05 = (Ac05)query_ac05.uniqueResult();
/*     */ 
/*     */ 
/*     */       
/* 317 */       Query query_ac21 = sess.createQuery("from Ac21 a where a.aaz308 =(select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC21' and rownum=1)");
/* 318 */       query_ac21.setLong("aaz002", aaz002.longValue());
/* 319 */       Ac21 ac21 = (Ac21)query_ac21.uniqueResult();
/* 320 */       if (ac21 != null && ac21.getAac001() != null) {
/* 321 */         bs.operationAudit(aaz002, ac21.getAac001().toString(), null);
/*     */       }
/* 323 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 324 */     } catch (Exception e) {
/* 325 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netdeclareverify\InsureAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
