/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae50;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class OrganizationBatchInsureRegBS
/*     */   extends BSSupport
/*     */ {
/*     */   public SaveOrgInsDTO getOrgInfoByAab030(String aab030) throws AppException {
/*  44 */     SaveOrgInsDTO dto = new SaveOrgInsDTO();
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     Query ab01Query = sess.createQuery("from Ab01 a where a.aab030=:aab030");
/*  47 */     ab01Query.setString("aab030", aab030);
/*  48 */     List<Ab01> ab01list = ab01Query.list();
/*  49 */     if (ab01list.size() <= 0) {
/*  50 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/*  52 */     Ab01 ab01 = ab01list.get(0);
/*  53 */     Ae10 ae10 = (Ae10)sess.get(Ae10.class, ab01.getAaz001());
/*  54 */     if (ab01 != null)
/*  55 */       CopyEventBeanExtends.copy(ab01, dto); 
/*  56 */     if (ae10 != null) {
/*  57 */       CopyEventBeanExtends.copy(ae10, dto);
/*     */     }
/*  59 */     Ab02 ab02 = (Ab02)sess.get(Ab02.class, ab01.getAaz001());
/*  60 */     if (ab02 != null)
/*     */     {
/*  62 */       if (ab02.getAab050() != null)
/*  63 */         dto.setAab050(ab02.getAab050()); 
/*     */     }
/*  65 */     return dto;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void operationAudit(Long aaz002, String aac001, String aaz001, String functionId) throws AppException {
/* 283 */     HBSession sess = HBUtil.getHBSession();
/* 284 */     Operationaudit audit = new Operationaudit();
/* 285 */     Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 286 */     audit.setOpseno(opseno);
/* 287 */     audit.setSeno(aaz002);
/* 288 */     audit.setAuflag("1");
/* 289 */     sess.save(audit);
/* 290 */     SbdsUserlog log = new SbdsUserlog();
/* 291 */     log.setOpseno(opseno);
/* 292 */     log.setAac001(aac001);
/* 293 */     log.setAab001(aaz001);
/* 294 */     log.setFunctionid(functionId);
/* 295 */     log.setAae002(Integer.valueOf(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6))));
/* 296 */     log.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 297 */     log.setAae036(HBUtil.getSysdate());
/* 298 */     log.setEae024("0");
/* 299 */     sess.save(log);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void operationOrgArchiveRegisterCard(OrgArchiveRegisterCardDTO orgArchiveRegisterCardDTO, HBSession sess) throws AppException {
/* 308 */     Ab58 ab58 = new Ab58();
/* 309 */     if (orgArchiveRegisterCardDTO != null) {
/* 310 */       CopyIgnoreProperty.copy(orgArchiveRegisterCardDTO, ab58);
/* 311 */       ab58.setAab452("1");
/* 312 */       ab58.setAab036(DateUtil.sysDateToNum());
/* 313 */       sess.save(ab58);
/* 314 */       sess.flush();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void operationOrgArchiveInsure(InsureDTO dto, HBSession sess) throws AppException {
/* 324 */     Long aaz040 = Long.valueOf(HBUtil.getSequence("SQ_AAZ040"));
/* 325 */     Ab02 ab02 = new Ab02();
/* 326 */     CopyIgnoreProperty.copy(dto, ab02);
/* 327 */     ab02.setAab051("1");
/*     */     
/* 329 */     ab02.setAaz040(aaz040);
/*     */     
/* 331 */     sess.save(ab02);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void operationOrgArchiveregEvent(SaveOrgInsDTO orgInsdto, HBSession sess) throws AppException {
/* 342 */     JSONArray jList = JSONArray.fromObject(orgInsdto.getAe52Data());
/* 343 */     for (int i = 0; i < jList.size(); i++) {
/* 344 */       JSONObject jObj = jList.getJSONObject(i);
/* 345 */       Ae52 ae52 = new Ae52();
/* 346 */       Long aaz311 = Long.valueOf(HBUtil.getSequence("SQ_AAZ311"));
/* 347 */       ae52.setAaa082(jObj.getString("aaa082"));
/* 348 */       ae52.setAae008(jObj.getString("aae008"));
/* 349 */       ae52.setAae009(jObj.getString("aae009"));
/* 350 */       ae52.setAae010(jObj.getString("aae010"));
/* 351 */       ae52.setAaz001(Long.valueOf(orgInsdto.getAaz001().longValue()));
/* 352 */       ae52.setAaz311(aaz311);
/* 353 */       sess.save(ae52);
/*     */     } 
/*     */     
/* 356 */     Ab01 ab01 = new Ab01();
/* 357 */     CopyIgnoreProperty.copy(orgInsdto, ab01);
/* 358 */     ab01.setAab022(ab01.getAab022().trim());
/* 359 */     sess.save(ab01);
/* 360 */     Ae10 ae10 = new Ae10();
/* 361 */     CopyIgnoreProperty.copy(orgInsdto, ae10);
/* 362 */     sess.save(ae10);
/*     */ 
/*     */     
/* 365 */     Ab03 ab03 = new Ab03();
/* 366 */     Long eab017 = Long.valueOf(HBUtil.getSequence("SQ_EAB017"));
/* 367 */     ab03.setEab017(eab017);
/* 368 */     ab03.setAaz312("EAB009");
/* 369 */     ab03.setAaz313(orgInsdto.getEab009());
/* 370 */     ab03.setAaz001(Long.valueOf(orgInsdto.getAaz001().longValue()));
/* 371 */     sess.save(ab03);
/*     */     
/* 373 */     Ae50 ae50_faren = new Ae50();
/* 374 */     Long aaz310 = Long.valueOf(HBUtil.getSequence("SQ_AAZ310"));
/* 375 */     ae50_faren.setAae005(orgInsdto.getAae005());
/* 376 */     ae50_faren.setAaz001(Long.valueOf(orgInsdto.getAaz001().longValue()));
/* 377 */     ae50_faren.setAaz310(aaz310);
/* 378 */     ae50_faren.setEaz071("2");
/* 379 */     sess.save(ae50_faren);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 388 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrganizationBatchInsureRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
