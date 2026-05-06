/*     */ package WEB.com.insigma.siis.local.business.civiladmin.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*     */ import com.insigma.siis.local.business.civiladmin.entity.Kc61;
/*     */ import com.insigma.siis.local.business.civiladmin.entity.Kl61;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilAdminBS
/*     */ {
/*     */   public void save(CivilAdminDTO civiladmindto) throws AppException {
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     if (checkPersonKc51Info(civiladmindto.getAac001()).booleanValue()) {
/*  27 */       List<CivilAdminDTO> list = checkPersonKc61Info(civiladmindto.getAac001());
/*  28 */       if (list.size() > 0) {
/*  29 */         for (int i = 0; i < list.size(); i++) {
/*  30 */           if (((CivilAdminDTO)list.get(i)).getEae020().equalsIgnoreCase(civiladmindto.getEae020())) {
/*  31 */             Query kc61Quert = session.createQuery(" from Kc61 a where a.aac001=:aac001 and a.eae020=:eae020");
/*  32 */             kc61Quert.setLong("aac001", civiladmindto.getAac001().longValue());
/*  33 */             kc61Quert.setString("eae020", civiladmindto.getEae020());
/*  34 */             List<Kc61> kc61list = kc61Quert.list();
/*  35 */             if (kc61list.size() > 0) {
/*  36 */               for (int j = 0; j < kc61list.size(); j++) {
/*  37 */                 Kc61 kc61 = new Kc61();
/*  38 */                 kc61 = kc61list.get(i);
/*  39 */                 kc61.setAae031(DateUtil.sysDateToNum());
/*  40 */                 kc61.setAae100("2");
/*  41 */                 session.update(kc61);
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/*  47 */         saveKc61(civiladmindto);
/*     */       } else {
/*  49 */         saveKc61(civiladmindto);
/*     */       } 
/*     */     } else {
/*  52 */       String aac003 = civiladmindto.getAac003();
/*  53 */       throw new AppException("濮撳悕锛? + aac003 + "   娌℃湁姝ｅ父鐨勫尰鐤楀緟閬囩被鍒?");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonKc51Info(Long aac001) throws AppException {
/*  64 */     HBSession session = HBUtil.getHBSession();
/*  65 */     Query kc51Query = session.createQuery(" from Kc51 a where a.aac001=:aac001 and a.aae100='1' and akc021 in ('10','11','12','20','21','22','41','42','43','44')");
/*  66 */     kc51Query.setLong("aac001", aac001.longValue());
/*  67 */     List<Kc51> kac51list = kc51Query.list();
/*  68 */     if (kac51list.size() > 0) {
/*  69 */       return Boolean.valueOf(true);
/*     */     }
/*  71 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CivilAdminDTO> checkPersonKc61Info(Long aac001) throws AppException {
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     Query kc61Query = session.createQuery(" from Kc61 a where a.aac001=:aac001 and a.aae100='1'");
/*  84 */     kc61Query.setLong("aac001", aac001.longValue());
/*  85 */     List<Kc61> kc61list = kc61Query.list();
/*  86 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/*  87 */     if (kc61list.size() > 0) {
/*  88 */       for (int i = 0; i < kc61list.size(); i++) {
/*  89 */         Kc61 kc61 = new Kc61();
/*  90 */         kc61 = kc61list.get(i);
/*  91 */         CivilAdminDTO dto = new CivilAdminDTO();
/*  92 */         dto.setEae020(kc61.getEae020());
/*  93 */         list.add(dto);
/*     */       } 
/*     */     }
/*  96 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveKc61(CivilAdminDTO civiladmindto) throws AppException {
/* 102 */     HBSession session = HBUtil.getHBSession();
/* 103 */     Kc61 kc61 = new Kc61();
/* 104 */     kc61.setEkz004(Long.valueOf(HBUtil.getSequence("SQ_EKZ004")));
/* 105 */     kc61.setAac001(civiladmindto.getAac001());
/*     */     
/* 107 */     kc61.setEae020(civiladmindto.getEae020());
/* 108 */     kc61.setAae030(civiladmindto.getAae030());
/* 109 */     kc61.setAae031(civiladmindto.getAae031());
/* 110 */     kc61.setAae100("0");
/* 111 */     kc61.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 112 */     kc61.setAae036(HBUtil.getSysdate());
/* 113 */     session.save(kc61);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveInfoToKl61(List<CivilAdminDTO> civillist) throws AppException {
/* 123 */     HBSession session = HBUtil.getHBSession();
/* 124 */     Query kl61Query = session.createQuery(" from Kl61 a");
/* 125 */     List<Kl61> kl61list = kl61Query.list();
/* 126 */     if (kl61list.size() > 0) {
/* 127 */       for (int j = 0; j < kl61list.size(); j++) {
/* 128 */         Kl61 kl61 = new Kl61();
/* 129 */         kl61 = kl61list.get(j);
/* 130 */         session.delete(kl61);
/*     */       } 
/*     */     }
/* 133 */     for (int i = 0; i < civillist.size(); i++) {
/* 134 */       Kl61 kl61 = new Kl61();
/* 135 */       kl61.setAac003(((CivilAdminDTO)civillist.get(i)).getAac003());
/* 136 */       kl61.setAae135(((CivilAdminDTO)civillist.get(i)).getAae135());
/* 137 */       kl61.setAkc021(((CivilAdminDTO)civillist.get(i)).getAkc021());
/* 138 */       kl61.setEae020(((CivilAdminDTO)civillist.get(i)).getEae020());
/* 139 */       kl61.setAae030(((CivilAdminDTO)civillist.get(i)).getAae030());
/* 140 */       kl61.setAae031(((CivilAdminDTO)civillist.get(i)).getAae031());
/* 141 */       session.save(kl61);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFromKl61ToKc61() throws AppException {
/* 151 */     HBSession session = HBUtil.getHBSession();
/* 152 */     Query kl61Query = session.createQuery(" from Kl61 a");
/* 153 */     List<Kl61> kl61list = kl61Query.list();
/* 154 */     if (kl61list.size() > 0)
/* 155 */       for (int j = 0; j < kl61list.size(); j++) {
/* 156 */         Kl61 kl61 = new Kl61();
/* 157 */         kl61 = kl61list.get(j);
/* 158 */         Query ac01Query = session.createQuery(" from Ac01 a where a.aae135=:aae135");
/* 159 */         ac01Query.setString("aae135", kl61.getAae135());
/* 160 */         List<Ac01> ac01list = ac01Query.list();
/* 161 */         if (ac01list.size() > 0) {
/* 162 */           Ac01 ac01 = new Ac01();
/* 163 */           ac01 = ac01list.get(0);
/* 164 */           CivilAdminDTO dto = new CivilAdminDTO();
/* 165 */           dto.setAac001(ac01.getAac001());
/* 166 */           dto.setAkc021(kl61.getAkc021());
/* 167 */           dto.setEae020(kl61.getEae020());
/* 168 */           dto.setAae030(kl61.getAae030());
/* 169 */           dto.setAae031(kl61.getAae031());
/* 170 */           dto.setAac003(ac01.getAac003());
/* 171 */           dto.setAae135(ac01.getAae135());
/* 172 */           save(dto);
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civiladmin\bs\CivilAdminBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
