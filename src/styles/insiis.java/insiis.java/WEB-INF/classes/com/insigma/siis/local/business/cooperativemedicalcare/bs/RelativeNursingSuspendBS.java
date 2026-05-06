/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac76;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingSuspend.RelativeNursingSuspendDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ public class RelativeNursingSuspendBS
/*     */   extends BSSupport
/*     */ {
/*     */   Ac76 ac76;
/*     */   
/*     */   public void checkdy(Long aac001) throws AppException {
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     List<Ac75> ac75list = sess.createQuery("from Ac75 where aac001=" + aac001 + " and aae100='1' " + 
/*  49 */         "and aae016='1' ").list();
/*  50 */     if (ac75list.size() < 1)
/*  51 */       throw new AppException("璇ヤ汉鍛樻湭鍔炵悊杩戜翰灞炴姢鐞嗗緟閬?); 
/*  52 */     if (ac75list.size() > 1) {
/*  53 */       throw new AppException("璇ヤ汉鍛樻湁澶氭潯閲嶅淇℃伅锛岃鑱旂郴绠＄悊鍛?);
/*     */     }
/*  55 */     List<Ac76> ac76list = sess.createQuery("from Ac76 where aac001=" + aac001 + " and aae016='1'").list();
/*  56 */     if (ac76list.size() > 0) {
/*  57 */       throw new AppException("璇ヤ汉鍛樿繎浜插睘寰呴亣宸茬粓姝?);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public Ac75 getdy(Long aac001) throws AppException {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     List<Ac75> ac75list = sess.createQuery("from Ac75 a where a.aac001=" + aac001 + " " + 
/*  65 */         " and a.aae100='1' and a.aae016='1' ")
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  70 */       .list();
/*  71 */     return ac75list.get(0);
/*     */   }
/*     */   
/*     */   public void save(RelativeNursingSuspendDTO dto) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     Ac20 ac20 = (Ac20)sess.createQuery("from Ac20 where aac001=" + dto.getAac001() + " and aac031='1' " + 
/*  77 */         " and  aae140='27'").uniqueResult();
/*  78 */     if (ac20 == null) {
/*  79 */       throw new AppException("璇ヤ汉鍛橀暱鎶ら櫓寰呴亣寮傚父");
/*     */     }
/*  81 */     SysCal syscal = new SysCal();
/*  82 */     Ac76 ac76 = new Ac76();
/*  83 */     BeanUtil.propertyCopy(dto, ac76);
/*  84 */     ac76.setAae002(syscal.getPyym());
/*  85 */     ac76.setAaz159(ac20.getAaz159());
/*  86 */     ac76.setEae003("27");
/*  87 */     ac76.setEac059("2701");
/*  88 */     ac76.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  89 */     ac76.setAae036(new Date());
/*  90 */     ac76.setAae016("0");
/*  91 */     ac76.setAaz308(dto.getAaz308());
/*  92 */     sess.save(ac76);
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  95 */     HBSession sess = HBUtil.getHBSession();
/*  96 */     this.ac76 = (Ac76)sess.load(Ac76.class, aaz308);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     this.ac76.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 103 */     this.ac76.setAae015(new Date());
/* 104 */     this.ac76.setAae016("1");
/* 105 */     sess.update(this.ac76);
/* 106 */     Ac60 ac60 = new Ac60();
/* 107 */     List<Ac60> ac60list = sess.createQuery("from Ac60 where aac001=" + this.ac76.getAac001() + " and eae003='27' and " + 
/* 108 */         " aae116='0' and to_char(sysdate,'yyyymm') between eae007 and nvl(eae008,209912)").list();
/* 109 */     if (ac60list.size() == 1)
/* 110 */     { ac60 = ac60list.get(0); }
/* 111 */     else { if (ac60list.size() > 0) {
/* 112 */         throw new AppException("璇ヤ汉鍛樿繎浜插睘鎶ょ悊寰呴亣澶氭潯");
/*     */       }
/* 114 */       throw new AppException("璇ヤ汉鍛樻湭浜彈杩戜翰灞炴姢鐞嗗緟閬?); }
/*     */     
/* 116 */     ac60.setAae116("1");
/* 117 */     sess.update(ac60);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingSuspendBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
