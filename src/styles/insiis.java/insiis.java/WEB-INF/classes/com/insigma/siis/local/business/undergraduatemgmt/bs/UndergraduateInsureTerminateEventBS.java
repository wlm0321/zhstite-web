/*     */ package WEB.com.insigma.siis.local.business.undergraduatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa03;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.undergraduatemgmt.bs.UndergraduateInsureDTO;
/*     */ import com.insigma.siis.local.business.undergraduatemgmt.entity.Ac85;
/*     */ import com.insigma.siis.local.business.undergraduatemgmt.entity.Ac86;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UndergraduateInsureTerminateEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private UndergraduateInsureDTO dto;
/*     */   private Ac86 ac86;
/*     */   
/*     */   public Object save() throws AppException {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     Ac86 ac86 = new Ac86();
/*  29 */     BeanUtil.propertyCopy(this.dto, ac86);
/*  30 */     sess.save(ac86);
/*  31 */     return null;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  34 */     this.ac86 = (Ac86)HBUtil.getHBSession().load(Ac86.class, aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.ac86.getAaz159());
/*  42 */     ac02.setAac008("4");
/*     */     
/*  44 */     sess.update(ac02);
/*  45 */     Query query = sess.createQuery("from Aa03 a where a.eaa024=:eaa024 and a.aae001=:aae001");
/*  46 */     query.setString("eaa024", "20");
/*  47 */     query.setLong("aae001", this.ac86.getAae001().longValue());
/*  48 */     List<Aa03> listAa03 = query.list();
/*  49 */     if (listAa03.size() <= 0) {
/*  50 */       throw new AppException("鏈彇鍒板勾搴﹀弬鏁?);
/*     */     }
/*  52 */     Aa03 aa03 = listAa03.get(0);
/*  53 */     Long aae030 = Long.valueOf(aa03.getAae041().longValue() * 100L + 1L);
/*  54 */     Long aae031 = Long.valueOf(aa03.getAae042().longValue() * 100L + 30L);
/*  55 */     query = sess.createQuery("from Kc51 a where a.aac001=:aac001 and a.eae020=:eae020 and a.aae030=:aae030 and a.aae031=:aae031 and a.aae100='1'");
/*     */     
/*  57 */     query.setLong("aac001", this.ac86.getAac001().longValue());
/*  58 */     query.setString("eae020", "27");
/*  59 */     query.setLong("aae030", aae030.longValue());
/*  60 */     query.setLong("aae031", aae031.longValue());
/*  61 */     List<Kc51> list_Kc51 = query.list();
/*  62 */     if (list_Kc51.isEmpty()) {
/*  63 */       throw new AppException("鏈壘鍒颁汉鍛樺緟閬囦韩鍙椾俊鎭?);
/*     */     }
/*  65 */     Kc51 kc51 = list_Kc51.get(0);
/*  66 */     kc51.setAae031(this.ac86.getAae035());
/*  67 */     sess.update(kc51);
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
/*     */   public UndergraduateInsureDTO getInsureInfo(Long aac001, Long aae001) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Query query = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140='27'");
/*  81 */     query.setLong("aac001", aac001.longValue());
/*  82 */     List<Ac02> list = query.list();
/*  83 */     if (list.isEmpty()) {
/*  84 */       throw new AppException("鏈壘鍒拌浜哄憳鍙備繚淇℃伅锛?);
/*     */     }
/*  86 */     Ac02 ac02 = list.get(0);
/*     */     
/*  88 */     Ac01 ac01 = (Ac01)sess.load(Ac01.class, aac001);
/*  89 */     query = sess.createQuery("from Ac85 a where a.aae135=:aae135 and a.aae001=:aae001");
/*  90 */     query.setString("aae135", ac01.getAae135());
/*  91 */     query.setLong("aae001", aae001.longValue());
/*  92 */     List<Ac85> list_Ac85 = query.list();
/*  93 */     if (list_Ac85.isEmpty()) {
/*  94 */       throw new AppException("鏈壘鍒板ぇ瀛︾敓骞村害妗ｆ锛?);
/*     */     }
/*  96 */     Ac85 ac85 = list_Ac85.get(0);
/*  97 */     UndergraduateInsureDTO dto = new UndergraduateInsureDTO();
/*  98 */     dto.setAac001(aac001);
/*  99 */     dto.setAae001(aae001);
/* 100 */     dto.setAaz159(ac02.getAaz159());
/* 101 */     BeanUtil.propertyCopy(ac85, dto);
/* 102 */     return dto;
/*     */   }
/*     */   public UndergraduateInsureDTO getDto() {
/* 105 */     return this.dto;
/*     */   }
/*     */   public void setDto(UndergraduateInsureDTO dto) {
/* 108 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\undergraduatemgmt\bs\UndergraduateInsureTerminateEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
