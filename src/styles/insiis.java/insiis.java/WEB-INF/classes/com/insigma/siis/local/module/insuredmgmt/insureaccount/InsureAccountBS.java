/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureaccount;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Ac58;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.Ac41DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Date;
/*     */ import java.util.Date;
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
/*     */ public class InsureAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(InsureAccountDTO dto) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     SysCal syscal = new SysCal();
/*  39 */     List<Ac41DTO> ac41Lst = dto.getList2Data();
/*  40 */     for (int i = 0; i < ac41Lst.size(); i++) {
/*  41 */       Long aaz224 = ((Ac41DTO)ac41Lst.get(i)).getAaz224();
/*  42 */       saveAc43(aaz224, dto.getAae079());
/*     */     } 
/*     */     
/*  45 */     List<Kc51> kc51Lst = dto.getList1Data();
/*  46 */     if (kc51Lst != null && !kc51Lst.isEmpty()) {
/*  47 */       for (int m = 0; m < kc51Lst.size(); m++) {
/*  48 */         Kc51 kc51new = kc51Lst.get(m);
/*  49 */         Query query = sess.createQuery(" from Kc51 a where a.ekz004 =:ekz004 ");
/*  50 */         query.setLong("ekz004", kc51new.getEkz004().longValue());
/*  51 */         Kc51 kc51 = (Kc51)query.uniqueResult();
/*  52 */         kc51.setAkc021(kc51new.getAkc021());
/*  53 */         kc51.setEae020(kc51new.getEae020());
/*  54 */         kc51.setAae030(kc51new.getAae030());
/*  55 */         kc51.setAae031(kc51new.getAae031());
/*  56 */         kc51.setAae100(kc51new.getAae100());
/*  57 */         sess.update(kc51);
/*     */       } 
/*     */     } else {
/*  60 */       Kc51 kc51 = new Kc51();
/*  61 */       kc51.setEkz004(Long.valueOf(HBUtil.getSequence("SQ_EKZ004")));
/*  62 */       kc51.setAac001(dto.getAac001());
/*  63 */       kc51.setAae140("20");
/*  64 */       kc51.setEae020("29");
/*  65 */       kc51.setAkc021("50");
/*  66 */       kc51.setAae030(dto.getAae030());
/*  67 */       if (dto.getAae031().longValue() != 0L) {
/*  68 */         kc51.setAae031(dto.getAae031());
/*     */       }
/*  70 */       kc51.setAae100("1");
/*  71 */       kc51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  72 */       kc51.setAae036(syscal.getSysdate());
/*  73 */       sess.save(kc51);
/*     */     } 
/*     */     
/*  76 */     Double j = Double.valueOf(0.0D);
/*  77 */     for (int k = 0; k < ac41Lst.size(); k++) {
/*  78 */       if (((Ac41DTO)ac41Lst.get(k)).getAae140().equalsIgnoreCase("20") && (((Ac41DTO)ac41Lst.get(k)).getAae003().longValue() == 201011L || ((Ac41DTO)ac41Lst.get(k)).getAae003().longValue() == 201012L)) {
/*  79 */         j = Double.valueOf(j.doubleValue() + 7.45D);
/*     */       }
/*     */     } 
/*  82 */     if (j.doubleValue() != 0.0D) {
/*  83 */       Long aae001 = Long.valueOf(syscal.getOpym().toString().substring(0, 4));
/*  84 */       Query query = sess.createQuery(" from Ac58 a where a.aac001 =:aac001 and a.aae140='20' and a.aae001=:aae001 ");
/*  85 */       query.setLong("aac001", dto.getAac001().longValue());
/*  86 */       query.setLong("aae001", aae001.longValue());
/*  87 */       Ac58 ac58 = (Ac58)query.uniqueResult();
/*  88 */       ac58.setEkb028(Double.valueOf(ac58.getEkb028().doubleValue() + j.doubleValue()));
/*  89 */       sess.update(ac58);
/*     */     } 
/*     */     
/*  92 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object saveAc43(Long aaz224, Long aae079) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     String aae078 = String.valueOf(aae079);
/*  99 */     Date aae035 = DateUtil.compactStringToDate(aae078);
/*     */     try {
/* 101 */       CallableStatement proc = sess.connection().prepareCall(
/* 102 */           "{call Personcalculate.p_Ac41daoac43(?,?,?,?,?)}");
/* 103 */       proc.setLong(1, aaz224.longValue());
/* 104 */       proc.setDate(2, new Date(aae035.getTime()));
/* 105 */       proc.setString(3, "A10102");
/* 106 */       proc.registerOutParameter(4, 4);
/* 107 */       proc.registerOutParameter(5, 12);
/* 108 */       proc.execute();
/* 109 */       int return_ret = proc.getInt(4);
/* 110 */       String return_msg = proc.getString(5);
/* 111 */       proc.close();
/* 112 */       if (return_ret == -1) {
/* 113 */         throw new AppException(return_msg);
/*     */       }
/* 115 */     } catch (Exception e) {
/* 116 */       throw new AppException("璋冪敤涓綋鍒拌处瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 118 */     sess.flush();
/* 119 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureaccount\InsureAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
