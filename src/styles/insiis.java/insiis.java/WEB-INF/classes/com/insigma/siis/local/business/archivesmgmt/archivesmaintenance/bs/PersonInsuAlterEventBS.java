/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonInsuAlterEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private ArchiveregDTO archiveregDto;
/*     */   private InsureDTO insureDto;
/*     */   private List<Ac05> ac05Lst;
/*     */   private List<Ac24> ac24Lst;
/*     */   private String flag;
/*     */   
/*     */   public void audit() throws AppException {}
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 271 */     Query query = HBUtil.getHBSession().createQuery(
/* 272 */         "from Ac05 a where a.aaz308=:aaz308");
/* 273 */     query.setLong("aaz308", aaz308.longValue());
/* 274 */     this.ac05Lst = query.list();
/*     */     
/* 276 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/* 277 */         "from Ac24 a where a.aaz308=:aaz308");
/* 278 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 279 */     this.ac24Lst = query_ac24.list();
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
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 299 */     HBSession sess = HBUtil.getHBSession();
/* 300 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/* 302 */     eventDto.setAaz309("AC05");
/*     */ 
/*     */     
/* 305 */     Long aaz159 = null;
/*     */     try {
/* 307 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 308 */     } catch (Exception e) {
/* 309 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 311 */     if (getFlag().equalsIgnoreCase("A20007")) {
/* 312 */       Query ac20Querys = sess
/* 313 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 314 */       ac20Querys.setLong("aaz157", 
/* 315 */           Long.valueOf(this.archiveregDto.getAaz157()).longValue());
/* 316 */       List<Ac20> ac20List = ac20Querys.list();
/*     */       
/* 318 */       if (ac20List.size() > 0) {
/* 319 */         aaz159 = ((Ac20)ac20List.get(0)).getAaz159();
/*     */       }
/*     */       
/* 322 */       Ac05 ac05 = new Ac05();
/* 323 */       ac05.setAaz308(aaz308);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 336 */       sess.save(ac05);
/*     */     } 
/* 338 */     if (getFlag().equalsIgnoreCase("A20004")) {
/*     */       List<Ac24> eventLst;
/* 340 */       Query ac20Querys = sess
/* 341 */         .createQuery("from Ac20 a where a.aaz157=:aaz157");
/* 342 */       ac20Querys.setLong("aaz157", 
/* 343 */           Long.valueOf(this.archiveregDto.getAaz157()).longValue());
/* 344 */       List<Ac20> ac20List = ac20Querys.list();
/*     */       
/* 346 */       Ac20 ac20_old = new Ac20();
/* 347 */       if (ac20List.size() > 0) {
/* 348 */         ac20_old = ac20List.get(0);
/* 349 */         aaz159 = ac20_old.getAaz159();
/*     */       } 
/*     */       
/* 352 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aaz159=" + aaz159);
/* 353 */       Ac02 ac02_old = (Ac02)query_ac02.uniqueResult();
/* 354 */       Ac05 ac05 = new Ac05();
/* 355 */       ac05.setAaz308(aaz308);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 361 */       ac05.setAae160(this.archiveregDto.getAae160());
/* 362 */       ac05.setAaz157(Long.valueOf(this.archiveregDto.getAaz157()));
/*     */       
/* 364 */       ac05.setAaz159(aaz159);
/*     */ 
/*     */       
/*     */       try {
/* 368 */         eventLst = CopyEventBean.basicCopyToEventForUpdate_Ac24(ac20_old, 
/* 369 */             this.insureDto, aaz308, "AC20");
/* 370 */       } catch (Exception e) {
/* 371 */         throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿?", e);
/*     */       } 
/* 373 */       for (int i = 0; i < eventLst.size(); i++) {
/* 374 */         Ac24 ac24 = eventLst.get(i);
/* 375 */         sess.save(ac24);
/*     */       } 
/* 377 */       sess.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 395 */       sess.save(ac05);
/*     */     } 
/* 397 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchInsureTerminateExtends(Long aaz002, String functionid) throws AppException {
/* 408 */     HBSession sess = HBUtil.getHBSession();
/* 409 */     Query query = sess.createQuery("from Ac05 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=:aaz002 and b.aaz309='AC05')");
/* 410 */     query.setLong("aaz002", aaz002.longValue());
/* 411 */     List<Ac05> ac05Lst = query.list();
/* 412 */     if (ac05Lst.size() > 0) {
/* 413 */       Ac05 ac05 = ac05Lst.get(0);
/* 414 */       if (ac05.getAac050().equalsIgnoreCase("22")) {
/* 415 */         Ac20 ac20 = (Ac20)sess.load(Ac20.class, ac05.getAaz157());
/* 416 */         OrgInfoPublicBS orgInfoPublicBS = new OrgInfoPublicBS();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 423 */     for (int i = 0; i < ac05Lst.size(); ) {
/* 424 */       Ac05 ac05 = ac05Lst.get(i);
/*     */       
/* 426 */       if (ac05.getAac050().equalsIgnoreCase("21") || ac05.getAac050().equalsIgnoreCase("23") || 
/* 427 */         ac05.getAac050().equalsIgnoreCase("24")) {
/* 428 */         FundCollectAlterBS fundAlterBs = new FundCollectAlterBS();
/* 429 */         fundAlterBs.deleteFundInfoWhenTerminate(ac05.getAaz159(), ac05.getAaz157(), ac05.getAae035());
/*     */         
/*     */         i++;
/*     */       } 
/*     */       break;
/*     */     } 
/* 435 */     String sql = "select distinct a.aac001 from Ac05 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=" + aaz002 + " and b.aaz309='AC05')";
/* 436 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 437 */     for (int j = 0; j < hmLst.size(); j++) {
/* 438 */       HashMap hp = hmLst.get(j);
/* 439 */       String aac001 = hp.get("aac001").toString();
/* 440 */       Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 441 */       SbdsUserlog log = new SbdsUserlog();
/* 442 */       log.setOpseno(opseno);
/* 443 */       log.setAac001(aac001);
/* 444 */       log.setFunctionid(functionid);
/* 445 */       log.setAae002(Integer.valueOf(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6))));
/* 446 */       log.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 447 */       log.setAae036(HBUtil.getSysdate());
/* 448 */       log.setEae024("0");
/* 449 */       log.setAae013(aaz002.toString());
/* 450 */       sess.save(log);
/*     */     } 
/*     */   }
/*     */   
/*     */   public ArchiveregDTO getArchiveregDto() {
/* 455 */     return this.archiveregDto;
/*     */   }
/*     */   
/*     */   public void setArchiveregDto(ArchiveregDTO archiveregDto) {
/* 459 */     this.archiveregDto = archiveregDto;
/*     */   }
/*     */   
/*     */   public InsureDTO getInsureDto() {
/* 463 */     return this.insureDto;
/*     */   }
/*     */   
/*     */   public void setInsureDto(InsureDTO insureDto) {
/* 467 */     this.insureDto = insureDto;
/*     */   }
/*     */   
/*     */   public String getFlag() {
/* 471 */     return this.flag;
/*     */   }
/*     */   
/*     */   public void setFlag(String flag) {
/* 475 */     this.flag = flag;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\PersonInsuAlterEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
