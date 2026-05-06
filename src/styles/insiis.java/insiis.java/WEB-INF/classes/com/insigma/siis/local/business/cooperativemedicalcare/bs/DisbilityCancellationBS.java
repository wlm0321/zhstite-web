/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acna;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acnb;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class DisbilityCancellationBS {
/*     */   private List<Ac31> ac31Lst;
/*     */   private Ac30 ac30;
/*     */   
/*     */   public Ac01 checkPelperExist(String aae135) {
/*  22 */     HBSession sess = HBUtil.getHBSession();
/*  23 */     Query query = sess.createQuery("from Ac01 where aae135=:aae135");
/*  24 */     query.setString("aae135", aae135);
/*  25 */     List<Ac01> li = query.list();
/*  26 */     if (li.size() > 0)
/*  27 */       return li.get(0); 
/*  28 */     return null;
/*     */   }
/*     */   public List<Acna> checkUnique(Long aac001) {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query query = sess.createQuery("from Acna where aac001=:aac001 and flag='1' and ald004='1'");
/*  33 */     query.setLong("aac001", aac001.longValue());
/*  34 */     List<Acna> li = query.list();
/*  35 */     sess.flush();
/*  36 */     return li;
/*     */   }
/*     */   public Ac01 checkPelperExist(Long aac001) {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     Query query = sess.createQuery("from Ac01 where aac001=:aac001 ");
/*  41 */     query.setLong("aac001", aac001.longValue());
/*  42 */     List<Ac01> li = query.list();
/*  43 */     sess.flush();
/*  44 */     if (li.size() > 0)
/*  45 */       return li.get(0); 
/*  46 */     return null;
/*     */   }
/*     */   public Acna checkDisbilityExist(Long aac001) {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     Query query = sess.createQuery("from Acna where aac001=:aac001 and flag=:falg and ald004='1'");
/*  51 */     query.setLong("aac001", aac001.longValue());
/*  52 */     query.setString("falg", "1");
/*  53 */     List<Acna> li = query.list();
/*  54 */     sess.flush();
/*  55 */     if (li.size() > 0)
/*  56 */       return li.get(0); 
/*  57 */     return null;
/*     */   }
/*     */   public Acna checkDisbilityExist1(Long aac001) {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query query = sess.createQuery("from Acna where aac001=:aac001 and ald004='1'");
/*  62 */     query.setLong("aac001", aac001.longValue());
/*     */     
/*  64 */     List<Acna> li = query.list();
/*  65 */     sess.flush();
/*  66 */     if (li.size() > 0)
/*  67 */       return li.get(0); 
/*  68 */     return null;
/*     */   }
/*     */   public Acna checkDisbilityExist(String ald001) {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     Query query = sess.createQuery("from Acna where ald001=:ald001 and flag=:flag and ald004='1'");
/*  73 */     query.setString("ald001", ald001);
/*  74 */     query.setString("flag", "1");
/*  75 */     List<Acna> li = query.list();
/*  76 */     sess.flush();
/*  77 */     if (li.size() > 0)
/*  78 */       return li.get(0); 
/*  79 */     return null;
/*     */   }
/*     */   public Acnb checkDisbilityState(Long aac001) {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     Query query = sess.createQuery("from Acnb where aac001=:aac001 ");
/*  84 */     query.setLong("aac001", aac001.longValue());
/*  85 */     List<Acnb> li = query.list();
/*  86 */     sess.flush();
/*  87 */     if (li.size() > 0)
/*  88 */       return li.get(0); 
/*  89 */     return null;
/*     */   }
/*     */   public void cancellationDisbility(Acnb acnb) {
/*  92 */     HBSession sess = HBUtil.getHBSession();
/*  93 */     SQLQuery sQLQuery1 = sess.createSQLQuery("update Acna set flag='0' where aac001=:aac001 and ald004='1'");
/*  94 */     sQLQuery1.setLong("aac001", acnb.getAac001().longValue());
/*  95 */     sQLQuery1.executeUpdate();
/*  96 */     sess.save(acnb);
/*  97 */     SQLQuery sQLQuery2 = sess.createSQLQuery("update Acn2 set eac134='01' where aac001=:aac001 ");
/*  98 */     sQLQuery2.setLong("aac001", acnb.getAac001().longValue());
/*  99 */     sQLQuery2.executeUpdate();
/* 100 */     sess.flush();
/*     */   }
/*     */   public void audit() throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/* 104 */     Long aac001 = this.ac30.getAac001();
/* 105 */     Long aaz308 = this.ac30.getAaz308();
/* 106 */     Ac01DTO ac01dto = new Ac01DTO();
/* 107 */     Ac01 ac01 = (Ac01)sess.get(Ac01.class, aac001);
/* 108 */     if (ac01 == null)
/* 109 */       throw new AppException("鏈壘鍒拌浜哄憳锛?); 
/* 110 */     CopyEventBeanExtends.copy(ac01, ac01dto);
/* 111 */     ac01dto = (Ac01DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ac31Lst, ac01dto, "aae122", "aae124");
/* 112 */     CopyEventBeanExtends.copy(ac01dto, ac01);
/* 113 */     sess.update(ac01);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\DisbilityCancellationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
