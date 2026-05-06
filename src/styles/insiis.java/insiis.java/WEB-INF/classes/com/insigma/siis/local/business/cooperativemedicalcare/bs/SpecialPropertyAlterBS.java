/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acng;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialpropertyalter.SpecialPropertyAlterDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpecialPropertyAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(SpecialPropertyAlterDTO dto) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     Acng acng = new Acng();
/*  30 */     CopyEventBeanExtends.copy(dto, acng);
/*     */     
/*  32 */     sess.save(acng);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     Query query_aa50 = sess.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*  38 */     query_aa50.setLong("aaz002", aaz002.longValue());
/*  39 */     List<Aa50> list_aa50 = query_aa50.list();
/*  40 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/*  42 */       Aa50 aa50 = list_aa50.get(i);
/*  43 */       if ("ACN2".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/*  45 */         Query query_acne = sess.createQuery("from Acng a where a.aaz308=:aaz308");
/*  46 */         query_acne.setLong("aaz308", aa50.getAaz308().longValue());
/*  47 */         if (query_acne.list().size() < 0)
/*  48 */           throw new AppException("鑾峰彇浜哄憳淇℃伅澶辫触"); 
/*  49 */         Acng dto = (Acng)query_acne.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  55 */         Query acn2Query = sess.createQuery("from Acn2 where aac001=:aac001");
/*  56 */         acn2Query.setLong("aac001", dto.getAac001().longValue());
/*  57 */         List<Acn2> acn2List = acn2Query.list();
/*  58 */         if (acn2List.size() > 0) {
/*  59 */           Acn2 acn2 = acn2List.get(0);
/*     */           
/*  61 */           if (dto.getEac1331().equals(acn2.getEac133()) && 
/*  62 */             dto.getEac1341().equals(acn2.getEac134()) && 
/*  63 */             dto.getEac1351().equals(acn2.getEac135()) && 
/*  64 */             dto.getEac1661().equals(acn2.getEac166()) && 
/*  65 */             dto.getEac4011().equals(acn2.getEac401()) && 
/*  66 */             dto.getAaz289().longValue() - dto.getAaz2891().longValue() == 0L)
/*     */           {
/*  68 */             throw new AppException("璇ヤ汉鍛樿淇敼鐨勫睘鎬у凡缁忓瓨鍦ㄤ簡涓嶉渶瑕佸啀淇濆瓨浜?);
/*     */           }
/*  70 */           Acn3 acn3 = new Acn3();
/*  71 */           CopyIgnoreProperty.copy(acn2, acn3);
/*  72 */           acn3.setAaz308(dto.getAaz308());
/*  73 */           sess.save(acn3);
/*     */           
/*  75 */           acn2.setEac133(dto.getEac1331());
/*  76 */           acn2.setEac134(dto.getEac1341());
/*  77 */           acn2.setEac135(dto.getEac1351());
/*  78 */           acn2.setEac166(dto.getEac1661());
/*  79 */           acn2.setEac401(dto.getEac4011());
/*  80 */           sess.update(acn2);
/*     */           
/*  82 */           Query ac20Query = sess.createQuery("from Ac20 where aac001=:aac001 and aae140='25'");
/*  83 */           ac20Query.setLong("aac001", dto.getAac001().longValue());
/*  84 */           List<Ac20> ac20List = ac20Query.list();
/*  85 */           if (ac20List.size() > 0) {
/*     */             
/*  87 */             Ac20 ac20 = new Ac20();
/*  88 */             CopyIgnoreProperty.copy(ac20List.get(0), ac20);
/*  89 */             if (dto.getAaz289() != null) {
/*  90 */               Ea31 ea31 = new Ea31();
/*  91 */               CopyIgnoreProperty.copy(ac20List.get(0), ea31);
/*     */               
/*  93 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/*  94 */               SysCal syscal = new SysCal();
/*  95 */               ea31.setAae031(Long.valueOf(syscal.getOpym().longValue()));
/*  96 */               sess.save(ea31);
/*  97 */               ((Ac20)ac20List.get(0)).setAaz308(dto.getAaz308());
/*  98 */               ((Ac20)ac20List.get(0)).setAaz289(dto.getAaz289());
/*  99 */               ((Ac20)ac20List.get(0)).setAaz289(dto.getAaz289());
/* 100 */               ((Ac20)ac20List.get(0)).setAae036(new Date());
/*     */               
/* 102 */               sess.update(ac20List.get(0));
/* 103 */             } else if ("00".equals(dto.getEac1331()) && "01".equals(dto.getEac1341()) && "01".equals(dto.getEac1661())) {
/* 104 */               Query ab02Query = sess.createQuery("from Ab02 where aaz001=:aaz001 and aae140='25'");
/* 105 */               ab02Query.setLong("aaz001", ((Ac20)ac20List.get(0)).getAaz001().longValue());
/* 106 */               List<Ab02> ab02List = ab02Query.list();
/* 107 */               if (ab02List.size() > 0) {
/* 108 */                 if (((Ac20)ac20List.get(0)).getAaz289() != ((Ab02)ab02List.get(0)).getAaz289()) {
/* 109 */                   Ea31 ea31 = new Ea31();
/* 110 */                   CopyIgnoreProperty.copy(ac20List.get(0), ea31);
/* 111 */                   sess.delete(ac20List.get(0));
/* 112 */                   ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 113 */                   SysCal syscal = new SysCal();
/* 114 */                   ea31.setAae031(Long.valueOf(syscal.getOpym().longValue()));
/* 115 */                   sess.save(ea31);
/*     */                   
/* 117 */                   ac20.setAaz308(dto.getAaz308());
/* 118 */                   ac20.setAaz289(((Ab02)ab02List.get(0)).getAaz289());
/* 119 */                   sess.save(ac20);
/*     */                 } 
/*     */               } else {
/* 122 */                 throw new AppException("鑾峰彇鍗曚綅闄╃鍑洪敊");
/*     */               } 
/* 124 */             } else if (!"01".equals(dto.getEac1661())) {
/* 125 */               Ea31 ea31 = new Ea31();
/* 126 */               CopyIgnoreProperty.copy(ac20List.get(0), ea31);
/* 127 */               sess.delete(ac20List.get(0));
/* 128 */               ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 129 */               SysCal syscal = new SysCal();
/* 130 */               ea31.setAae031(Long.valueOf(syscal.getOpym().longValue()));
/* 131 */               sess.save(ea31);
/*     */               
/* 133 */               ac20.setAaz308(dto.getAaz308());
/* 134 */               ac20.setAaz289(Long.valueOf(2504L));
/* 135 */               sess.save(ac20);
/*     */             } 
/*     */           } else {
/*     */             
/* 139 */             throw new AppException("鑾峰彇浜哄憳淇濋櫓鏄庣粏鍑洪敊");
/*     */           } 
/*     */         } else {
/*     */           
/* 143 */           throw new AppException("鑾峰彇浜哄憳鍚堜綔鍖荤枟淇℃伅鍑洪敊");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\SpecialPropertyAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
