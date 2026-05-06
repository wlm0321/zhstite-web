/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.finance.bs.CCBSrevice;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad77;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad78;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PerCCBBankAccountBS
/*     */   implements IEvent
/*     */ {
/*     */   private PerBankAccountDTO dto;
/*     */   private Long aaz308;
/*     */   
/*     */   public PerBankAccountDTO getDto() {
/*  27 */     return this.dto;
/*     */   }
/*     */   public void setDto(PerBankAccountDTO dto) {
/*  30 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPerCCBAccount(Long aac001) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     Query query = sess.createQuery(" from Ad77 a where a.aac001=:aac001");
/*  42 */     query.setLong("aac001", aac001.longValue());
/*  43 */     List<Ad77> list = query.list();
/*  44 */     if (list.isEmpty()) {
/*  45 */       return null;
/*     */     }
/*     */     
/*  48 */     Ad77 ad77 = list.get(0);
/*  49 */     PerBankAccountDTO dto = new PerBankAccountDTO();
/*  50 */     dto.setAaa082(ad77.getAaa082());
/*  51 */     dto.setAac001(ad77.getAac001());
/*  52 */     dto.setAae008(ad77.getAae008());
/*  53 */     dto.setAae136(ad77.getAae136());
/*  54 */     dto.setAae009(ad77.getAae009());
/*  55 */     dto.setAae010(ad77.getAae010());
/*  56 */     dto.setAaz304(ad77.getAaz304());
/*  57 */     return dto;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  61 */     Ad78 ad78 = new Ad78();
/*  62 */     BeanUtil.propertyCopy(this.dto, ad78);
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     sess.save(ad78);
/*  65 */     return null;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  68 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public void audit() throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     Ad78 ad78 = (Ad78)sess.load(Ad78.class, this.aaz308);
/*  73 */     StringBuffer ead184 = new StringBuffer();
/*  74 */     ead184.append("120");
/*  75 */     SimpleDateFormat sdf = new SimpleDateFormat("", Locale.SIMPLIFIED_CHINESE);
/*  76 */     sdf.applyPattern("yyyyMMddHHmmss");
/*  77 */     String time = sdf.format(new Date());
/*  78 */     ead184.append(time);
/*  79 */     String rand1 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/*  80 */     ead184.append(rand1);
/*  81 */     String rand2 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/*  82 */     ead184.append(rand2);
/*  83 */     String rand3 = String.valueOf(Math.random() * 10.0D).substring(0, 1);
/*  84 */     ead184.append(rand3);
/*  85 */     ad78.setEad184(ead184.toString());
/*  86 */     Long aaz304 = Long.valueOf(0L);
/*  87 */     if (ead184.length() != 20) {
/*  88 */       throw new AppException("鍙楃悊鍙风敓鎴愪綅鏁版湁璇紒");
/*     */     }
/*  90 */     if (ad78.getAaz304().longValue() == 0L) {
/*  91 */       Ad77 ad77in = new Ad77();
/*  92 */       BeanUtil.propertyCopy(ad78, ad77in);
/*  93 */       aaz304 = Long.valueOf(HBUtil.getSequence("SQ_AAZ304"));
/*  94 */       ad77in.setAaz304(aaz304);
/*  95 */       sess.save(ad77in);
/*     */     } else {
/*  97 */       Ad77 ad77update = (Ad77)sess.load(Ad77.class, ad78.getAaz304());
/*  98 */       BeanUtil.propertyCopy(ad78, ad77update);
/*  99 */       aaz304 = ad77update.getAaz304();
/* 100 */       sess.update(ad77update);
/*     */     } 
/* 102 */     sess.flush();
/* 103 */     CCBSrevice.sCCB03(aaz304);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\PerCCBBankAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
