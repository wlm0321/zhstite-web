/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.lowmarginalhouseholds.LowMarginalHouseholdsDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LowMarginalHouseholdsBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean judgeLowMarginalHouseholds(Long aac001) throws AppException {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  27 */     queryAcn2.setLong("aac001", aac001.longValue());
/*  28 */     List<Acn2> acn2List = queryAcn2.list();
/*  29 */     if (acn2List.size() > 0) {
/*     */       
/*  31 */       if (((Acn2)acn2List.get(0)).getEac133() != null && !"".equals(((Acn2)acn2List.get(0)).getEac133())) {
/*  32 */         if ("02".equals(((Acn2)acn2List.get(0)).getEac133().trim()) || "04".equals(((Acn2)acn2List.get(0)).getEac133().trim())) {
/*  33 */           return true;
/*     */         }
/*  35 */         throw new AppException("璇ヤ汉鍛樹笉鏄綆淇濊竟缂樻埛浜哄憳");
/*     */       } 
/*     */       
/*  38 */       throw new AppException("璇ヤ汉鍛樹笉鏄綆淇濊竟缂樻埛浜哄憳");
/*     */     } 
/*     */     
/*  41 */     throw new AppException("璇ヤ汉鍛樹笉鏄眳姘戝尰淇濅汉鍛?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(LowMarginalHouseholdsDTO dto, Long aaz002) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  50 */     queryAcn2.setLong("aac001", dto.getAac001().longValue());
/*  51 */     List<Acn2> acn2List = queryAcn2.list();
/*  52 */     if (acn2List.size() > 0) {
/*  53 */       Ac20 ac20 = new Ac20();
/*     */       
/*  55 */       Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/*  56 */       queryAc20.setLong("aac001", dto.getAac001().longValue());
/*  57 */       List<Ac20> ac20List = queryAc20.list();
/*  58 */       if (ac20List.size() > 0) {
/*  59 */         ac20 = ac20List.get(0);
/*     */       } else {
/*  61 */         throw new AppException("娌℃湁璇ヤ汉鍛樼殑灞呮皯鍖讳繚淇濋櫓鏄庣粏");
/*     */       } 
/*  63 */       if ("0".equals(dto.getSfmz().trim())) {
/*     */         
/*  65 */         if (ac20.getAaz289().longValue() == 2504L)
/*     */         {
/*  67 */           if (((Acn2)acn2List.get(0)).getEac133() != null && "04".equals(((Acn2)acn2List.get(0)).getEac133()))
/*     */           {
/*  69 */             throw new AppException("璇ヤ汉鍛樼殑浣庝繚绫诲瀷宸茬粡鏄綆淇濊竟缂樻埛锛堥噸澶х柧鐥呯殑锛変簡");
/*     */           }
/*     */           
/*  72 */           Acn3 acn3 = new Acn3();
/*  73 */           Long aaz308 = null;
/*     */           try {
/*  75 */             aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "1");
/*  76 */           } catch (Exception e) {
/*  77 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  79 */           CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/*  80 */           acn3.setAaz308(aaz308);
/*  81 */           sess.save(acn3);
/*  82 */           ((Acn2)acn2List.get(0)).setEac133("04");
/*  83 */           sess.update(acn2List.get(0));
/*     */         }
/*     */         else
/*     */         {
/*  87 */           ac20.setAaz289(Long.valueOf(2504L));
/*  88 */           sess.update(ac20);
/*     */           
/*  90 */           Acn3 acn3 = new Acn3();
/*  91 */           Long aaz308 = null;
/*     */           try {
/*  93 */             aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "1");
/*  94 */           } catch (Exception e) {
/*  95 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  97 */           CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/*  98 */           acn3.setAaz308(aaz308);
/*  99 */           sess.save(acn3);
/* 100 */           ((Acn2)acn2List.get(0)).setEac133("04");
/* 101 */           sess.update(acn2List.get(0));
/*     */         }
/*     */       
/* 104 */       } else if ("1".equals(dto.getSfmz().trim())) {
/*     */         
/* 106 */         if (ac20.getAaz289().longValue() != 2504L) {
/* 107 */           throw new AppException("璇ヤ汉鍛樺凡缁忎笉鏄厤寰佷汉鍛樹簡锛屼笉闇€瑕佺淮鎶や簡");
/*     */         }
/* 109 */         Acn2 acn2 = acn2List.get(0);
/* 110 */         if ((acn2.getEac133() != null && "01".equals(acn2.getEac133())) || (acn2.getEac134() != null && "02".equals(acn2.getEac134())) || (acn2.getEac166() != null && "02".equals(acn2.getEac166()))) {
/*     */           
/* 112 */           Acn3 acn3 = new Acn3();
/* 113 */           Long aaz308 = null;
/*     */           try {
/* 115 */             aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "1");
/* 116 */           } catch (Exception e) {
/* 117 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 119 */           CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/* 120 */           acn3.setAaz308(aaz308);
/* 121 */           sess.save(acn3);
/* 122 */           ((Acn2)acn2List.get(0)).setEac133(null);
/* 123 */           sess.update(acn2List.get(0));
/*     */         } else {
/* 125 */           Query queryAb02 = sess.createQuery("from Ab02 where aae140='25' and aaz001=:aaz001");
/* 126 */           queryAb02.setLong("aaz001", ac20.getAaz001().longValue());
/* 127 */           List<Ab02> ab02List = queryAb02.list();
/* 128 */           if (ab02List.size() > 0) {
/* 129 */             ac20.setAaz289(((Ab02)ab02List.get(0)).getAaz289());
/* 130 */             sess.update(ac20);
/*     */             
/* 132 */             Acn3 acn3 = new Acn3();
/* 133 */             Long aaz308 = null;
/*     */             try {
/* 135 */               aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "1");
/* 136 */             } catch (Exception e) {
/* 137 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 139 */             CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/* 140 */             acn3.setAaz308(aaz308);
/* 141 */             sess.save(acn3);
/* 142 */             ((Acn2)acn2List.get(0)).setEac133(null);
/* 143 */             sess.update(acn2List.get(0));
/*     */           } else {
/* 145 */             throw new AppException("娌℃湁璇ュ崟浣嶇殑鍙備繚淇℃伅");
/*     */           }
/*     */         
/*     */         }
/*     */       
/*     */       } 
/*     */     } else {
/*     */       
/* 153 */       throw new AppException("璇ヤ汉鍛樻病鏈夊眳姘戝尰鐤椾俊鎭?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\LowMarginalHouseholdsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
