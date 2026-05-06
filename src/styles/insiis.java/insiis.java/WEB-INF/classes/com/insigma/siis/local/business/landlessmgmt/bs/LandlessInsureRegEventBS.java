/*     */ package WEB.com.insigma.siis.local.business.landlessmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegDTO;
/*     */ import com.insigma.siis.local.business.landlessmgmt.entity.Act1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class LandlessInsureRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private LandlessInsureRegDTO insregDTO;
/*     */   private Act1 act1;
/*     */   
/*     */   public String save() throws AppException {
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     String eac001 = null;
/*  41 */     if (this.insregDTO.getAac001() == null || this.insregDTO.getAac001().longValue() == 0L) {
/*  42 */       Ac01 ac01 = new Ac01();
/*  43 */       BeanUtil.propertyCopy(this.insregDTO, ac01);
/*  44 */       ac01.setAaa029("1");
/*  45 */       ac01.setAac009("0");
/*  46 */       ac01.setAac012("0");
/*  47 */       Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  48 */       eac001 = HBUtil.getSequence("SQ_EAC001");
/*  49 */       ac01.setAac001(aac001);
/*  50 */       ac01.setEac001(eac001);
/*  51 */       ac01.setAac007(Long.valueOf(19000101L));
/*  52 */       this.insregDTO.setAac001(aac001);
/*  53 */       sess.save(ac01);
/*     */     } else {
/*     */       
/*  56 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, this.insregDTO.getAac001());
/*  57 */       ac01.setAae005(this.insregDTO.getAae005());
/*  58 */       ac01.setAae006(this.insregDTO.getAae006());
/*  59 */       ac01.setAae007(this.insregDTO.getAae007());
/*  60 */       ac01.setAae013(this.insregDTO.getAae013());
/*  61 */       sess.update(ac01);
/*     */     } 
/*  63 */     Act1 act1 = new Act1();
/*  64 */     BeanUtil.propertyCopy(this.insregDTO, act1);
/*  65 */     act1.setAaa029("1");
/*  66 */     act1.setAae140("13");
/*  67 */     sess.save(act1);
/*  68 */     return eac001;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     this.act1 = (Act1)sess.load(Act1.class, aaz308);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     Ac02 ac02 = new Ac02();
/*  78 */     ac02.setAac001(this.act1.getAac001());
/*  79 */     ac02.setAae140(this.act1.getAae140());
/*  80 */     ac02.setAac033(this.act1.getAac033());
/*     */     
/*  82 */     ac02.setEac070("0");
/*  83 */     ac02.setAac008("1");
/*  84 */     ac02.setAaz308(this.act1.getAaz308());
/*  85 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  86 */     ac02.setAaz159(aaz159);
/*  87 */     sess.save(ac02);
/*     */     
/*  89 */     Ac20 ac20 = new Ac20();
/*  90 */     ac20.setAaz001(this.act1.getAaz001());
/*  91 */     ac20.setAac001(this.act1.getAac001());
/*  92 */     ac20.setAae140(this.act1.getAae140());
/*  93 */     ac20.setAaz289(this.act1.getAaz289());
/*  94 */     ac20.setAab033("3");
/*  95 */     ac20.setAae030(this.act1.getAac033());
/*  96 */     LandlessInsureRegBS bs = new LandlessInsureRegBS();
/*  97 */     Double aae041 = bs.getCollectionPara(this.act1.getAaz289());
/*     */ 
/*     */     
/* 100 */     ac20.setAac031("1");
/* 101 */     ac20.setAaz159(aaz159);
/* 102 */     ac20.setAaz308(this.act1.getAaz308());
/* 103 */     SysCal s = new SysCal();
/* 104 */     ac20.setAae036(s.getSysdate());
/* 105 */     Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/* 106 */     ac20.setAaz157(aaz157);
/* 107 */     sess.save(ac20);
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
/*     */   public LandlessInsureRegDTO getInsregDTO() {
/* 233 */     return this.insregDTO;
/*     */   }
/*     */   public void setInsregDTO(LandlessInsureRegDTO insregDTO) {
/* 236 */     this.insregDTO = insregDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landlessmgmt\bs\LandlessInsureRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
