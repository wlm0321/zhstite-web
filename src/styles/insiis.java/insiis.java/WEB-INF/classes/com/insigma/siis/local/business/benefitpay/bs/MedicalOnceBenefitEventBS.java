/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.MedicalOnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic15;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class MedicalOnceBenefitEventBS extends OnceBenefitEventBS {
/*     */   MedicalOnceBenefitDTO medicalOnceBenefitDTO;
/*     */   
/*     */   public MedicalOnceBenefitDTO getMedicalOnceBenefitDTO() {
/*  21 */     return this.medicalOnceBenefitDTO;
/*     */   }
/*     */   
/*     */   public void setMedicalOnceBenefitDTO(MedicalOnceBenefitDTO medicalOnceBenefitDTO) {
/*  25 */     this.medicalOnceBenefitDTO = medicalOnceBenefitDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  31 */     if (this.medicalOnceBenefitDTO.getAaz002() == null) {
/*  32 */       throw new AppException("鏃犳棩蹇桰D浼犲叆锛?);
/*     */     }
/*     */     
/*  35 */     if (this.medicalOnceBenefitDTO.getList() == null || this.medicalOnceBenefitDTO.getList().size() == 0) {
/*  36 */       throw new AppException("鏃犻渶瑕佸彂鏀剧殑浜哄憳锛?);
/*     */     }
/*     */     
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     SysCal syscal = new SysCal();
/*  41 */     Long aae002 = syscal.getPyym();
/*     */     
/*  43 */     for (MedicalOnceBenefitItemDTO dto : this.medicalOnceBenefitDTO.getList()) {
/*     */       
/*  45 */       Long aaz308 = BusinessLogBS.initializeBusEvent(this.medicalOnceBenefitDTO.getAaz002(), "IC15");
/*  46 */       this.items = new ArrayList();
/*     */       
/*  48 */       Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/*  49 */       ac60Query.setLong("aac001", dto.getAac001().longValue());
/*  50 */       List<Ac60> ac60Lst = ac60Query.list();
/*  51 */       if (ac60Lst.isEmpty() || ac60Lst.size() > 1) {
/*  52 */         throw new AppException("璇ヤ汉鍛樼殑鍏昏€佸畾鏈熷緟閬囨。妗堟暟鎹湁璇紒");
/*     */       }
/*     */       
/*  55 */       Ac60 ac60 = ac60Lst.get(0);
/*  56 */       Ic15 ic15 = new Ic15();
/*  57 */       ic15.setAaz308(aaz308);
/*  58 */       ic15.setAaz002(this.medicalOnceBenefitDTO.getAaz002());
/*  59 */       ic15.setAae002(aae002);
/*  60 */       ic15.setAac001(dto.getAac001());
/*  61 */       ic15.setAaa036(dto.getAaa036());
/*     */       
/*  63 */       if (dto.getAaa036().equals("101332") && ac60.getId().getEae003().equals("11")) {
/*  64 */         ic15.setAaa036("111332");
/*     */       }
/*  66 */       if (dto.getAaa036().equals("101449") && ac60.getId().getEae003().equals("11")) {
/*  67 */         ic15.setAaa036("111449");
/*     */       }
/*     */       
/*  70 */       ic15.setEac046(dto.getEac046());
/*  71 */       ic15.setAaa111(dto.getAaa111());
/*  72 */       ic15.setAae100("0");
/*  73 */       sess.save(ic15);
/*     */     } 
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
/* 114 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\MedicalOnceBenefitEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
