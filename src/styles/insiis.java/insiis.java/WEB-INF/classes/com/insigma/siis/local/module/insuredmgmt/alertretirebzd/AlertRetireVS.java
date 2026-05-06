/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretirebzd;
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
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.insuredmgmt.alertretirebzd.AlertRetireEbentBS;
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
/*     */ public class AlertRetireVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String lastAcount(Long aac001) {
/*  37 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  38 */     return bs.lastAcount(aac001);
/*     */   }
/*     */   public String checkTradeRepead(Long aac001) {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     List<Object> li = sess.createSQLQuery("select * from Ac60 where aae116='0' and eae003 in('12','14','92') and aac001=" + aac001).list();
/*  43 */     if (li.size() > 0) {
/*  44 */       return "璇ヤ汉鍛樺瓨鍦ㄥ煄涔″眳淇濆緟閬囥€佸啘鏉戝吇鑰佷繚闄╁緟閬囧拰绀句細鏁戝姪寰呴亣涓嶅彲涓庢寰呴亣閲嶅";
/*     */     }
/*  46 */     List<Ac02> li2 = sess.createQuery(" from Ac02 where aae140='13' and aac008='1' and aac001=" + aac001).list();
/*  47 */     if (li2.size() > 0) {
/*  48 */       List<Object> li3 = sess.createSQLQuery("select * from Ac60 where aae116='0' and eae003 in('90','91','93') and aac001=" + aac001).list();
/*  49 */       if (li3.size() > 0) {
/*  50 */         return "璇ヤ汉鍛樺瓨鍦ㄥ伐浼ら仐灞炲緟閬囥€佷紒涓氫緵鍏婚仐灞炲拰浜嬩笟渚涘吇閬楀睘寰呴亣";
/*     */       }
/*     */     } 
/*  53 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(Long aac001) throws AppException {
/*  62 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  63 */     return bs.getUnitsInsureInfoAlert(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RetireInfoDTO> findPersonInsureInfo(Long aac001, Long aaz001, Long time) throws AppException {
/*  72 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  73 */     return bs.getInsureInfo(aac001, aaz001, time);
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
/*  84 */     PersonnelCollectBS bs = new PersonnelCollectBS();
/*  85 */     FourParameter<Long, Long, Long, String> dto = bs.getPersonPaymentMonthTong(aaz159, aac008, aae140);
/*  86 */     int sum1 = (new UnitsPublicBS()).getsumTimes(aaz159, time);
/*  87 */     Long sum = Long.valueOf(((Long)dto.getValue()).longValue() + Long.valueOf(sum1).longValue());
/*  88 */     dto.setValue(sum);
/*  89 */     return dto;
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
/* 102 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/* 103 */     Long ym = (new SysCal()).getOpym();
/* 104 */     if (aic162 != null && !aic162.equals(Long.valueOf(0L))) {
/* 105 */       ym = aic162;
/*     */     }
/* 107 */     Double localavg = null;
/* 108 */     if (aac004.equals("1"))
/*     */     {
/*     */       
/* 111 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2001", ym));
/*     */     }
/* 113 */     if (aac004.equals("2"))
/*     */     {
/* 115 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2002", ym));
/*     */     }
/* 117 */     Long l = Long.valueOf(Math.round(localavg.doubleValue()));
/* 118 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 119 */     Long ybnx = Long.valueOf(0L);
/* 120 */     Long ylnx15 = Long.valueOf(0L);
/* 121 */     Long ybnx15 = Long.valueOf(0L);
/* 122 */     Long djxn = Long.valueOf(0L);
/* 123 */     Long ylstnx = Long.valueOf(0L);
/* 124 */     Boolean flag = Boolean.valueOf(false);
/* 125 */     Boolean flag2 = bs.checkRetire(aac001, ym);
/*     */     
/* 127 */     Long ylnx = bs.getYlnx(aac001, ym);
/* 128 */     if (ylnx.longValue() != 0L) {
/* 129 */       ybnx = bs.getYbnx(aac001);
/* 130 */       flag = bs.check(aac001);
/* 131 */       ylnx15 = bs.getYlnx15(aac001);
/* 132 */       ybnx15 = bs.getYbnx15(aac001);
/* 133 */       djxn = bs.getmonth(ym);
/* 134 */       ylstnx = bs.getYlstnx(aac001);
/*     */     } 
/*     */ 
/*     */     
/* 138 */     AlertRetireDTO dto = new AlertRetireDTO();
/*     */     
/* 140 */     dto.setYl15(ylnx15);
/*     */     
/* 142 */     if (flag2.booleanValue()) {
/* 143 */       ylnx = Long.valueOf(ylnx.longValue() + 1L);
/* 144 */       ybnx = Long.valueOf(ybnx.longValue() + 1L);
/* 145 */       dto.setYl(ybnx);
/* 146 */       dto.setYb(ybnx);
/*     */     } 
/*     */     
/* 149 */     Long mrdz = bs.mrdz(aac001, ym);
/* 150 */     if (mrdz.longValue() > 0L) {
/* 151 */       ybnx = Long.valueOf(ybnx.longValue() + 1L);
/* 152 */       dto.setYb(ybnx);
/*     */     } 
/*     */     
/* 155 */     if (ylstnx.longValue() > 0L) {
/* 156 */       ybnx = Long.valueOf(ybnx.longValue() + ylstnx.longValue());
/*     */     }
/*     */     
/* 159 */     if (l.longValue() - ybnx.longValue() > 0L) {
/*     */       
/* 161 */       dto.setBjyb(Long.valueOf(l.longValue() - ybnx.longValue()));
/* 162 */       dto.setBjyby(Long.valueOf((l.longValue() - ybnx.longValue()) / 12L));
/* 163 */       dto.setBjybm(Long.valueOf((l.longValue() - ybnx.longValue()) % 12L));
/*     */     }
/*     */     else {
/*     */       
/* 167 */       dto.setBjyb(Long.valueOf(0L));
/* 168 */       dto.setBjyby(Long.valueOf(0L));
/* 169 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */ 
/*     */     
/* 173 */     dto.setYl(ylnx);
/* 174 */     dto.setYb(ybnx);
/* 175 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 176 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/*     */     
/* 178 */     dto.setYly(Long.valueOf(ylnx.longValue() / 12L));
/* 179 */     dto.setYlm(Long.valueOf(ylnx.longValue() % 12L));
/*     */     
/* 181 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 182 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/* 183 */     dto.setYl15(Long.valueOf(ylnx.longValue() - ylnx15.longValue()));
/* 184 */     dto.setYly15(Long.valueOf((ylnx.longValue() - ylnx15.longValue()) / 12L));
/* 185 */     dto.setYlm15(Long.valueOf((ylnx.longValue() - ylnx15.longValue()) % 12L));
/*     */     
/* 187 */     dto.setYby15(Long.valueOf(ybnx15.longValue() / 12L));
/* 188 */     dto.setYbm15(Long.valueOf(ybnx15.longValue() % 12L));
/* 189 */     dto.setYlst(ylstnx);
/* 190 */     dto.setYlsty(Long.valueOf(ylstnx.longValue() / 12L));
/* 191 */     dto.setYlstm(Long.valueOf(ylstnx.longValue() % 12L));
/*     */ 
/*     */     
/* 194 */     Long YBDJ = Long.valueOf(djxn.longValue() - ybnx15.longValue());
/* 195 */     if (YBDJ.longValue() > 0L) {
/* 196 */       dto.setYby15dj(Long.valueOf(YBDJ.longValue() / 12L));
/* 197 */       dto.setYbm15dj(Long.valueOf(YBDJ.longValue() % 12L));
/*     */     } else {
/* 199 */       dto.setYby15dj(Long.valueOf(0L));
/* 200 */       dto.setYbm15dj(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 203 */     if (flag.booleanValue() || ylnx.longValue() == 0L) {
/*     */       
/* 205 */       dto.setBjyb(Long.valueOf(0L));
/* 206 */       dto.setBjyby(Long.valueOf(0L));
/* 207 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 210 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgeYlst(Long aac001, Long ylst, Long ylst_1, Long yl15) throws NumberFormatException, AppException, SQLException {
/* 218 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 219 */     dto.setYlst(ylst_1);
/* 220 */     Long ylnx = Long.valueOf(yl15.longValue() + ylst_1.longValue() - ylst.longValue());
/*     */     
/* 222 */     dto.setYly15(Long.valueOf(ylnx.longValue() / 12L));
/* 223 */     dto.setYlm15(Long.valueOf(ylnx.longValue() % 12L));
/* 224 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgeYbnx(Long aac001, Long yl15, Long yl15_1, Long yb) throws NumberFormatException, AppException, SQLException {
/* 230 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 231 */     dto.setYl15(yl15_1);
/* 232 */     Long ybnx = Long.valueOf(yb.longValue() + yl15_1.longValue() - yl15.longValue());
/* 233 */     dto.setYb(ybnx);
/* 234 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 235 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/* 236 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlertRetireDTO getAgebj(Long aac001, String aac004, Long aic162, Long ybnx) throws NumberFormatException, AppException, SQLException {
/* 243 */     YearPolicyParaBS yearPolicyParaBS = new YearPolicyParaBS();
/* 244 */     Long ym = (new SysCal()).getOpym();
/* 245 */     if (aic162 != null && !aic162.equals(Long.valueOf(0L))) {
/* 246 */       ym = aic162;
/*     */     }
/* 248 */     Double localavg = null;
/* 249 */     if (aac004.equals("1"))
/*     */     {
/*     */       
/* 252 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2001", ym));
/*     */     }
/* 254 */     if (aac004.equals("2"))
/*     */     {
/* 256 */       localavg = Double.valueOf(yearPolicyParaBS.getYearPolicyPara("2002", ym));
/*     */     }
/* 258 */     Long l = Long.valueOf(Math.round(localavg.doubleValue()));
/* 259 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/*     */ 
/*     */     
/* 262 */     AlertRetireDTO dto = new AlertRetireDTO();
/* 263 */     dto.setYb(ybnx);
/*     */ 
/*     */ 
/*     */     
/* 267 */     if (l.longValue() - ybnx.longValue() > 0L) {
/*     */       
/* 269 */       dto.setBjyb(Long.valueOf(l.longValue() - ybnx.longValue()));
/* 270 */       dto.setBjyby(Long.valueOf((l.longValue() - ybnx.longValue()) / 12L));
/* 271 */       dto.setBjybm(Long.valueOf((l.longValue() - ybnx.longValue()) % 12L));
/*     */     }
/*     */     else {
/*     */       
/* 275 */       dto.setBjyb(Long.valueOf(0L));
/* 276 */       dto.setBjyby(Long.valueOf(0L));
/* 277 */       dto.setBjybm(Long.valueOf(0L));
/*     */     } 
/*     */     
/* 280 */     dto.setYby(Long.valueOf(ybnx.longValue() / 12L));
/* 281 */     dto.setYbm(Long.valueOf(ybnx.longValue() % 12L));
/*     */     
/* 283 */     return dto;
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
/* 294 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 295 */     List<ThreeParameter<String, Double, Long>> list = new ArrayList<ThreeParameter<String, Double, Long>>();
/* 296 */     List<Ac43> ac43Lst1 = bs.checkac43(aac001, begintime, endtime, aae140, aaz001);
/* 297 */     if (ac43Lst1 != null && !ac43Lst1.isEmpty()) {
/* 298 */       ThreeParameter<String, Double, Long> dto = new ThreeParameter();
/* 299 */       Double money = Double.valueOf(0.0D);
/* 300 */       for (int i = 0; i < ac43Lst1.size(); i++) {
/* 301 */         money = Double.valueOf(money.doubleValue() + ((Ac43)ac43Lst1.get(i)).getAae022().doubleValue());
/*     */       }
/* 303 */       dto.setKey(aae140);
/* 304 */       dto.setValue(money);
/* 305 */       dto.setMsg(Long.valueOf(ac43Lst1.size()));
/* 306 */       list.add(dto);
/*     */     } else {
/* 308 */       ThreeParameter<String, Double, Long> dto = new ThreeParameter();
/* 309 */       dto.setKey(aae140);
/* 310 */       dto.setValue(Double.valueOf(0.0D));
/* 311 */       dto.setMsg(Long.valueOf(0L));
/* 312 */       list.add(dto);
/*     */     } 
/* 314 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean syqfcheck(Long aaz159, Long aae030) throws AppException {
/* 319 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 320 */     return bs.syqfcheck(aaz159, aae030);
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
/* 331 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 332 */     return bs.checkcxjb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checdependant(Long aac001) throws AppException {
/* 341 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 342 */     return bs.checdependant(aac001);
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
/* 354 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 355 */     boolean falg = bs.checkaccount(aac001);
/* 356 */     if (!falg) {
/* 357 */       throw new AppException("璇ヤ汉鍛樿繕鏈繘琛岃处鍙风粦瀹氾紒");
/*     */     }
/* 359 */     return falg;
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
/*     */   public Long save(AlertRetireDTO savedto) throws AppException {
/* 375 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 376 */     logDto.setAaa121("A20083");
/* 377 */     Long aaz002 = null;
/*     */     try {
/* 379 */       aaz002 = BusinessLogBS.initializeBusLog("A20083", "1");
/* 380 */     } catch (Exception e) {
/* 381 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 383 */     savedto.setAaz002(aaz002);
/* 384 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 385 */     bs.save(savedto);
/*     */     
/* 387 */     if (savedto.getCheckyb().equals("1"))
/*     */     {
/* 389 */       bs.getInYb(savedto.getAac001());
/*     */     }
/* 391 */     AuditManager.addAudit(aaz002);
/* 392 */     Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 393 */     if (!sysfun.getAuflag().equals("1") && savedto.getAuflag().equals("1")) {
/* 394 */       AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
/*     */     }
/* 396 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 412 */     HBSession session = HBUtil.getHBSession();
/* 413 */     AlertRetireEbentBS eventbs = new AlertRetireEbentBS();
/* 414 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 415 */     query.setLong("aaz002", aaz002.longValue());
/* 416 */     List<Aa50> listAa50 = query.list();
/* 417 */     if (listAa50.size() <= 0) {
/* 418 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 420 */     for (int i = 0; i < listAa50.size(); i++) {
/* 421 */       Aa50 aa50 = listAa50.get(i);
/* 422 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 423 */         eventbs.load(aa50.getAaz308());
/*     */       }
/* 425 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 426 */         eventbs.load1(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 429 */     eventbs.audit(aaz002);
/*     */     
/* 431 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/* 444 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 445 */     return bs.checkDoubleDown(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String judgeKc54(Long aac001) throws AppException {
/* 455 */     AlertRetireEbentBS bs = new AlertRetireEbentBS();
/* 456 */     return bs.judgeKc54(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretirebzd\AlertRetireVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
