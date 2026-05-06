/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.PersonNotInsuredChangeDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PersonNotInsuredChangeBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(PersonNotInsuredChangeDTO dto) throws AppException {
/*  21 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  23 */     Long aaz308 = null;
/*     */     try {
/*  25 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACN2");
/*  26 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*  30 */     if (!"2".equals(dto.getEac1361().trim())) {
/*  31 */       throw new AppException("濡傛灉瑕佸彇娑堜汉鍛樼殑涓嶅弬淇濆師鍥狅紝璇烽€夋嫨鏄?);
/*     */     }
/*  33 */     if (OpinionNotInsuredPerson(dto.getAac001())) {
/*  34 */       Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/*  35 */       queryAcn2.setLong("aac001", dto.getAac001().longValue());
/*  36 */       List<Acn2> acn2List = queryAcn2.list();
/*  37 */       if (acn2List.size() > 0) {
/*  38 */         Acn3 acn3 = new Acn3();
/*  39 */         CopyIgnoreProperty.copy(acn2List.get(0), acn3);
/*  40 */         acn3.setAaz308(aaz308);
/*  41 */         sess.save(acn3);
/*     */         
/*  43 */         ((Acn2)acn2List.get(0)).setEac136(null);
/*  44 */         sess.update(acn2List.get(0));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  52 */       Query queryAc43 = sess.createQuery("from Ac43 a where a.aac001=:aac001 and a.aae140='25' and a.eac002='0' and a.aae058>0");
/*  53 */       queryAc43.setLong("aac001", dto.getAac001().longValue());
/*  54 */       if (queryAc43.list().size() > 0) {
/*  55 */         Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='20' and a.aac031='1' ");
/*  56 */         queryAc20.setLong("aac001", dto.getAac001().longValue());
/*  57 */         if (queryAc20.list().size() <= 0) {
/*     */ 
/*     */           
/*  60 */           Query queryAc20_2 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140='25' and a.aac031='3' ");
/*  61 */           queryAc20_2.setLong("aac001", dto.getAac001().longValue());
/*  62 */           List<Ac20> ac20List = queryAc20_2.list();
/*  63 */           if (ac20List.size() > 0) {
/*  64 */             Ac24 ac24 = new Ac24();
/*  65 */             ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  66 */             ac24.setAaz308(aaz308);
/*  67 */             ac24.setEae001("AC20");
/*  68 */             ac24.setAae122("aaz308");
/*  69 */             ac24.setAae123(((Ac20)ac20List.get(0)).getAaz308().toString());
/*  70 */             ac24.setAae124(aaz308.toString());
/*  71 */             ac24.setAae121("浜哄憳鍙備繚闄╃鐧昏浜嬩欢ID");
/*  72 */             sess.save(ac24);
/*     */             
/*  74 */             Ac24 ac241 = new Ac24();
/*  75 */             ac241.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  76 */             ac241.setAaz308(aaz308);
/*  77 */             ac241.setEae001("");
/*  78 */             ac241.setAae122("aac031");
/*  79 */             ac241.setAae123(((Ac20)ac20List.get(0)).getAac031());
/*  80 */             ac241.setAae124("1");
/*  81 */             ac241.setAae121("涓汉缂磋垂鐘舵€?");
/*  82 */             sess.save(ac241);
/*     */             
/*  84 */             ((Ac20)ac20List.get(0)).setAaz308(aaz308);
/*  85 */             ((Ac20)ac20List.get(0)).setAac031("1");
/*  86 */             sess.update(ac20List.get(0));
/*     */           } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean OpinionNotInsuredPerson(Long aac001) throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 107 */     queryAcn2.setLong("aac001", aac001.longValue());
/* 108 */     List<Acn2> acn2List = queryAcn2.list();
/* 109 */     if (acn2List.size() > 0) {
/* 110 */       if (((Acn2)acn2List.get(0)).getEac136() == null)
/* 111 */         throw new AppException("璇ヤ汉鍛樹笉鏄悎浣滃尰鐤椾笉鍙備繚浜哄憳"); 
/* 112 */       if (((Acn2)acn2List.get(0)).getEac136() != null && "".equals(((Acn2)acn2List.get(0)).getEac136().trim())) {
/* 113 */         throw new AppException("璇ヤ汉鍛樹笉鏄悎浣滃尰鐤椾笉鍙備繚浜哄憳");
/*     */       }
/*     */     } else {
/* 116 */       throw new AppException("鑾峰彇鍚堜綔鍖荤枟淇℃伅鍑洪敊");
/*     */     } 
/*     */     
/* 119 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/* 120 */     queryAc20.setLong("aac001", aac001.longValue());
/* 121 */     List<Ac20> ac20List = queryAc20.list();
/* 122 */     if (ac20List.size() > 0) {
/* 123 */       if ("1".equals(((Ac20)ac20List.get(0)).getAac031())) {
/* 124 */         throw new AppException("璇ヤ汉鍛樺悎浣滃尰鐤楀凡鍙備繚浜?);
/*     */       }
/*     */     } else {
/* 127 */       throw new AppException("鑾峰彇浜哄憳鍙備繚淇℃伅鍑洪敊");
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 132 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\PersonNotInsuredChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
