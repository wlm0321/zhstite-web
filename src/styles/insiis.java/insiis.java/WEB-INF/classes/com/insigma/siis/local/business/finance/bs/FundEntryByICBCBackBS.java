/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundEntryByICBCDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Adi1;
/*     */ import com.insigma.siis.local.business.finance.entity.Adi2;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class FundEntryByICBCBackBS
/*     */   implements IEvent
/*     */ {
/*     */   private Long aaz002;
/*     */   private FundEntryByICBCDTO dto;
/*     */   private Long aaz308;
/*     */   
/*     */   public FundEntryByICBCDTO getFundEntryByICBCB(String ead184) throws AppException {
/*  36 */     FundEntryByICBCDTO dto = new FundEntryByICBCDTO();
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     Query query = sess.createQuery("from Adi1 a where a.ead184=:ead184");
/*  39 */     query.setString("ead184", ead184);
/*  40 */     List<Adi1> list = query.list();
/*  41 */     if (list.isEmpty()) {
/*  42 */       throw new AppException("鏈壘鍒版暟鎹紒");
/*     */     }
/*  44 */     Adi1 adi1 = list.get(0);
/*  45 */     if (!adi1.getEaz109().equals("1")) {
/*  46 */       throw new AppException("璇ユ暟鎹湭鍒拌处锛屼笉鐢ㄨ繘琛屽洖閫€锛?);
/*     */     }
/*  48 */     BeanUtil.propertyCopy(adi1, dto);
/*  49 */     return dto;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  53 */     this.aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "ADI2");
/*  54 */     Adi2 adi2 = new Adi2();
/*  55 */     adi2.setAaz002(this.aaz002);
/*  56 */     adi2.setAaz308(this.aaz308);
/*  57 */     adi2.setEad001(this.dto.getEad001());
/*  58 */     adi2.setEad184(this.dto.getEad184());
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     sess.save(adi2);
/*  61 */     return null;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  64 */     this.aaz308 = aaz308;
/*     */   }
/*     */   public void audit() throws AppException {
/*  67 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  70 */       CallableStatement proc = sess.connection().prepareCall(
/*  71 */           "{call Sbp_Finance.p_Fundentry_Bank_RollBack(?,?,?,?)}");
/*  72 */       proc.setLong(1, this.aaz308.longValue());
/*  73 */       proc.setString(2, aae011);
/*  74 */       proc.registerOutParameter(3, 4);
/*  75 */       proc.registerOutParameter(4, 12);
/*  76 */       proc.execute();
/*  77 */       int return_ret = proc.getInt(3);
/*  78 */       String return_msg = proc.getString(4);
/*  79 */       proc.close();
/*  80 */       if (return_ret == -1) {
/*  81 */         throw new AppException(return_msg);
/*     */       }
/*  83 */     } catch (Exception e) {
/*  84 */       throw new AppException("璋冪敤瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public FundEntryByICBCDTO getDto() {
/*  89 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(FundEntryByICBCDTO dto) {
/*  93 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public Long getAaz002() {
/*  97 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 101 */     this.aaz002 = aaz002;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FundEntryByICBCBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
