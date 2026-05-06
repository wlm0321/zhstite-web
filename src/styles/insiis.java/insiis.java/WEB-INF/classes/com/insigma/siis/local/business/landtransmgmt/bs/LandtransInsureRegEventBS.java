/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessInsureRegBS;
/*     */ import com.insigma.siis.local.business.landlessmgmt.entity.Act1;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransInsureRegDTO;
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
/*     */ public class LandtransInsureRegEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private LandtransInsureRegDTO insregDTO;
/*     */   private Act1 act1;
/*     */   
/*     */   public String save() throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String eac001 = null;
/*  42 */     if (this.insregDTO.getAac001() == null || this.insregDTO.getAac001().longValue() == 0L) {
/*  43 */       Ac01 ac01 = new Ac01();
/*  44 */       BeanUtil.propertyCopy(this.insregDTO, ac01);
/*  45 */       ac01.setAaa029("1");
/*  46 */       ac01.setAac009("0");
/*  47 */       ac01.setAac012("0");
/*  48 */       Long aac001 = Long.valueOf(HBUtil.getSequence("SQ_AAC001"));
/*  49 */       eac001 = HBUtil.getSequence("SQ_EAC001");
/*  50 */       ac01.setAac001(aac001);
/*  51 */       ac01.setEac001(eac001);
/*  52 */       ac01.setAac007(Long.valueOf(19000101L));
/*  53 */       this.insregDTO.setAac001(aac001);
/*  54 */       sess.save(ac01);
/*     */     } else {
/*     */       
/*  57 */       Ac01 ac01 = (Ac01)sess.load(Ac01.class, this.insregDTO.getAac001());
/*  58 */       ac01.setAae005(this.insregDTO.getAae005());
/*  59 */       ac01.setAae006(this.insregDTO.getAae006());
/*  60 */       ac01.setAae007(this.insregDTO.getAae007());
/*  61 */       ac01.setAae013(this.insregDTO.getAae013());
/*  62 */       sess.update(ac01);
/*     */     } 
/*  64 */     Act1 act1 = new Act1();
/*  65 */     BeanUtil.propertyCopy(this.insregDTO, act1);
/*  66 */     act1.setAaa029("1");
/*  67 */     act1.setAae140("15");
/*  68 */     sess.save(act1);
/*  69 */     return eac001;
/*     */   }
/*     */   public void load(Long aaz308) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     this.act1 = (Act1)sess.load(Act1.class, aaz308);
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Ac02 ac02 = new Ac02();
/*  79 */     ac02.setAac001(this.act1.getAac001());
/*  80 */     ac02.setAae140(this.act1.getAae140());
/*  81 */     ac02.setAac033(this.act1.getAac033());
/*     */     
/*  83 */     ac02.setEac070("0");
/*  84 */     ac02.setAac008("1");
/*  85 */     ac02.setAaz308(this.act1.getAaz308());
/*  86 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  87 */     ac02.setAaz159(aaz159);
/*  88 */     sess.save(ac02);
/*     */     
/*  90 */     Ac20 ac20 = new Ac20();
/*  91 */     ac20.setAaz001(this.act1.getAaz001());
/*  92 */     ac20.setAac001(this.act1.getAac001());
/*  93 */     ac20.setAae140(this.act1.getAae140());
/*  94 */     ac20.setAaz289(this.act1.getAaz289());
/*  95 */     ac20.setAab033("3");
/*  96 */     ac20.setAae030(this.act1.getAac033());
/*  97 */     LandlessInsureRegBS bs = new LandlessInsureRegBS();
/*  98 */     Double aae041 = bs.getCollectionPara(this.act1.getAaz289());
/*     */ 
/*     */     
/* 101 */     ac20.setAac031("1");
/* 102 */     ac20.setAaz159(aaz159);
/* 103 */     ac20.setAaz308(this.act1.getAaz308());
/* 104 */     SysCal s = new SysCal();
/* 105 */     ac20.setAae036(s.getSysdate());
/* 106 */     Long aaz157 = Long.valueOf(HBUtil.getSequence("SQ_AAZ157"));
/* 107 */     ac20.setAaz157(aaz157);
/* 108 */     sess.save(ac20);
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
/*     */   public LandtransInsureRegDTO getInsregDTO() {
/* 234 */     return this.insregDTO;
/*     */   }
/*     */   public void setInsregDTO(LandtransInsureRegDTO insregDTO) {
/* 237 */     this.insregDTO = insregDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkLandtransReg(String aae135) throws AppException {
/* 247 */     HBSession sess = HBUtil.getHBSession();
/* 248 */     Query query = sess.createQuery("from Act1 a where a.aae135=:aae135 and a.aae140=:aae140");
/* 249 */     query.setString("aae135", aae135);
/* 250 */     query.setString("aae140", "15");
/* 251 */     if (query.list().size() > 0) {
/* 252 */       return Boolean.valueOf(true);
/*     */     }
/* 254 */     return Boolean.valueOf(false);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransInsureRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
