/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac90;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Ac97;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Acc1;
/*     */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.entity.Acc2;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchCardInfoSaveBS
/*     */ {
/*     */   private CardDTO madeCardInfoDto;
/*     */   
/*     */   public CardDTO getMadeCardInfoDto() {
/*  29 */     return this.madeCardInfoDto;
/*     */   }
/*     */   public void setMadeCardInfoDto(CardDTO madeCardInfoDto) {
/*  32 */     this.madeCardInfoDto = madeCardInfoDto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  41 */     HBSession session = HBUtil.getHBSession();
/*  42 */     if (this.madeCardInfoDto.getEaz118() == "0") {
/*  43 */       Ac97 ac97 = new Ac97();
/*  44 */       CopyIgnoreProperty.copy(this.madeCardInfoDto, ac97);
/*  45 */       PersonPublicBS bs = new PersonPublicBS();
/*  46 */       bs.findPersonPhotoInfo(this.madeCardInfoDto.getAac001(), 0);
/*  47 */       ac97.setAac157(bs.findPersonPhotoInfo(this.madeCardInfoDto.getAac001(), 0));
/*  48 */       ac97.setAab004(this.madeCardInfoDto.getAae044());
/*  49 */       ac97.setEac113(DateUtil.sysDateToNum().toString());
/*  50 */       ac97.setEac114(DateUtil.sysDateToNum().longValue() + 100000L);
/*  51 */       session.save(ac97);
/*  52 */       Acc1 acc1 = new Acc1();
/*  53 */       CopyIgnoreProperty.copy(this.madeCardInfoDto, acc1);
/*  54 */       acc1.setAae044(this.madeCardInfoDto.getAae044());
/*  55 */       acc1.setEaz115(Long.valueOf(HBUtil.getSequence("SQ_EAZ115")));
/*  56 */       session.save(acc1);
/*  57 */     } else if (this.madeCardInfoDto.getEaz118() == "1") {
/*  58 */       Acc1 acc1 = new Acc1();
/*  59 */       CopyIgnoreProperty.copy(this.madeCardInfoDto, acc1);
/*  60 */       acc1.setAae044(this.madeCardInfoDto.getAae044());
/*  61 */       acc1.setEaz115(Long.valueOf(HBUtil.getSequence("SQ_EAZ115")));
/*  62 */       session.save(acc1);
/*     */     } 
/*  64 */     Query ac90_query = session.createQuery("from Ac90 a where a.id.eac051=:eac051");
/*  65 */     ac90_query.setString("eac051", this.madeCardInfoDto.getEac051());
/*  66 */     List<Ac90> ac90List = ac90_query.list();
/*  67 */     if (ac90List.size() > 0) {
/*  68 */       Ac90 ac90 = new Ac90();
/*  69 */       ac90 = ac90List.get(0);
/*  70 */       ac90.setEac054("6");
/*  71 */       session.update(ac90);
/*     */     } 
/*  73 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object saveInfoForSendCard() throws AppException {
/*  82 */     HBSession session = HBUtil.getHBSession();
/*  83 */     Query acc2Query = session.createQuery("from Acc2 a where a.eac051=:eac051");
/*  84 */     acc2Query.setString("eac051", this.madeCardInfoDto.getEac051());
/*  85 */     List<Acc2> acc2List = acc2Query.list();
/*  86 */     if (acc2List.size() > 0) {
/*  87 */       Acc2 acc2 = new Acc2();
/*  88 */       acc2 = acc2List.get(0);
/*  89 */       acc2.setEaz044(this.madeCardInfoDto.getEaz044());
/*  90 */       acc2.setEaz045(this.madeCardInfoDto.getEaz045());
/*  91 */       acc2.setEaz117("2");
/*  92 */       acc2.setEac113(DateUtil.sysDateToNum().toString());
/*  93 */       acc2.setEac114(DateUtil.sysDateToNum().longValue() + 100000L);
/*  94 */       acc2.setAae011(
/*  95 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */       acc2.setAae036((new SysCal()).getSysdate());
/*  97 */       session.update(acc2);
/*     */     } 
/*  99 */     Query acc1Query = session.createQuery("from Acc1 a where a.eac051=:eac051");
/* 100 */     acc1Query.setString("eac051", this.madeCardInfoDto.getEac051());
/* 101 */     List<Acc1> acc1List = acc1Query.list();
/* 102 */     if (acc1List.size() > 0) {
/* 103 */       Acc1 acc1 = new Acc1();
/* 104 */       acc1 = acc1List.get(0);
/* 105 */       acc1.setEac113(DateUtil.sysDateToNum().toString());
/* 106 */       acc1.setEac114(DateUtil.sysDateToNum().longValue() + 100000L);
/* 107 */       session.update(acc1);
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
/* 119 */     Query ac90Query = session.createQuery("from Ac90 a where a.id.eac051=:eac051 and a.eac054='5'");
/* 120 */     ac90Query.setString("eac051", this.madeCardInfoDto.getEac051());
/* 121 */     List<Ac90> ac90list = ac90Query.list();
/* 122 */     if (ac90list.size() > 0) {
/* 123 */       Ac90 ac90 = new Ac90();
/* 124 */       ac90 = ac90list.get(0);
/* 125 */       ac90.setEac054("2");
/* 126 */       session.update(ac90);
/*     */     } 
/* 128 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\cardmgmt\bs\BatchCardInfoSaveBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
