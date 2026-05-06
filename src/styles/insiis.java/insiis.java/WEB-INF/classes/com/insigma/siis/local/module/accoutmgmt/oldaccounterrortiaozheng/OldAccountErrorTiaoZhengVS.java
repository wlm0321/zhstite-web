/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.oldaccounterrortiaozheng;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldaccounterrortiaozheng.OldAccountErrorTiaoZhengDTO;
/*     */ import com.insigma.siis.local.module.accoutmgmt.oldaccounterrortiaozheng.OldAccountErrorTiaoZhengForm;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.Collections;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ 
/*     */ public class OldAccountErrorTiaoZhengVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(OldAccountErrorTiaoZhengForm form) throws AppException {
/*  25 */     Boolean flag = Boolean.valueOf(false);
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     Map<Long, Date> map = new HashMap<Long, Date>();
/*  28 */     List<OldAccountErrorTiaoZhengDTO> lidto = DateFactory.JsonOne(OldAccountErrorTiaoZhengDTO.class, form.getSaveData(), null);
/*  29 */     Collections.sort(lidto);
/*  30 */     Long aaz001 = null;
/*  31 */     Long aaz159 = null;
/*  32 */     for (int i = 0; i < lidto.size(); i++) {
/*  33 */       if (i == 0) {
/*  34 */         List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='10' and aac001=" + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAac001()).list();
/*  35 */         if (li_ac20.size() > 0) {
/*  36 */           aaz159 = ((Ac20)li_ac20.get(0)).getAaz159();
/*     */         } else {
/*  38 */           throw new AppException("鑾峰彇闄╃鏈夎");
/*     */         } 
/*     */       } 
/*  41 */       if (((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAaz223() != null && ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAaz223().longValue() - 0L != 0L) {
/*  42 */         List<Ac43> li_ac43 = sess.createQuery("from Ac43 where aaz223=" + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAaz223()).list();
/*  43 */         if (li_ac43.size() == 1) {
/*  44 */           ((Ac43)li_ac43.get(0)).setAae003(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae003());
/*  45 */           ((Ac43)li_ac43.get(0)).setAae020(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae020());
/*  46 */           ((Ac43)li_ac43.get(0)).setAae021(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae021());
/*  47 */           ((Ac43)li_ac43.get(0)).setAae022(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae022());
/*  48 */           ((Ac43)li_ac43.get(0)).setAae023(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae023());
/*  49 */           if (((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getBjhsnm().equals("2")) {
/*  50 */             ((Ac43)li_ac43.get(0)).setAae079(DateFactory.tranDate(Long.valueOf((DateFactory.DateTranLong(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079(), 4).longValue() + 1L) * 10000L + 101L)));
/*  51 */             sess.update(li_ac43.get(0));
/*  52 */             sess.flush();
/*  53 */             OldAccountCalculate(aaz159, DateFactory.DateTranLong6(new Date()), "4");
/*  54 */             sess.flush();
/*  55 */             ((Ac43)li_ac43.get(0)).setAae079(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079());
/*  56 */             List<Ic02> li_ic02 = sess.createQuery("from Ic02 where aac001=" + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAac001() + " and aaz159=" + aaz159 + " and aae001=" + DateFactory.DateTranLong(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079(), 4)).list();
/*  57 */             if (li_ic02.size() > 0) {
/*  58 */               ((Ic02)li_ic02.get(0)).setEac027(Double.valueOf(((Ic02)li_ic02.get(0)).getEac027().doubleValue() + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae021().doubleValue()));
/*  59 */               ((Ic02)li_ic02.get(0)).setEac028(Double.valueOf(((Ic02)li_ic02.get(0)).getEac028().doubleValue() + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae023().doubleValue()));
/*  60 */               ((Ic02)li_ic02.get(0)).setEac040("5");
/*  61 */               sess.update(li_ic02.get(0));
/*     */             } 
/*     */           } else {
/*     */             
/*  65 */             ((Ac43)li_ac43.get(0)).setAae079(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079());
/*     */           } 
/*     */           
/*  68 */           sess.update(li_ac43.get(0));
/*     */         } else {
/*  70 */           throw new AppException("鏄庣粏鑾峰彇鏈夎");
/*     */         } 
/*     */       } 
/*  73 */       if (((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAaz223() == null || ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAaz223().longValue() - 0L == 0L) {
/*  74 */         Ac43 ac43 = new Ac43();
/*  75 */         ac43.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz223").toString())));
/*  76 */         ac43.setEaz058(Long.valueOf(0L));
/*  77 */         ac43.setEaz035(Long.valueOf(0L));
/*  78 */         ac43.setAac001(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAac001());
/*  79 */         ac43.setAaa115("009");
/*  80 */         ac43.setAaa121("A20025");
/*  81 */         ac43.setAaa027("330400");
/*  82 */         ac43.setAab033("3");
/*  83 */         ac43.setAae002(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae003());
/*  84 */         ac43.setAae003(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae003());
/*  85 */         ac43.setAic020(Double.valueOf(0.0D));
/*  86 */         ac43.setAae017("0");
/*  87 */         ac43.setEac002("0");
/*  88 */         ac43.setEac003(Long.valueOf(0L));
/*  89 */         ac43.setAae020(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae020());
/*  90 */         ac43.setAae021(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae021());
/*  91 */         ac43.setAae022(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae022());
/*  92 */         ac43.setAae023(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae023());
/*  93 */         ac43.setAae140(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae140());
/*  94 */         ac43.setAae024(Double.valueOf(0.0D));
/*  95 */         ac43.setAae025(Double.valueOf(0.0D));
/*  96 */         ac43.setAae026(Double.valueOf(0.0D));
/*  97 */         ac43.setAae027(Double.valueOf(0.0D));
/*  98 */         ac43.setAae028(Double.valueOf(0.0D));
/*  99 */         ac43.setAae029(Double.valueOf(0.0D));
/* 100 */         ac43.setAae058(Double.valueOf(0.0D));
/* 101 */         ac43.setAaz157(Long.valueOf(0L));
/* 102 */         ac43.setAaz159(aaz159);
/* 103 */         ac43.setAaz289(Long.valueOf(1001L));
/* 104 */         ac43.setEzd001("0");
/* 105 */         ac43.setAaz308(Long.valueOf(0L));
/* 106 */         ac43.setAae078("1");
/* 107 */         ac43.setAaz001(Long.valueOf(12172L));
/* 108 */         if (((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getBjhsnm().equals("2")) {
/* 109 */           ac43.setAae079(DateFactory.tranDate(Long.valueOf((DateFactory.DateTranLong(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079(), 4).longValue() + 1L) * 10000L + 101L)));
/* 110 */           sess.save(ac43);
/* 111 */           sess.flush();
/* 112 */           OldAccountCalculate(aaz159, DateFactory.DateTranLong6(new Date()), "4");
/* 113 */           sess.flush();
/* 114 */           ac43.setAae079(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079());
/* 115 */           List<Ic02> li_ic02 = sess.createQuery("from Ic02 where aac001=" + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAac001() + " and aaz159=" + aaz159 + " and aae001=" + DateFactory.DateTranLong(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079(), 4)).list();
/* 116 */           if (li_ic02.size() > 0) {
/* 117 */             ((Ic02)li_ic02.get(0)).setEac027(Double.valueOf(((Ic02)li_ic02.get(0)).getEac027().doubleValue() + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae021().doubleValue()));
/* 118 */             ((Ic02)li_ic02.get(0)).setEac028(Double.valueOf(((Ic02)li_ic02.get(0)).getEac028().doubleValue() + ((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae023().doubleValue()));
/* 119 */             ((Ic02)li_ic02.get(0)).setEac040("5");
/* 120 */             sess.update(li_ic02.get(0));
/*     */           } 
/* 122 */           sess.update(ac43);
/*     */         } else {
/* 124 */           ac43.setAae079(((OldAccountErrorTiaoZhengDTO)lidto.get(i)).getAae079());
/* 125 */           sess.save(ac43);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void OldAccountCalculate(Long aaz159, Long aae030, String eac040) throws AppException {
/*     */     try {
/* 134 */       Connection conn = HBUtil.getHBSession().connection();
/* 135 */       CallableStatement proc = conn
/* 136 */         .prepareCall("{ call SBP_ACCOUNT.p_Calculatepsaccountpri(?,?,?,?,?) }");
/* 137 */       proc.setLong(1, aaz159.longValue());
/* 138 */       proc.setLong(2, aae030.longValue());
/* 139 */       proc.setString(3, eac040);
/* 140 */       proc.registerOutParameter(4, 4);
/* 141 */       proc.registerOutParameter(5, 12);
/* 142 */       proc.execute();
/* 143 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/* 144 */       if (retcode.intValue() < 0) {
/* 145 */         throw new AppException(proc.getString(5));
/*     */       }
/* 147 */       conn.commit();
/* 148 */     } catch (Exception e) {
/* 149 */       if (e instanceof AppException) {
/* 150 */         throw (AppException)e;
/*     */       }
/* 152 */       throw new AppException("鍏昏€佽处鎴风粨鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\oldaccounterrortiaozheng\OldAccountErrorTiaoZhengVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
