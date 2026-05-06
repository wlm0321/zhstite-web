/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.personpause.personPauseDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class personPauseBS
/*     */   extends VSSupport
/*     */ {
/*     */   public void checkPerson(Long aac001, String eac177) throws AppException {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  32 */     Query queryAcn9 = sess.createQuery("from Acn9 a where a.aac001=:aac001 and a.aae100='1' and a.eac177=:eac177 ");
/*  33 */     queryAcn9.setLong("aac001", aac001.longValue());
/*  34 */     queryAcn9.setString("eac177", eac177);
/*  35 */     List<Acn9> acn9List = queryAcn9.list();
/*  36 */     if (acn9List.size() > 0) {
/*  37 */       throw new AppException("璇ヤ汉鍛樿骞村害宸茬粡鏄殏鍋滀簡");
/*     */     }
/*     */     
/*  40 */     Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25' ");
/*  41 */     queryAc20.setLong("aac001", aac001.longValue());
/*  42 */     List<Ac20> ac20List = queryAc20.list();
/*  43 */     if (ac20List.size() > 1)
/*  44 */       throw new AppException("璇ヤ汉鍛樺眳姘戝尰鐤楁湁澶氭潯鍙備繚璁板綍"); 
/*  45 */     if (ac20List.size() < 0) {
/*  46 */       throw new AppException("璇ヤ汉鍛樹笉鏄眳姘戝尰鐤楀弬淇濅汉鍛?);
/*     */     }
/*  48 */     if (!((Ac20)ac20List.get(0)).getAac031().equals("1")) {
/*  49 */       throw new AppException("璇ヤ汉鍛樼殑灞呮皯鍖荤枟宸茬粡鏄殏鍋滀簡");
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(personPauseDTO dto) throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     Query queryAcn9 = sess.createQuery("from Acn9 a where a.aac001=:aac001 and a.aae100='1' and a.eac177=:eac177 ");
/*  59 */     queryAcn9.setLong("aac001", dto.getAac001().longValue());
/*  60 */     queryAcn9.setString("eac177", dto.getEac177());
/*  61 */     List<Acn9> acn9List = queryAcn9.list();
/*  62 */     if (acn9List.size() > 0) {
/*  63 */       throw new AppException("璇ヤ汉鍛樿骞村害宸茬粡鏄殏鍋滀簡");
/*     */     }
/*     */     
/*  66 */     Acn9 acn9 = new Acn9();
/*  67 */     Long aaz308 = null;
/*     */     try {
/*  69 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACN9");
/*  70 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/*  73 */     acn9.setAaz308(aaz308);
/*  74 */     acn9.setAac001(dto.getAac001());
/*  75 */     acn9.setAae036(HBUtil.getSysdate());
/*  76 */     acn9.setEac177(dto.getEac177());
/*  77 */     acn9.setEac136(dto.getEac136());
/*  78 */     acn9.setEac178(dto.getEac178());
/*  79 */     acn9.setEac179(dto.getEac179());
/*  80 */     acn9.setAae100("1");
/*  81 */     acn9.setAae036_2(null);
/*  82 */     sess.save(acn9);
/*     */     
/*  84 */     Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25' and a.aac031='1'");
/*  85 */     queryAc20.setLong("aac001", dto.getAac001().longValue());
/*  86 */     List<Ac20> ac20List = queryAc20.list();
/*  87 */     if (ac20List.size() > 0) {
/*  88 */       Ac24 ac24 = new Ac24();
/*  89 */       ac24.setAaz308(aaz308);
/*  90 */       ac24.setEae001("AC20");
/*  91 */       ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  92 */       ac24.setAae122("AAC031");
/*  93 */       ac24.setAae123("1");
/*  94 */       ac24.setAae124("3");
/*  95 */       ac24.setAae121("涓汉缂磋垂鐘舵€?);
/*  96 */       sess.save(ac24);
/*     */       
/*  98 */       Ac20 ac20 = ac20List.get(0);
/*  99 */       Ea31 ea31 = new Ea31();
/* 100 */       CopyIgnoreProperty.copy(ac20, ea31);
/* 101 */       ac20.setAac031("3");
/* 102 */       ac20.setAaz308(aaz308);
/* 103 */       SysCal syscal = new SysCal();
/* 104 */       ac20.setAae002(syscal.getOpym());
/* 105 */       ac20.setAae036(syscal.getSysdate());
/* 106 */       sess.update(ac20);
/* 107 */       ea31.setAaz308(aaz308);
/* 108 */       ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 109 */       ea31.setAae031(syscal.getOpym());
/* 110 */       ea31.setAae002(syscal.getOpym());
/* 111 */       ea31.setAae036(syscal.getSysdate());
/* 112 */       sess.save(ea31);
/*     */     } else {
/* 114 */       throw new AppException("璇ヤ汉鍛樼殑鐜板湪宸茬粡鏆傚仠浜?);
/*     */     } 
/* 116 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 a where a.aac001=" + dto.getAac001() + 
/* 117 */         " and a.aae140='27' and aaz289 in('2703','2702') and a.aac031='1'").list();
/* 118 */     if (li_ac20.size() > 0) {
/* 119 */       ((Ac20)li_ac20.get(0)).setAac031("3");
/* 120 */       ((Ac20)li_ac20.get(0)).setAae036(new Date());
/* 121 */       sess.update(li_ac20.get(0));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     Query queryAa50 = sess.createQuery("from Aa50 a where a.aaz002=:aaz002 and a.aaz309='ACN9' ");
/* 129 */     queryAa50.setLong("aaz002", aaz002.longValue());
/* 130 */     List<Aa50> aa50List = queryAa50.list();
/* 131 */     if (aa50List.size() > 0) {
/* 132 */       Query queryAcn9 = sess.createQuery("from Acn9 a where a.aaz308=:aaz308 and a.aae100='1' ");
/* 133 */       queryAcn9.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/* 134 */       List<Acn9> acn9List = queryAcn9.list();
/* 135 */       if (acn9List.size() > 0 && (
/* 136 */         (Acn9)acn9List.get(0)).getEac179() != null) {
/* 137 */         Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/* 138 */         queryKc51.setLong("aac001", ((Acn9)acn9List.get(0)).getAac001().longValue());
/* 139 */         List<Kc51> kc51List = queryKc51.list();
/* 140 */         if (kc51List.size() > 0) {
/* 141 */           ((Kc51)kc51List.get(0)).setAae100("0");
/* 142 */           sess.update(kc51List.get(0));
/*     */         } 
/*     */       } 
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
/*     */   public boolean getPersonInsurance(Long aac001) throws AppException {
/* 156 */     HBSession sess = HBUtil.getHBSession();
/* 157 */     Query query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140 in ('10','11') and aac031='1' ");
/* 158 */     query.setLong("aac001", aac001.longValue());
/* 159 */     List<Ac20> ac20List = query.list();
/* 160 */     if (ac20List.size() > 0) {
/* 161 */       return true;
/*     */     }
/* 163 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\personPauseBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
