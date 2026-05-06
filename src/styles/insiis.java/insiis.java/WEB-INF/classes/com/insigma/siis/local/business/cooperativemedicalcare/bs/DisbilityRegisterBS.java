/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityCancellationBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.DisbilityRegisterAndPersonDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acna;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acp2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DisbilityRegisterBS
/*     */ {
/*     */   public String save(Acna acna, Acn2 acn2, Ac01 ac01) throws AppException {
/*  26 */     DisbilityCancellationBS dcbs = new DisbilityCancellationBS();
/*  27 */     List<Acna> li = dcbs.checkUnique(ac01.getAac001());
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  30 */     if (dcbs.checkPelperExist(ac01.getAac001()) == null) {
/*  31 */       sess.saveOrUpdate(ac01);
/*     */     }
/*  33 */     if (li.size() < 1) {
/*  34 */       if (dcbs.checkDisbilityExist(acna.getAld001()) == null)
/*  35 */       { sess.save(acna); }
/*  36 */       else { return "璇ョぞ淇濈紪鍙峰凡瀛樺湪"; } 
/*  37 */     } else if (li.size() == 1) {
/*     */       
/*  39 */       if (dcbs.checkDisbilityExist(acna.getAld001()) == null) {
/*  40 */         return "璇疯緭鍏ョぞ淇濈紪鍙?;
/*     */       }
/*  42 */       CopyIgnoreProperty.copy(acna, li.get(0));
/*     */       
/*  44 */       sess.saveOrUpdate(li.get(0));
/*     */     } else {
/*     */       
/*  47 */       return "璇ヤ汉鍛樺凡鏄畫鐤剧姸鎬?涓嶈兘澧炲姞娈嬬柧鐘舵€?;
/*  48 */     }  sess.saveOrUpdate(acn2);
/*  49 */     sess.flush();
/*  50 */     return "淇濆瓨鎴愬姛";
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     Query query = sess.createQuery("from Aa50 where aaz002=:aaz002");
/*  55 */     query.setLong("aaz002", aaz002.longValue());
/*  56 */     List<Aa50> li_aaz308 = query.list();
/*     */     
/*  58 */     if (li_aaz308.size() > 0) {
/*  59 */       for (int i = 0; i < li_aaz308.size(); i++) {
/*  60 */         query = sess.createQuery("from Acna where aaz308=:aaz308");
/*  61 */         query.setLong("aaz308", ((Aa50)li_aaz308.get(i)).getAaz308().longValue());
/*  62 */         List<Acna> li_acna = query.list();
/*  63 */         query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  64 */         query.setLong("aac001", ((Acna)li_acna.get(0)).getAac001().longValue());
/*  65 */         ((Acna)li_acna.get(0)).setAld004("1");
/*  66 */         ((Acna)li_acna.get(0)).setFlag("1");
/*  67 */         List<Ac01> li_ac01 = query.list();
/*  68 */         List<Acn3> li_acn3 = sess.createQuery("from Acn3 where aaz308=" + ((Aa50)li_aaz308.get(i)).getAaz308()).list();
/*  69 */         List<Acp2> li_acp2 = sess.createQuery("from Acp2 where aac001=" + ((Acna)li_acna.get(0)).getAac001() + " and aae100='1' and eac134='02'").list();
/*  70 */         List<Acn2> li_acn2 = sess.createQuery("from Acn2 where aac001=" + ((Acna)li_acna.get(0)).getAac001()).list();
/*  71 */         query = sess.createQuery("from Ac20 where aac001=" + ((Acna)li_acna.get(0)).getAac001() + " and aae140='25'");
/*  72 */         List<Ac20> li_ac20 = query.list();
/*  73 */         if (li_ac20.size() > 0) {
/*  74 */           ((Ac20)li_ac20.get(0)).setAaz289(Long.valueOf(2504L));
/*  75 */           sess.update(li_ac20.get(0));
/*     */         } 
/*     */         
/*  78 */         Acp2 acp2 = null;
/*  79 */         if (li_acp2.size() > 0) {
/*  80 */           acp2 = li_acp2.get(0);
/*     */         } else {
/*  82 */           acp2 = new Acp2();
/*  83 */           CopyIgnoreProperty.copy(li_acna.get(0), acp2);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/*  88 */         Acn3 acn3 = null;
/*  89 */         if (li_acn3.size() > 0) {
/*  90 */           acn3 = li_acn3.get(0);
/*  91 */           acn3.setEac134("02");
/*     */         } else {
/*  93 */           acn3 = new Acn3();
/*  94 */           CopyIgnoreProperty.copy(li_acn2.get(0), acn3);
/*     */         } 
/*  96 */         acn3.setAaz308(((Aa50)li_aaz308.get(i)).getAaz308());
/*  97 */         acp2.setAae100("1");
/*  98 */         acp2.setEac181("05");
/*  99 */         acp2.setEac182("1");
/* 100 */         sess.saveOrUpdate(acp2);
/* 101 */         sess.saveOrUpdate(acn3);
/*     */         
/* 103 */         sess.update(li_acna.get(0));
/*     */       } 
/* 105 */       sess.flush();
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Acna> checkUnique(Long aac001) {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     Query query = sess.createQuery("from Acna where aac001=:aac001 and flag='1'");
/* 112 */     query.setLong("aac001", aac001.longValue());
/* 113 */     List<Acna> li = query.list();
/* 114 */     sess.flush();
/* 115 */     return li;
/*     */   }
/*     */   public DisbilityRegisterAndPersonDTO seleOneAllInfo(Long aac001) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 120 */     String hql1 = "from Ac01 where aac001=:aac001";
/* 121 */     String hql2 = "from Acn2 where aac001=:aac001";
/* 122 */     String hql3 = "from Acna where aac001=:aac001 and flag='1'";
/* 123 */     Query query1 = sess.createQuery(hql1);
/* 124 */     Query query2 = sess.createQuery(hql2);
/* 125 */     Query query3 = sess.createQuery(hql3);
/* 126 */     query1.setLong("aac001", aac001.longValue());
/* 127 */     query2.setLong("aac001", aac001.longValue());
/* 128 */     query3.setLong("aac001", aac001.longValue());
/*     */     
/* 130 */     List<Ac01> list1 = query1.list();
/* 131 */     List<Acn2> list2 = query2.list();
/* 132 */     List<Acna> list3 = query3.list();
/* 133 */     DisbilityRegisterAndPersonDTO drapd = new DisbilityRegisterAndPersonDTO();
/* 134 */     for (int i = 0; i < list3.size(); i++) {
/* 135 */       if (((Acna)list3.get(i)).getAld004().equals("0")) {
/* 136 */         throw new AppException("璇ヤ汉鍛樺瓨鍦ㄦ畫鐤句汉淇℃伅鐧昏涓氬姟鏈鏍革紒");
/*     */       }
/*     */     } 
/* 139 */     if (list1.size() > 0) {
/*     */       try {
/* 141 */         CopyIgnoreProperty.copy(list1.get(0), drapd);
/* 142 */         if (list2.size() > 0) {
/* 143 */           CopyIgnoreProperty.copy(list2.get(0), drapd);
/*     */         }
/* 145 */         if (list3.size() > 0) {
/* 146 */           CopyIgnoreProperty.copy(list3.get(0), drapd);
/*     */         }
/* 148 */       } catch (Exception e) {
/* 149 */         throw new AppException("澶嶅埗灞炴€уけ璐?, e);
/*     */       } 
/*     */     }
/* 152 */     sess.flush();
/* 153 */     return drapd;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\DisbilityRegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
