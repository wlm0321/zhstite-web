/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsureInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.InsureRulesDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.ArrayList;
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
/*     */ public class OrgPayPauseRestoreBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<InsureDTO> getOrgInsureInfo(Long aaz001, String aab051) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, aaz001);
/*  39 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  40 */     List<Ab02> list_ab02 = (new OrgInfoPublicBS()).getOrgInsureInfo(aaz001, aab051);
/*  41 */     List<InsureRulesDTO> list_ea33 = bs.getEa33Info(ab01.getEab014(), ab01.getAab019(), ab01.getEab031(), ab01.getAab022());
/*  42 */     List<InsureDTO> list = null;
/*  43 */     if (list_ab02 != null && list_ab02.size() > 0) {
/*  44 */       list = new ArrayList<InsureDTO>();
/*  45 */       for (int i = 0; i < list_ab02.size(); i++) {
/*  46 */         Ab02 ab02 = list_ab02.get(i);
/*  47 */         for (int j = 0; j < list_ea33.size(); j++) {
/*  48 */           InsureRulesDTO dto = list_ea33.get(j);
/*  49 */           if (ab02.getAae140().equalsIgnoreCase(dto.getAae140()) && 
/*  50 */             ab02.getAaz289().toString().equalsIgnoreCase(dto.getAaz289().toString())) {
/*  51 */             InsureDTO insdto = new InsureDTO();
/*  52 */             CopyEventBeanExtends.copy(ab02, insdto);
/*  53 */             insdto.setEaz138(dto.getEaz138());
/*  54 */             list.add(insdto);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*  59 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OrgInsureInfoDTO dto, String s) throws AppException {
/*  69 */     OrgInsureChangeEventBS orginsbs = new OrgInsureChangeEventBS();
/*  70 */     OrgArchiveregEventBS oaebs = new OrgArchiveregEventBS();
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  73 */     JSONArray jList = JSONArray.fromObject(dto.getAb02Data());
/*  74 */     Query query = sess.createQuery(
/*  75 */         "from Ab02 a where a.aaz001='" + dto.getAaz001() + 
/*  76 */         "' and a.aab051 in (1,2)");
/*  77 */     if (query.list().size() <= 0)
/*  78 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?); 
/*  79 */     List<Ab02> list_ab02 = query.list();
/*     */     
/*  81 */     List<InsureDTO> list_new = new ArrayList<InsureDTO>();
/*  82 */     for (int i = 0; i < jList.size(); i++) {
/*  83 */       JSONObject jObj = jList.getJSONObject(i);
/*  84 */       boolean checked = jObj.getBoolean("check");
/*  85 */       if (checked) {
/*     */         
/*  87 */         InsureDTO insdto = new InsureDTO();
/*  88 */         insdto = oaebs.copyInsure(jObj);
/*  89 */         if (!s.equalsIgnoreCase(insdto.getAab051())) {
/*     */           
/*  91 */           insdto.setAab051(s);
/*  92 */           list_new.add(insdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*  96 */     if (list_new.size() > 0) {
/*  97 */       orginsbs.saveChangedInsure(list_new, list_ab02, dto.getAaz002());
/*     */     } else {
/*  99 */       throw new AppException("娌℃湁闄╃鍙戠敓鍙樺寲");
/* 100 */     }  String aac031_s = null;
/* 101 */     if (s.equalsIgnoreCase("1")) {
/* 102 */       aac031_s = "'2'";
/*     */     } else {
/* 104 */       aac031_s = "'1'";
/* 105 */     }  if (list_new.size() > 0)
/* 106 */       (new OrgInsureChangeEventBS()).saveChangePersonInsure(list_new, dto.getAaz002(), "2", s, aac031_s); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgPayPauseRestoreBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
