/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferBS;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferDTO;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Billmaintenance;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Orgamend;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrgBillReferBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void problemRefer(BillReferDTO dto) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     Orgamend amend = new Orgamend();
/*  25 */     CopyIgnoreProperty.copy(dto, amend);
/*  26 */     amend.setModuleid(Long.valueOf(HBUtil.getSequence("SQ_MODULEID")));
/*  27 */     amend.setXgxz(dto.getXgxz());
/*  28 */     amend.setXglx(dto.getXglx());
/*  29 */     amend.setYwks(dto.getYwks());
/*  30 */     amend.setXgyy(dto.getXgyy());
/*  31 */     amend.setDwbm(dto.getDwbm());
/*  32 */     amend.setDwmc(dto.getDwmc());
/*  33 */     amend.setClqd(dto.getClqd());
/*  34 */     amend.setBillflag("0");
/*  35 */     sess.save(amend);
/*  36 */     dto.setModuleid(amend.getModuleid());
/*     */ 
/*     */     
/*  39 */     Billmaintenance maintenance = new Billmaintenance();
/*  40 */     maintenance.setBillstyle("3");
/*  41 */     maintenance.setKstjr(dto.getKstjr());
/*  42 */     maintenance.setModuleid(amend.getModuleid());
/*  43 */     maintenance.setBillflag("0");
/*  44 */     maintenance.setXtrq(HBUtil.getSysdate());
/*  45 */     maintenance.setBillxh(Long.valueOf((new BillReferBS()).getBillXh()));
/*  46 */     sess.save(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void billStateControl(BillReferDTO dto) throws AppException {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     if ("6".equals(dto.getBillflag())) {
/*  58 */       Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/*  59 */       maintenance.setBillflag("6");
/*  60 */       sess.update(maintenance);
/*     */     } else {
/*  62 */       Orgamend amend = (Orgamend)sess.get(Orgamend.class, dto.getModuleid());
/*  63 */       Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/*  64 */       maintenance.setBillflag(amend.getBillflag());
/*  65 */       sess.update(maintenance);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BillReferDTO getBillInfoByModuleid(Long moduleid) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, moduleid);
/*  79 */     BillReferDTO dto = new BillReferDTO();
/*     */ 
/*     */ 
/*     */     
/*  83 */     if ("3".equals(maintenance.getBillstyle())) {
/*  84 */       Orgamend amend = (Orgamend)sess.get(Orgamend.class, moduleid);
/*  85 */       CopyIgnoreProperty.copy(amend, dto);
/*  86 */       dto.setKstjsj(DateUtil.numDateToStr(amend.getKstjsj()));
/*  87 */       dto.setKsfzrtjsj(DateUtil.numDateToStr(amend.getKsfzrtjsj()));
/*  88 */       dto.setDwldtjsj(DateUtil.numDateToStr(amend.getDwldtjsj()));
/*  89 */       dto.setMkxgrtjsj(DateUtil.numDateToStr(amend.getMkxgrtjsj()));
/*  90 */       dto.setXxcsrtjsj(DateUtil.numDateToStr(amend.getXxcsrtjsj()));
/*     */       
/*  92 */       dto.setBillstyle(maintenance.getBillstyle());
/*  93 */       dto.setBillflag(maintenance.getBillflag());
/*     */     } 
/*  95 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sectionOfficeAuditing(BillReferDTO dto) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     System.out.println(dto.getModuleid());
/*     */     
/* 107 */     Orgamend amend = (Orgamend)sess.get(Orgamend.class, dto.getModuleid());
/* 108 */     amend.setXgxz(dto.getXgxz());
/* 109 */     amend.setXglx(dto.getXglx());
/* 110 */     amend.setYwks(dto.getYwks());
/* 111 */     amend.setXgyy(dto.getXgyy());
/* 112 */     amend.setDwbm(dto.getDwbm());
/* 113 */     amend.setDwmc(dto.getDwmc());
/* 114 */     amend.setClqd(dto.getClqd());
/* 115 */     amend.setKsfzr(dto.getKsfzr());
/* 116 */     amend.setKsfzrtjsj(DateUtil.strDateToNum(dto.getKsfzrtjsj()));
/* 117 */     amend.setBillflag("1");
/* 118 */     sess.update(amend);
/* 119 */     Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/* 120 */     maintenance.setBillflag("1");
/* 121 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void guidanceAuditing(BillReferDTO dto) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     Orgamend amend = (Orgamend)sess.get(Orgamend.class, dto.getModuleid());
/* 132 */     amend.setDwld(dto.getDwld());
/* 133 */     amend.setDwldyj(dto.getDwldyj());
/* 134 */     amend.setDwldtjsj(DateUtil.strDateToNum(dto.getDwldtjsj()));
/* 135 */     amend.setBillflag("2");
/* 136 */     sess.update(amend);
/* 137 */     Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/* 138 */     maintenance.setBillflag("2");
/* 139 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void orgUpdate(BillReferDTO dto) throws AppException {
/* 148 */     HBSession sess = HBUtil.getHBSession();
/* 149 */     Orgamend amend = (Orgamend)sess.get(Orgamend.class, dto.getModuleid());
/* 150 */     amend.setXgsm(dto.getXgsm());
/* 151 */     amend.setMkxgr(dto.getMkxgr());
/* 152 */     amend.setMkxgrtjsj(DateUtil.strDateToNum(dto.getMkxgrtjsj()));
/* 153 */     amend.setBillflag("3");
/* 154 */     sess.update(amend);
/* 155 */     Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/* 156 */     maintenance.setBillflag("3");
/* 157 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void xxTest(BillReferDTO dto) throws AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     Orgamend amend = (Orgamend)sess.get(Orgamend.class, dto.getModuleid());
/* 168 */     amend.setXxrycsyj(dto.getXxrycsyj());
/* 169 */     amend.setXxcsr(dto.getXxcsr());
/* 170 */     amend.setXxcsrtjsj(DateUtil.strDateToNum(dto.getXxcsrtjsj()));
/* 171 */     amend.setBillflag("4");
/* 172 */     sess.update(amend);
/* 173 */     Billmaintenance maintenance = (Billmaintenance)sess.get(Billmaintenance.class, dto.getModuleid());
/* 174 */     maintenance.setBillflag("4");
/* 175 */     sess.update(maintenance);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\bs\OrgBillReferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
