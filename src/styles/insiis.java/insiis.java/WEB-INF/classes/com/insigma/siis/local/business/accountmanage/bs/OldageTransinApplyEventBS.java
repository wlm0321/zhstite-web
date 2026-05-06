/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic50;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic54;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac28;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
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
/*     */ public class OldageTransinApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OldageTransinApplyDTO oldageTransinApplyDTO;
/*     */   private Ic03 ic03;
/*     */   private Long aaz308;
/*     */   
/*     */   public OldageTransinApplyEventBS() {}
/*     */   
/*     */   public OldageTransinApplyEventBS(Long aaz308) {
/*  51 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/*  62 */     query.setLong("aaz308", aaz308.longValue());
/*  63 */     List<Ic03> ic03Lst = query.list();
/*  64 */     if (ic03Lst.size() > 0) {
/*  65 */       this.ic03 = ic03Lst.get(0);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Long opym = (new SysCal()).getOpym();
/*     */ 
/*     */     
/*     */     try {
/*  86 */       Connection conn = HBUtil.getHBSession().connection();
/*  87 */       CallableStatement callableStatement = conn
/*  88 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/*  89 */       callableStatement.setLong(1, this.ic03.getAaz159().longValue());
/*  90 */       callableStatement.setLong(2, opym.longValue());
/*  91 */       callableStatement.setString(3, "4");
/*  92 */       callableStatement.registerOutParameter(4, 4);
/*  93 */       callableStatement.registerOutParameter(5, 12);
/*  94 */       callableStatement.execute();
/*  95 */       Integer retcode = Integer.valueOf(callableStatement.getInt(4));
/*  96 */       if (retcode.intValue() < 0) {
/*  97 */         throw new AppException(callableStatement.getString(5));
/*     */       }
/*  99 */       conn.commit();
/* 100 */     } catch (Exception e) {
/* 101 */       if (e instanceof AppException) {
/* 102 */         throw (AppException)e;
/*     */       }
/* 104 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */ 
/*     */     
/* 108 */     CallableStatement proc = null;
/*     */     try {
/* 110 */       proc = sess.connection().prepareCall("{ call sbp_account.p_oldtransferaccount(?,?,?,?) }");
/* 111 */       proc.setLong(1, this.aaz308.longValue());
/* 112 */       proc.setLong(2, opym.longValue());
/* 113 */       proc.registerOutParameter(3, 4);
/* 114 */       proc.registerOutParameter(4, 12);
/* 115 */       proc.execute();
/* 116 */       int ret = proc.getInt(3);
/* 117 */       String msg = proc.getString(4);
/* 118 */       if (ret == -1)
/* 119 */         throw new AppException(msg); 
/* 120 */     } catch (Exception e) {
/* 121 */       throw new AppException("", e);
/*     */     } finally {
/*     */       try {
/* 124 */         proc.close();
/*     */       }
/* 126 */       catch (SQLException e) {
/* 127 */         throw new AppException("", e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 132 */     Query query = sess.createQuery("from Ic50 i where i.aac001=:aac001");
/* 133 */     query.setLong("aac001", this.ic03.getAac001().longValue());
/* 134 */     List<Ic50> ic50Lst = query.list();
/* 135 */     Ic50 ic50 = null;
/* 136 */     if (ic50Lst.size() > 0) {
/* 137 */       ic50 = ic50Lst.get(0);
/* 138 */       ic50.setAac001(this.ic03.getAac001());
/* 139 */       ic50.setAae100("1");
/* 140 */       ic50.setAae237(DateUtil.sysDateToNum());
/* 141 */       ic50.setAae238(Double.valueOf(0.0D));
/* 142 */       ic50.setAae240(this.ic03.getAic102());
/* 143 */       ic50.setEac047(Long.valueOf(this.ic03.getAae201().longValue() + this.ic03.getAic079().longValue() + ic50.getEac047().longValue()));
/* 144 */       sess.update(ic50);
/*     */     } 
/*     */     
/* 147 */     UnitsPublicBS upbs = new UnitsPublicBS();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 417 */     HBSession sess = HBUtil.getHBSession();
/* 418 */     SysCal syscal = new SysCal();
/* 419 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 420 */     eventDto.setAaz002(this.oldageTransinApplyDTO.getAaz002());
/* 421 */     eventDto.setAaz309("AC28");
/*     */ 
/*     */     
/*     */     try {
/* 425 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 426 */     } catch (Exception e) {
/* 427 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 429 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/* 430 */     Ac28 ac28 = new Ac28();
/* 431 */     Ic03 ic03 = new Ic03();
/* 432 */     CopyIgnoreProperty.copy(this.oldageTransinApplyDTO, ac28);
/* 433 */     if (ac28.getAae160() == null || ac28.getAae160().equalsIgnoreCase("")) {
/* 434 */       ac28.setAae160("31");
/*     */     }
/* 436 */     ac28.setAaz308(aaz308);
/* 437 */     ac28.setAae035(DateUtil.sysDateToNum());
/* 438 */     sess.save(ac28);
/*     */     
/* 440 */     CopyIgnoreProperty.copy(this.oldageTransinApplyDTO, ic03);
/* 441 */     if (this.oldageTransinApplyDTO.getEad137() == null || this.oldageTransinApplyDTO.getEad137().equals("")) {
/* 442 */       ic03.setEad137(Long.valueOf(-1L));
/*     */     }
/* 444 */     ic03.setAaz259(aaz259);
/* 445 */     ic03.setAaz308(aaz308);
/*     */     
/* 447 */     ic03.setAae153(Double.valueOf(this.oldageTransinApplyDTO.getLastyearmoney().doubleValue() - this.oldageTransinApplyDTO.getLastyearpersonmoney().doubleValue() + this.oldageTransinApplyDTO.getThisyearmoney().doubleValue() - this.oldageTransinApplyDTO.getThisyearpersonmoney().doubleValue()));
/*     */     
/* 449 */     ic03.setAae254(Double.valueOf(this.oldageTransinApplyDTO.getLastyearpersonmoney().doubleValue() + this.oldageTransinApplyDTO.getThisyearpersonmoney().doubleValue()));
/*     */     
/* 451 */     ic03.setAae256(Double.valueOf(this.oldageTransinApplyDTO.getLastyearaccrual().doubleValue() - this.oldageTransinApplyDTO.getLastyearpersonaccrual().doubleValue()));
/*     */     
/* 453 */     ic03.setAae257(this.oldageTransinApplyDTO.getLastyearpersonaccrual());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 458 */     Double aic100 = Double.valueOf(this.oldageTransinApplyDTO.getLateryearmoney().doubleValue() - this.oldageTransinApplyDTO.getLateryearpersonmoney().doubleValue());
/* 459 */     ic03.setAic100(aic100);
/* 460 */     ic03.setAic099(this.oldageTransinApplyDTO.getLateryearpersonmoney());
/* 461 */     ic03.setAic102(this.oldageTransinApplyDTO.getLateryearmoney());
/* 462 */     ic03.setAic079(Long.valueOf(this.oldageTransinApplyDTO.getAic079()));
/* 463 */     ic03.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 464 */     ic03.setAae036(HBUtil.getSysdate());
/* 465 */     ic03.setEad001(Long.valueOf(0L));
/* 466 */     ic03.setAic334(this.oldageTransinApplyDTO.getAic334());
/* 467 */     if (this.oldageTransinApplyDTO.getChecked().equalsIgnoreCase("0")) {
/* 468 */       ic03.setEac165("0");
/* 469 */     } else if (this.oldageTransinApplyDTO.getChecked().equalsIgnoreCase("1")) {
/* 470 */       ic03.setEac165("1");
/*     */     } 
/* 472 */     ic03.setAae261(this.oldageTransinApplyDTO.getAae261());
/* 473 */     ic03.setAae080(Long.valueOf(this.oldageTransinApplyDTO.getAae080()));
/* 474 */     sess.save(ic03);
/* 475 */     sess.flush();
/* 476 */     JSONArray jList = JSONArray.fromObject(this.oldageTransinApplyDTO.getAccountinData());
/* 477 */     for (int i = 0; i < jList.size(); i++) {
/* 478 */       JSONObject jObj = jList.getJSONObject(i);
/* 479 */       Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/* 480 */       Ic54 ic54 = new Ic54();
/* 481 */       ic54.setEaz097(eaz097);
/* 482 */       ic54.setAae180(Double.valueOf(jObj.getDouble("aae180")));
/* 483 */       ic54.setAaz308(aaz308);
/*     */       
/* 485 */       ic54.setAae041(Long.valueOf(jObj.getLong("aae041")));
/* 486 */       ic54.setAae042(Long.valueOf(jObj.getLong("aae042")));
/* 487 */       ic54.setEae026(Double.valueOf(0.0D));
/* 488 */       ic54.setEic004(Double.valueOf(0.0D));
/* 489 */       ic54.setAae079(Long.valueOf(jObj.getLong("aae079")));
/* 490 */       ic54.setAaa027(jObj.getString("aaa027"));
/* 491 */       ic54.setEac003(Long.valueOf((DateUtil.monthsBetween_L(ic54.getAae042(), ic54.getAae041()) + 1)));
/* 492 */       ic54.setAaa042(Double.valueOf(jObj.getDouble("aaa042")));
/* 493 */       ic54.setAaa043(Double.valueOf(jObj.getDouble("aaa043")));
/* 494 */       ic54.setAaa041(Double.valueOf(jObj.getDouble("aaa041")));
/* 495 */       ic54.setEac021(Double.valueOf(jObj.getDouble("eac021")));
/* 496 */       ic54.setEac022(Double.valueOf(jObj.getDouble("eac022")));
/* 497 */       ic54.setEac023(Double.valueOf(jObj.getDouble("eac023")));
/* 498 */       ic54.setEac024(Double.valueOf(jObj.getDouble("eac024")));
/* 499 */       ic54.setEac027(Double.valueOf(jObj.getDouble("eac027")));
/* 500 */       ic54.setEac028(Double.valueOf(jObj.getDouble("eac028")));
/* 501 */       ic54.setAae001(Long.valueOf(jObj.getLong("aae001")));
/* 502 */       sess.save(ic54);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 508 */       Connection conn = HBUtil.getHBSession().connection();
/* 509 */       CallableStatement proc = conn
/* 510 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 511 */       proc.setLong(1, ic03.getAaz159().longValue());
/* 512 */       proc.setLong(2, syscal.getOpym().longValue());
/* 513 */       proc.setString(3, "4");
/* 514 */       proc.registerOutParameter(4, 4);
/* 515 */       proc.registerOutParameter(5, 12);
/* 516 */       proc.execute();
/* 517 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 518 */       if (retcode.intValue() < 0) {
/* 519 */         throw new AppException(proc.getString(5));
/*     */       }
/* 521 */       conn.commit();
/* 522 */     } catch (Exception e) {
/* 523 */       if (e instanceof AppException) {
/* 524 */         throw (AppException)e;
/*     */       }
/* 526 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */ 
/*     */     
/* 530 */     return null;
/*     */   }
/*     */   public OldageTransinApplyDTO getOldageTransinApplyDTO() {
/* 533 */     return this.oldageTransinApplyDTO;
/*     */   }
/*     */   
/*     */   public void setOldageTransinApplyDTO(OldageTransinApplyDTO oldageTransinApplyDTO) {
/* 537 */     this.oldageTransinApplyDTO = oldageTransinApplyDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBusLogName(Long aaz002) throws AppException {
/* 547 */     HBSession sess = HBUtil.getHBSession();
/* 548 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/* 549 */     return ae02.getAaa121();
/*     */   }
/*     */   
/*     */   public Ic03 getIc03() {
/* 553 */     return this.ic03;
/*     */   }
/*     */   
/*     */   public void setIc03(Ic03 ic03) {
/* 557 */     this.ic03 = ic03;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldageTransinApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
