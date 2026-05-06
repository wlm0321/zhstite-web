/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretire;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AlertRetireDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.RetireInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.FourParameter;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.insigma.siis.local.util.ThreeParameter;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AlertRetireVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String lastAcount(Long aac001) {
/*  43 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  44 */     return bs.lastAcount(aac001);
/*     */   }
/*     */   public String checkTradeRepead(Long aac001) {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     List<Object> li = sess.createSQLQuery("select * from Ac60 where aae116='0' and eae003 in('12','14','92') and aac001=" + aac001).list();
/*  49 */     if (li.size() > 0) {
/*  50 */       return "璇ヤ汉鍛樺瓨鍦ㄥ煄涔″眳淇濆緟閬囥€佸啘鏉戝吇鑰佷繚闄╁緟閬囧拰绀句細鏁戝姪寰呴亣涓嶅彲涓庢寰呴亣閲嶅";
/*     */     }
/*  52 */     List<Ac02> li2 = sess.createQuery(" from Ac02 where aae140='13' and aac008='1' and aac001=" + aac001).list();
/*  53 */     if (li2.size() > 0) {
/*  54 */       List<Object> li3 = sess.createSQLQuery("select * from Ac60 where aae116='0' and eae003 in('90','91','93') and aac001=" + aac001).list();
/*  55 */       if (li3.size() > 0) {
/*  56 */         return "璇ヤ汉鍛樺瓨鍦ㄥ伐浼ら仐灞炲緟閬囥€佷紒涓氫緵鍏婚仐灞炲拰浜嬩笟渚涘吇閬楀睘寰呴亣";
/*     */       }
/*     */     } 
/*  59 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(Long aac001) throws AppException {
/*  68 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  69 */     return bs.getUnitsInsureInfoAlert(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RetireInfoDTO> findPersonInsureInfo(Long aac001, Long aaz001, Long time) throws AppException {
/*  78 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  79 */     return bs.getInsureInfo(aac001, aaz001, time);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FourParameter<Long, Long, Long, String> checkYear(Long aaz159, String aac008, String aae140, Long time) throws AppException {
/*  90 */     PersonnelCollectBS bs = new PersonnelCollectBS();
/*  91 */     FourParameter<Long, Long, Long, String> dto = bs.getPersonPaymentMonthTong(aaz159, aac008, aae140);
/*  92 */     int sum1 = (new UnitsPublicBS()).getsumTimes(aaz159, time);
/*  93 */     Long sum = Long.valueOf(((Long)dto.getValue()).longValue() + Long.valueOf(sum1).longValue());
/*  94 */     dto.setValue(sum);
/*  95 */     return dto;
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
/*     */   public AlertRetireDTO getAgeLimit(Long aac001, String aac004, Long aic162) throws NumberFormatException, AppException, SQLException {
/* 108 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/* 109 */     Long ym = (new SysCal()).getOpym();
/*     */     
/* 111 */     if (aic162 != null && !aic162.equals(Long.valueOf(0L))) {
/* 112 */       ym = aic162;
/*     */     }
/* 114 */     Double localavg = null;
/* 115 */     if (aac004.equals("1"))
/*     */     {
/*     */       
/* 118 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2001", ym));
/*     */     }
/* 120 */     if (aac004.equals("2"))
/*     */     {
/* 122 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2002", ym));
/*     */     }
/* 124 */     Long l = Long.valueOf(Math.round(localavg.doubleValue()));
/* 125 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 126 */     Long ybnx = Long.valueOf(0L);
/* 127 */     Long ylnx15 = Long.valueOf(0L);
/* 128 */     Long ybnx15 = Long.valueOf(0L);
/* 129 */     Long djxn = Long.valueOf(0L);
/* 130 */     Long ylstnx = Long.valueOf(0L);
/* 131 */     Boolean flag = Boolean.valueOf(false);
/* 132 */     Boolean flag2 = bs.checkRetire(aac001, ym);
/*     */     
/* 134 */     Long ylnx = bs.getYlnx(aac001, ym);
/* 135 */     if (ylnx.longValue() != 0L) {
/* 136 */       ybnx = bs.getYbnx(aac001);
/* 137 */       flag = bs.check(aac001);
/* 138 */       ylnx15 = bs.getYlnx15(aac001);
/* 139 */       ybnx15 = bs.getYbnx15(aac001);
/* 140 */       djxn = bs.getmonth(ym);
/* 141 */       ylstnx = bs.getYlstnx(aac001);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 146 */     AlertRetireDTO dto = new AlertRetireDTO();
/*     */     
/* 148 */     dto.setYl15(ylnx15);
/*     */     
/* 150 */     if (flag2.booleanValue()) {
/* 151 */       ylnx = Long.valueOf(ylnx.longValue() + 1L);
/* 152 */       ybnx = Long.valueOf(ybnx.longValue() + 1L);
/* 153 */       dto.setYl(ybnx);
/* 154 */       dto.setYb(ybnx);
/*     */     } 
/*     */     
/* 157 */     Long mrdz = bs.mrdz(aac001, ym);
/* 158 */     if (mrdz.longValue() > 0L) {
/* 159 */       ybnx = Long.valueOf(ybnx.longValue() + 1L);
/* 160 */       dto.setYb(ybnx);
/*     */     } 
/*     */     
/* 163 */     if (ylstnx.longValue() > 0L) {
/* 164 */       ybnx = Long.valueOf(ybnx.longValue() + ylstnx.longValue());
/*     */     }
/*     */     
/* 167 */     if (l.longValue() - ybnx.longValue() > 0L) {
/*     */       
/* 169 */       dto.setBjyb(Long.valueOf(l.longValue() - ybnx.longValue()));
/* 170 */       dto.setBjyby(Long.valueOf((l.longValue() - ybnx.longValue()) / 12L));
/* 171 */       dto.setBjybm(Long.valueOf((l.longValue() - ybnx.longValue()) % 12L));
/*     */     }
/*     */     else {
/*     */       
/* 175 */       dto.setBjyb(Long.valueOf(0L));
/* 176 */       dto.setBjyby(Long.valueOf(0L));
/* 177 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */ 
/*     */     
/* 181 */     dto.setYl(ylnx);
/* 182 */     dto.setYb(ybnx);
/* 183 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 184 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/*     */     
/* 186 */     dto.setYly(Long.valueOf(ylnx.longValue() / 12L));
/* 187 */     dto.setYlm(Long.valueOf(ylnx.longValue() % 12L));
/*     */     
/* 189 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 190 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/* 191 */     dto.setYl15(Long.valueOf(ylnx.longValue() - ylnx15.longValue()));
/* 192 */     dto.setYly15(Long.valueOf((ylnx.longValue() - ylnx15.longValue()) / 12L));
/* 193 */     dto.setYlm15(Long.valueOf((ylnx.longValue() - ylnx15.longValue()) % 12L));
/*     */     
/* 195 */     dto.setYby15(Long.valueOf(ybnx15.longValue() / 12L));
/* 196 */     dto.setYbm15(Long.valueOf(ybnx15.longValue() % 12L));
/* 197 */     dto.setYlst(ylstnx);
/* 198 */     dto.setYlsty(Long.valueOf(ylstnx.longValue() / 12L));
/* 199 */     dto.setYlstm(Long.valueOf(ylstnx.longValue() % 12L));
/*     */ 
/*     */     
/* 202 */     Long YBDJ = Long.valueOf(djxn.longValue() - ybnx15.longValue());
/* 203 */     if (YBDJ.longValue() > 0L) {
/* 204 */       dto.setYby15dj(Long.valueOf(YBDJ.longValue() / 12L));
/* 205 */       dto.setYbm15dj(Long.valueOf(YBDJ.longValue() % 12L));
/*     */     } else {
/* 207 */       dto.setYby15dj(Long.valueOf(0L));
/* 208 */       dto.setYbm15dj(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 211 */     if (flag.booleanValue() || ylnx.longValue() == 0L) {
/*     */       
/* 213 */       dto.setBjyb(Long.valueOf(0L));
/* 214 */       dto.setBjyby(Long.valueOf(0L));
/* 215 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 218 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgeYlst(Long aac001, Long ylst, Long ylst_1, Long yl15) throws NumberFormatException, AppException, SQLException {
/* 226 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 227 */     dto.setYlst(ylst_1);
/* 228 */     Long ylnx = Long.valueOf(yl15.longValue() + ylst_1.longValue() - ylst.longValue());
/*     */     
/* 230 */     dto.setYly15(Long.valueOf(ylnx.longValue() / 12L));
/* 231 */     dto.setYlm15(Long.valueOf(ylnx.longValue() % 12L));
/* 232 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgeYbnx(Long aac001, Long yl15, Long yl15_1, Long yb) throws NumberFormatException, AppException, SQLException {
/* 238 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 239 */     dto.setYl15(yl15_1);
/* 240 */     Long ybnx = Long.valueOf(yb.longValue() + yl15_1.longValue() - yl15.longValue());
/* 241 */     dto.setYb(ybnx);
/* 242 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 243 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/* 244 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgebj(Long aac001, String aac004, Long aic162, Long ybnx) throws NumberFormatException, AppException, SQLException {
/* 251 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/* 252 */     Long ym = (new SysCal()).getOpym();
/* 253 */     if (aic162 != null && !aic162.equals(Long.valueOf(0L))) {
/* 254 */       ym = aic162;
/*     */     }
/* 256 */     Double localavg = null;
/* 257 */     if (aac004.equals("1"))
/*     */     {
/*     */       
/* 260 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2001", ym));
/*     */     }
/* 262 */     if (aac004.equals("2"))
/*     */     {
/* 264 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2002", ym));
/*     */     }
/* 266 */     Long l = Long.valueOf(Math.round(localavg.doubleValue()));
/* 267 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/*     */ 
/*     */     
/* 270 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 271 */     dto.setYb(ybnx);
/*     */ 
/*     */ 
/*     */     
/* 275 */     if (l.longValue() - ybnx.longValue() > 0L) {
/*     */       
/* 277 */       dto.setBjyb(Long.valueOf(l.longValue() - ybnx.longValue()));
/* 278 */       dto.setBjyby(Long.valueOf((l.longValue() - ybnx.longValue()) / 12L));
/* 279 */       dto.setBjybm(Long.valueOf((l.longValue() - ybnx.longValue()) % 12L));
/*     */     }
/*     */     else {
/*     */       
/* 283 */       dto.setBjyb(Long.valueOf(0L));
/* 284 */       dto.setBjyby(Long.valueOf(0L));
/* 285 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 288 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 289 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/*     */     
/* 291 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ThreeParameter<String, Double, Long>> checkac43(Long aac001, Long begintime, Long endtime, String aae140, Long aaz001) throws AppException {
/* 302 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 303 */     List<ThreeParameter<String, Double, Long>> list = new ArrayList<ThreeParameter<String, Double, Long>>();
/* 304 */     List<Ac43> ac43Lst1 = bs.checkac43(aac001, begintime, endtime, aae140, aaz001);
/* 305 */     if (ac43Lst1 != null && !ac43Lst1.isEmpty()) {
/* 306 */       ThreeParameter<String, Double, Long> dto = new ThreeParameter();
/* 307 */       Double money = Double.valueOf(0.0D);
/* 308 */       for (int i = 0; i < ac43Lst1.size(); i++) {
/* 309 */         money = Double.valueOf(money.doubleValue() + ((Ac43)ac43Lst1.get(i)).getAae022().doubleValue());
/*     */       }
/* 311 */       dto.setKey(aae140);
/* 312 */       dto.setValue(money);
/* 313 */       dto.setMsg(Long.valueOf(ac43Lst1.size()));
/* 314 */       list.add(dto);
/*     */     } else {
/* 316 */       ThreeParameter<String, Double, Long> dto = new ThreeParameter();
/* 317 */       dto.setKey(aae140);
/* 318 */       dto.setValue(Double.valueOf(0.0D));
/* 319 */       dto.setMsg(Long.valueOf(0L));
/* 320 */       list.add(dto);
/*     */     } 
/* 322 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean syqfcheck(Long aaz159, Long aae030) throws AppException {
/* 327 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 328 */     return bs.syqfcheck(aaz159, aae030);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkcxjb(Long aac001) throws AppException {
/* 339 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 340 */     return bs.checkcxjb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checdependant(Long aac001) throws AppException {
/* 349 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 350 */     return bs.checdependant(aac001);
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
/*     */   public boolean checkaccount(Long aac001) throws AppException {
/* 362 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 363 */     boolean falg = bs.checkaccount(aac001);
/* 364 */     if (!falg) {
/* 365 */       throw new AppException("璇ヤ汉鍛樿繕鏈繘琛岃处鍙风粦瀹氾紒");
/*     */     }
/* 367 */     return falg;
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
/*     */   public Long save(AlertRetireDTO savedto) throws AppException {
/* 381 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 382 */     logDto.setAaa121("A20083");
/* 383 */     Long aaz002 = null;
/*     */     try {
/* 385 */       aaz002 = BusinessLogBS.initializeBusLog("A20083", "1");
/* 386 */     } catch (Exception e) {
/* 387 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 389 */     savedto.setAaz002(aaz002);
/* 390 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 391 */     bs.save(savedto);
/*     */     
/* 393 */     if (savedto.getCheckyb().equals("1"))
/*     */     {
/* 395 */       bs.getInYb(savedto.getAac001());
/*     */     }
/* 397 */     AuditManager.addAudit(aaz002);
/* 398 */     Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 399 */     if (!sysfun.getAuflag().equals("1") && savedto.getAuflag().equals("1")) {
/* 400 */       AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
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
/* 430 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 445 */     HBSession session = HBUtil.getHBSession();
/* 446 */     AlertRetireEbentBS eventbs = new AlertRetireEbentBS();
/* 447 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 448 */     query.setLong("aaz002", aaz002.longValue());
/* 449 */     List<Aa50> listAa50 = query.list();
/* 450 */     if (listAa50.size() <= 0) {
/* 451 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 453 */     for (int i = 0; i < listAa50.size(); i++) {
/* 454 */       Aa50 aa50 = listAa50.get(i);
/* 455 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 456 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 458 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 459 */         eventbs.load1(aa50.getAaz308());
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
/* 481 */     eventbs.audit(aaz002);
/* 482 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/* 483 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public String checkDoubleDown(Long aac001) throws AppException {
/* 496 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 497 */     return bs.checkDoubleDown(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String judgeKc54(Long aac001) throws AppException {
/* 507 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 508 */     return bs.judgeKc54(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretire\AlertRetireVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
