/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferBS;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferDTO;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Billmaintenance;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Personamend;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ 
/*     */ 
/*     */ public class PersonReferBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void personRefer(BillReferDTO dto) throws AppException {
/*  19 */     HBSession sess = HBUtil.getHBSession();
/*  20 */     Personamend amend = new Personamend();
/*  21 */     CopyIgnoreProperty.copy(dto, amend);
/*  22 */     amend.setModuleid(Long.valueOf(HBUtil.getSequence("SQ_MODULEID")));
/*  23 */     amend.setBillflag("0");
/*  24 */     sess.save(amend);
/*     */     
/*  26 */     Billmaintenance maintenance = new Billmaintenance();
/*  27 */     CopyIgnoreProperty.copy(dto, maintenance);
/*  28 */     maintenance.setModuleid(amend.getModuleid());
/*  29 */     maintenance.setBillflag(amend.getBillflag());
/*  30 */     maintenance.setXtrq(HBUtil.getSysdate());
/*  31 */     maintenance.setBillxh(Long.valueOf((new BillReferBS()).getBillXh()));
/*  32 */     sess.save(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personUpdate(BillReferDTO dto) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Personamend pa = new Personamend();
/*  44 */     CopyIgnoreProperty.copy(dto, pa);
/*  45 */     pa.setBillflag("1");
/*  46 */     sess.update(pa);
/*     */     
/*  48 */     Billmaintenance bm = new Billmaintenance();
/*  49 */     CopyIgnoreProperty.copy(dto, bm);
/*  50 */     bm.setBillflag("1");
/*  51 */     bm.setXtrq(HBUtil.getSysdate());
/*  52 */     sess.update(bm);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void guidanceAuditing(BillReferDTO dto) throws AppException {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*  62 */     Personamend amend = (Personamend)sess.load(Personamend.class, dto.getModuleid());
/*  63 */     amend.setDwld(dto.getDwld());
/*  64 */     amend.setDwldyj(dto.getDwldyj());
/*  65 */     amend.setDwldtjsj(DateUtil.strDateToNum(dto.getDwldtjsj()));
/*  66 */     amend.setBillflag("2");
/*  67 */     sess.update(amend);
/*  68 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/*  69 */     maintenance.setBillflag("2");
/*  70 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reguidanceAuditing(BillReferDTO dto) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Personamend amend = (Personamend)sess.load(Personamend.class, dto.getModuleid());
/*  81 */     amend.setXgsm(dto.getXgsm());
/*  82 */     amend.setMkxgr(dto.getMkxgr());
/*  83 */     amend.setMkxgrtjsj(DateUtil.strDateToNum(dto.getMkxgrtjsj()));
/*  84 */     amend.setBillflag("3");
/*  85 */     sess.update(amend);
/*  86 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/*  87 */     maintenance.setBillflag("3");
/*  88 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void confirm(BillReferDTO dto) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     Personamend amend = (Personamend)sess.load(Personamend.class, dto.getModuleid());
/*  99 */     amend.setXxrycsyj(dto.getXxrycsyj());
/* 100 */     amend.setXxcsr(dto.getXxcsr());
/* 101 */     amend.setXxcsrtjsj(DateUtil.strDateToNum(dto.getXxcsrtjsj()));
/* 102 */     amend.setBillflag("4");
/* 103 */     sess.update(amend);
/* 104 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 105 */     maintenance.setBillflag("4");
/* 106 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void personStateControl(BillReferDTO dto) throws AppException {
/* 115 */     HBSession sess = HBUtil.getHBSession();
/* 116 */     Billmaintenance bm = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 117 */     if (!dto.getBillflag().equals("")) {
/* 118 */       bm.setBillflag(dto.getBillflag());
/*     */     } else {
/* 120 */       Personamend pm = (Personamend)sess.load(Personamend.class, dto.getModuleid());
/* 121 */       bm.setBillflag(pm.getBillflag());
/*     */     } 
/* 123 */     sess.update(bm);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\bs\PersonReferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
