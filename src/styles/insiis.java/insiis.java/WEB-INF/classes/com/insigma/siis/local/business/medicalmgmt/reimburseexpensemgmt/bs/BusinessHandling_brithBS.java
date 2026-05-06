/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.businesshandling_brith.BusinessHandling_brithDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class BusinessHandling_brithBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void delInfo(Long ekc001) throws AppException {
/*  22 */     HBSession sess = HBUtil.getHBSession();
/*  23 */     Kc01 kc01 = (Kc01)sess.get(Kc01.class, ekc001);
/*  24 */     sess.delete(kc01);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BusinessHandling_brithDTO dto) throws Exception {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Kc01 kc01 = new Kc01();
/*  34 */     CopyEventBeanExtends.copy(dto, kc01);
/*  35 */     Long ekc001 = kc01.getEkc001();
/*     */     
/*  37 */     if (ekc001 != null && ekc001.longValue() != 0L) {
/*  38 */       Kc01 kc01pd = (Kc01)sess.get(Kc01.class, Long.valueOf(Math.abs(ekc001.longValue())));
/*  39 */       List<?> list = sess.createQuery("from Kci2 where aac001=" + kc01.getAac001() + " and ekc001=" + kc01pd.getEkc001()).list();
/*  40 */       String hql = "from Kc25 a,Kc29 b where b.aaz217=a.aaz217 and a.aka077='0'  and a.aac001=" + 
/*  41 */         kc01.getAac001() + " and b.ekc001=" + kc01pd.getEkc001() + " and a.aaz107=" + kc01pd.getAaz107() + 
/*  42 */         " and a.ake010>=" + DateUtil.dateToCompactString(kc01pd.getAae036());
/*     */       
/*  44 */       List<?> list1 = sess.createQuery(hql).list();
/*  45 */       if (list.size() > 0 || list1.size() > 0) {
/*  46 */         throw new AppException("鍙楃悊鍗曞凡琚娇鐢紝涓嶅厑璁歌皟鏁存垨鍒犻櫎锛?);
/*     */       }
/*     */     } 
/*  49 */     if (ekc001.longValue() >= 0L) {
/*  50 */       if (ekc001.longValue() == 0L) {
/*  51 */         ekc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC001")));
/*     */ 
/*     */ 
/*     */         
/*  55 */         String aae001 = DateUtil.sysDateToNum().toString().substring(0, 4);
/*     */         
/*  57 */         if (!aae001.equals(ekc001.toString().substring(0, 4))) {
/*  58 */           throw new AppException("鍙楃悊缂栧彿鍓?浣嶄笉绛変簬鏈勾搴︼紝璇烽€氱煡绠＄悊鍛樺鍙楃悊缂栧彿杩涜鍒濆鍖?);
/*     */         }
/*     */       } else {
/*     */         
/*  62 */         delInfo(ekc001);
/*     */       } 
/*     */       
/*  65 */       String sql = "From Kc51 Where Aac001 = " + kc01.getAac001() + " And Aae030 <= " + dto.getEae007() + " And " + dto.getEae007() + " <= nvl(Aae031, '99999999') and aae100 = '1' and aae140 in ('20','25') order by aae140";
/*  66 */       Query queryKc51 = sess.createQuery(sql);
/*  67 */       List<Kc51> kc51List = queryKc51.list();
/*  68 */       if (kc51List.size() >= 2) {
/*  69 */         kc01.setAae140(((Kc51)kc51List.get(0)).getAae140());
/*  70 */         kc01.setEae020(((Kc51)kc51List.get(0)).getEae020());
/*  71 */         kc01.setAae016("0");
/*  72 */       } else if (kc51List.size() > 0) {
/*  73 */         if (((Kc51)kc51List.get(0)).getAae140().equals("25")) {
/*  74 */           kc01.setAae140(((Kc51)kc51List.get(0)).getAae140());
/*  75 */           kc01.setEae020(((Kc51)kc51List.get(0)).getEae020());
/*  76 */           kc01.setAae016("1");
/*     */         } else {
/*  78 */           throw new AppException("璇ヤ汉鍛樹笉浜彈灞呮皯鍖讳繚寰呴亣");
/*     */         } 
/*     */       } 
/*  81 */       kc01.setEkc001(ekc001);
/*  82 */       kc01.setAae100("1");
/*  83 */       kc01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */       kc01.setAae036(HBUtil.getSysdate());
/*  85 */       kc01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  86 */       kc01.setAae015(HBUtil.getSysdate());
/*  87 */       kc01.setEae007(Long.valueOf(Long.parseLong(dto.getEae007())));
/*     */       
/*  89 */       sess.save(kc01);
/*     */     }
/*  91 */     else if (ekc001.longValue() < 0L) {
/*  92 */       ekc001 = Long.valueOf(ekc001.longValue() * -1L);
/*  93 */       kc01 = (Kc01)sess.get(Kc01.class, ekc001);
/*  94 */       kc01.setAae100("0");
/*  95 */       kc01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */       kc01.setAae015(HBUtil.getSysdate());
/*  97 */       sess.update(kc01);
/*     */     } 
/*  99 */     return ekc001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveKc55(BusinessHandling_brithDTO dto) throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Query query = sess.createQuery("from Kc55 where aac001=:aac001");
/* 108 */     query.setLong("aac001", dto.getAac001().longValue());
/* 109 */     List<Kc55> listKc55 = query.list();
/* 110 */     if (listKc55.size() > 0) {
/* 111 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 112 */         if (((Kc55)listKc55.get(0)).getEac101() == null || "".equals(((Kc55)listKc55.get(0)).getEac101())) {
/* 113 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/* 114 */         } else if (!((Kc55)listKc55.get(0)).getEac101().equals(dto.getEac101())) {
/* 115 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/*     */         } 
/*     */       }
/* 118 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 119 */         if (((Kc55)listKc55.get(0)).getAae014() == null || "".equals(((Kc55)listKc55.get(0)).getAae014())) {
/* 120 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/* 121 */         } else if (!((Kc55)listKc55.get(0)).getAae014().equals(dto.getAae0142())) {
/* 122 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/*     */         } 
/*     */       }
/* 125 */       sess.update(listKc55.get(0));
/*     */     } else {
/* 127 */       Kc55 kc55 = new Kc55();
/* 128 */       kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 129 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 130 */         kc55.setEac101(dto.getEac101());
/*     */       }
/* 132 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 133 */         kc55.setAae014(dto.getAae0142());
/*     */       }
/* 135 */       if ((dto.getEac101() != null && !"".equals(dto.getEac101())) || (dto.getAae0142() != null && !"".equals(dto.getAae0142()))) {
/* 136 */         kc55.setAac001(dto.getAac001());
/* 137 */         sess.save(kc55);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\BusinessHandling_brithBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
