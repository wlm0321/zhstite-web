/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveQueryDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.unemployment.bs.VirtualPaymentDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VirtualPaymentBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   VirtualPaymentDTO dto;
/*     */   
/*     */   public VirtualPaymentDTO getDto() {
/*  28 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(VirtualPaymentDTO dto) {
/*  32 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public Long queryPerson(Long aac001) throws AppException {
/*  36 */     PeopleInsuranceDTO personelDto = (new PersonnelCollectBS()).getPersonInsureInfoByStatus(aac001, "50");
/*  37 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  53 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*  54 */     Long aae041 = this.dto.getAae041();
/*  55 */     Long aae042 = this.dto.getAae042();
/*     */ 
/*     */     
/*  58 */     while (aae041.longValue() <= aae042.longValue()) {
/*  59 */       Ac43 ac43Dto = new Ac43();
/*  60 */       Long aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  61 */       ac43Dto.setAaz223(aaz223);
/*  62 */       ac43Dto.setEaz058(Long.valueOf(0L));
/*  63 */       ac43Dto.setEaz035(Long.valueOf(0L));
/*  64 */       ac43Dto.setAae002(aae041);
/*  65 */       ac43Dto.setAae003(aae041);
/*  66 */       ac43Dto.setAab033("2");
/*  67 */       ac43Dto.setAac001(this.dto.getAac001());
/*  68 */       ac43Dto.setAaz001(this.dto.getAaz001());
/*  69 */       ac43Dto.setAae140("50");
/*  70 */       ac43Dto.setEzd001("00");
/*  71 */       ac43Dto.setEac002("0");
/*  72 */       ac43Dto.setEac003(Long.valueOf(1L));
/*  73 */       ac43Dto.setAic020(new Double(0.0D));
/*  74 */       ac43Dto.setAae020(new Double(0.0D));
/*  75 */       ac43Dto.setAae021(new Double(0.0D));
/*  76 */       ac43Dto.setAae022(new Double(0.0D));
/*  77 */       ac43Dto.setAae023(new Double(0.0D));
/*  78 */       ac43Dto.setAae024(Double.valueOf(0.0D));
/*  79 */       ac43Dto.setAae025(Double.valueOf(0.0D));
/*  80 */       ac43Dto.setAae026(Double.valueOf(0.0D));
/*  81 */       ac43Dto.setAae027(Double.valueOf(0.0D));
/*  82 */       ac43Dto.setAae028(Double.valueOf(0.0D));
/*  83 */       ac43Dto.setAae029(Double.valueOf(0.0D));
/*  84 */       ac43Dto.setAaa121("J10017");
/*     */ 
/*     */       
/*  87 */       Query query_ac02 = HBUtil.getHBSession().createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 ");
/*  88 */       query_ac02.setLong("aac001", this.dto.getAac001().longValue());
/*  89 */       query_ac02.setString("aae140", "50");
/*  90 */       List<Ac20> list = query_ac02.list();
/*  91 */       Ac20 ac20 = list.get(0);
/*     */       
/*  93 */       ac43Dto.setAaz157(ac20.getAaz157());
/*  94 */       ac43Dto.setAaz159(ac20.getAaz159());
/*  95 */       ac43Dto.setAaz289(new Long(5001L));
/*  96 */       ac43Dto.setAaz308(this.dto.getAaz308());
/*  97 */       ac43Dto.setAae078("1");
/*  98 */       ac43Dto.setAae079(DateUtil.stringToDate(String.valueOf(aae041.toString()) + "01", "yyyyMMdd"));
/*  99 */       ac43Dto.setAae058(Double.valueOf(0.0D));
/* 100 */       ac43Dto.setAae017("0");
/* 101 */       ArchiveQueryDTO aqdto = personInsureBs.getInsureCollectInfo(this.dto.getAac001(), "50", aae041, aae041, null, null, "0");
/* 102 */       if (aqdto.getAc43Lst() != null && aqdto.getAc43Lst().size() > 0) {
/* 103 */         throw new AppException("璇ヤ汉鍛樺湪" + aae041 + "宸插瓨鍦ㄧ即璐硅褰曪紒");
/*     */       }
/* 105 */       sess.save(ac43Dto);
/* 106 */       aae041 = Long.valueOf(DateUtil.addMonths(aae041.intValue(), 1));
/*     */     } 
/* 108 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\VirtualPaymentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
