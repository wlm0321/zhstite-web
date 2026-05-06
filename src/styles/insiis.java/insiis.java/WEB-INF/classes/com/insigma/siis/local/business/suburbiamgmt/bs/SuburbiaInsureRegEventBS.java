/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.entity.Act1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class SuburbiaInsureRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private LandlessInsureRegDTO insregDTO;
/*     */   private Act1 act1;
/*     */   
/*     */   public String save() throws AppException {
/*  52 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  53 */     eventDto.setAaz002(this.insregDTO.getSno());
/*  54 */     eventDto.setAaz309("ACT1");
/*  55 */     Long aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  56 */     this.insregDTO.setAaz308(aaz308);
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     String eac001 = null;
/*  59 */     if (this.insregDTO.getAac001() == null || this.insregDTO.getAac001().longValue() == 0L) {
/*  60 */       Ac01 ac01 = new Ac01();
/*  61 */       BeanUtil.propertyCopy(this.insregDTO, ac01);
/*  62 */       ac01.setAaa029("1");
/*  63 */       ac01.setAac009("0");
/*  64 */       ac01.setAac012("0");
/*  65 */       Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  66 */       eac001 = HBUtil.getSequence("SQ_EAC001");
/*  67 */       ac01.setAac001(aac001);
/*  68 */       ac01.setEac001(eac001);
/*  69 */       ac01.setAac007(Long.valueOf(19000101L));
/*  70 */       this.insregDTO.setAac001(aac001);
/*  71 */       sess.save(ac01);
/*     */     } else {
/*     */       
/*  74 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, this.insregDTO.getAac001());
/*  75 */       ac01.setAae005(this.insregDTO.getAae005());
/*  76 */       ac01.setAae006(this.insregDTO.getAae006());
/*  77 */       ac01.setAae007(this.insregDTO.getAae007());
/*  78 */       ac01.setAae013(this.insregDTO.getAae013());
/*  79 */       sess.update(ac01);
/*     */     } 
/*  81 */     Act1 act1 = new Act1();
/*  82 */     BeanUtil.propertyCopy(this.insregDTO, act1);
/*  83 */     act1.setAaa029("1");
/*  84 */     act1.setAae140("12");
/*     */ 
/*     */ 
/*     */     
/*  88 */     sess.save(act1);
/*  89 */     return eac001;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     this.act1 = (Act1)sess.load(Act1.class, aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Ac02 ac02 = new Ac02();
/* 104 */     ac02.setAac001(this.act1.getAac001());
/* 105 */     ac02.setAae140(this.act1.getAae140());
/* 106 */     ac02.setAac033(this.act1.getAac033());
/*     */     
/* 108 */     ac02.setEac070("0");
/* 109 */     ac02.setAac008("1");
/* 110 */     ac02.setAaz308(this.act1.getAaz308());
/* 111 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 112 */     ac02.setAaz159(aaz159);
/* 113 */     sess.save(ac02);
/*     */     
/* 115 */     Ac20 ac20 = new Ac20();
/* 116 */     ac20.setAaz001(this.act1.getAaz001());
/* 117 */     ac20.setAac001(this.act1.getAac001());
/* 118 */     ac20.setAae140(this.act1.getAae140());
/* 119 */     ac20.setAaz289(this.act1.getAaz289());
/*     */     
/* 121 */     ac20.setAab033("3");
/* 122 */     ac20.setAae030(this.act1.getAac033());
/* 123 */     LandlessInsureRegBS bs = new LandlessInsureRegBS();
/* 124 */     Double aae041 = bs.getCollectionPara(this.act1.getAaz289());
/*     */ 
/*     */     
/* 127 */     ac20.setAac031("1");
/* 128 */     ac20.setAaz159(aaz159);
/* 129 */     ac20.setAaz308(this.act1.getAaz308());
/* 130 */     SysCal s = new SysCal();
/* 131 */     ac20.setAae036(s.getSysdate());
/* 132 */     Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/* 133 */     ac20.setAaz157(aaz157);
/* 134 */     sess.save(ac20);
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
/*     */   public LandlessInsureRegDTO getInsregDTO() {
/* 266 */     return this.insregDTO;
/*     */   }
/*     */   public void setInsregDTO(LandlessInsureRegDTO insregDTO) {
/* 269 */     this.insregDTO = insregDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkSuburbiaReg(String aae135) throws AppException {
/* 279 */     HBSession sess = HBUtil.getHBSession();
/* 280 */     Query query = sess.createQuery("from Act1 a where a.aae135=:aae135 and a.aae140=:aae140");
/* 281 */     query.setString("aae135", aae135);
/* 282 */     query.setString("aae140", "12");
/* 283 */     if (query.list().size() > 0) {
/* 284 */       throw new AppException("璇ヤ汉鍛樺凡鐢宠鍙備繚鍩庝埂灞呮皯鍏昏€侊紒");
/*     */     }
/* 286 */     return Boolean.valueOf(false);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\SuburbiaInsureRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
