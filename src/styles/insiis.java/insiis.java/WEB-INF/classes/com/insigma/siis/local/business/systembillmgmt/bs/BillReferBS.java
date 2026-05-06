/*     */ package WEB.com.insigma.siis.local.business.systembillmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.systembillmgmt.bs.BillReferDTO;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Billmaintenance;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Moduleamend;
/*     */ import com.insigma.siis.local.business.systembillmgmt.entity.Personamend;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class BillReferBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void problemRefer(BillReferDTO dto) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     Moduleamend amend = new Moduleamend();
/*  34 */     CopyIgnoreProperty.copy(dto, amend);
/*  35 */     amend.setModuleid(Long.valueOf(HBUtil.getSequence("SQ_MODULEID")));
/*  36 */     amend.setBillflag("0");
/*  37 */     sess.save(amend);
/*     */     
/*  39 */     Billmaintenance maintenance = new Billmaintenance();
/*  40 */     CopyIgnoreProperty.copy(dto, maintenance);
/*  41 */     maintenance.setModuleid(amend.getModuleid());
/*  42 */     maintenance.setBillflag(amend.getBillflag());
/*  43 */     maintenance.setXtrq(HBUtil.getSysdate());
/*  44 */     maintenance.setBillxh(Long.valueOf(getBillXh()));
/*  45 */     sess.save(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BillReferDTO getBillInfoByModuleid(Long moduleid) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, moduleid);
/*  57 */     BillReferDTO dto = new BillReferDTO();
/*     */ 
/*     */ 
/*     */     
/*  61 */     if ("1".equals(maintenance.getBillstyle())) {
/*  62 */       Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, moduleid);
/*  63 */       CopyIgnoreProperty.copy(amend, dto);
/*  64 */       dto.setKstjsj(DateUtil.numDateToStr(amend.getKstjsj()));
/*  65 */       dto.setKsfzrtjsj(DateUtil.numDateToStr(amend.getKsfzrtjsj()));
/*  66 */       dto.setDwldtjsj(DateUtil.numDateToStr(amend.getDwldtjsj()));
/*  67 */       dto.setMkxgrtjsj(DateUtil.numDateToStr(amend.getMkxgrtjsj()));
/*  68 */       dto.setXxcsrtjsj(DateUtil.numDateToStr(amend.getXxcsrtjsj()));
/*  69 */       dto.setKscsrtjsj(DateUtil.numDateToStr(amend.getKscsrtjsj()));
/*  70 */       dto.setBillstyle(maintenance.getBillstyle());
/*  71 */       dto.setBillflag(maintenance.getBillflag());
/*     */     } 
/*  73 */     if ("2".equals(maintenance.getBillstyle())) {
/*  74 */       Personamend pmend = (Personamend)sess.load(Personamend.class, moduleid);
/*  75 */       CopyIgnoreProperty.copy(pmend, dto);
/*  76 */       dto.setKstjsj(DateUtil.numDateToStr(pmend.getKstjsj()));
/*  77 */       dto.setKsfzrtjsj(DateUtil.numDateToStr(pmend.getKsfzrtjsj()));
/*  78 */       dto.setDwldtjsj(DateUtil.numDateToStr(pmend.getDwldtjsj()));
/*  79 */       dto.setMkxgrtjsj(DateUtil.numDateToStr(pmend.getMkxgrtjsj()));
/*  80 */       dto.setXxcsrtjsj(DateUtil.numDateToStr(pmend.getXxcsrtjsj()));
/*  81 */       dto.setBillstyle(maintenance.getBillstyle());
/*  82 */       dto.setBillflag(maintenance.getBillflag());
/*     */     } 
/*  84 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void sectionOfficeAuditing(BillReferDTO dto) throws AppException {
/*  93 */     HBSession sess = HBUtil.getHBSession();
/*  94 */     Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/*  95 */     amend.setMkmc(dto.getMkmc());
/*  96 */     amend.setLxdh(dto.getLxdh());
/*  97 */     amend.setYwks(dto.getYwks());
/*  98 */     amend.setWtms(dto.getWtms());
/*  99 */     amend.setKsfzr(dto.getKsfzr());
/* 100 */     amend.setKsfzrtjsj(DateUtil.strDateToNum(dto.getKsfzrtjsj()));
/* 101 */     amend.setBillflag("1");
/* 102 */     sess.update(amend);
/* 103 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 104 */     maintenance.setBillflag("1");
/* 105 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void guidanceAuditing(BillReferDTO dto) throws AppException {
/* 114 */     HBSession sess = HBUtil.getHBSession();
/* 115 */     Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/* 116 */     amend.setDwld(dto.getDwld());
/* 117 */     amend.setDwldyj(dto.getDwldyj());
/* 118 */     amend.setDwldtjsj(DateUtil.strDateToNum(dto.getDwldtjsj()));
/* 119 */     amend.setBillflag("2");
/* 120 */     sess.update(amend);
/* 121 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 122 */     maintenance.setBillflag("2");
/* 123 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void moduleUpdate(BillReferDTO dto) throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/* 134 */     amend.setXgsm(dto.getXgsm());
/* 135 */     amend.setMkxgr(dto.getMkxgr());
/* 136 */     amend.setMkxgrtjsj(DateUtil.strDateToNum(dto.getMkxgrtjsj()));
/* 137 */     amend.setBillflag("3");
/* 138 */     sess.update(amend);
/* 139 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 140 */     maintenance.setBillflag("3");
/* 141 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void xxTest(BillReferDTO dto) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/* 152 */     amend.setXxrycsyj(dto.getXxrycsyj());
/* 153 */     amend.setXxcsr(dto.getXxcsr());
/* 154 */     amend.setXxcsrtjsj(DateUtil.strDateToNum(dto.getXxcsrtjsj()));
/* 155 */     amend.setBillflag("4");
/* 156 */     sess.update(amend);
/* 157 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 158 */     maintenance.setBillflag("4");
/* 159 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void ksTest(BillReferDTO dto) throws AppException {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/* 170 */     amend.setKscsyj(dto.getKscsyj());
/* 171 */     amend.setKscsr(dto.getKscsr());
/* 172 */     amend.setKscsrtjsj(DateUtil.strDateToNum(dto.getKscsrtjsj()));
/* 173 */     amend.setBillflag("5");
/* 174 */     sess.update(amend);
/* 175 */     Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 176 */     maintenance.setBillflag("5");
/* 177 */     sess.update(maintenance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void billStateControl(BillReferDTO dto) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     if ("6".equals(dto.getBillflag())) {
/* 188 */       Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 189 */       maintenance.setBillflag("6");
/* 190 */       sess.update(maintenance);
/*     */     } else {
/* 192 */       Moduleamend amend = (Moduleamend)sess.load(Moduleamend.class, dto.getModuleid());
/* 193 */       Billmaintenance maintenance = (Billmaintenance)sess.load(Billmaintenance.class, dto.getModuleid());
/* 194 */       maintenance.setBillflag(amend.getBillflag());
/* 195 */       sess.update(maintenance);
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
/*     */   public String getBillXh() throws AppException {
/* 207 */     SysCal syscal = new SysCal();
/* 208 */     Query query = HBUtil.getHBSession().createQuery("from Billmaintenance a where substr(a.billxh,1,6)=:ym order by to_number(a.billxh) desc");
/* 209 */     query.setString("ym", syscal.getOpym().toString());
/* 210 */     List<Billmaintenance> billLst = query.list();
/* 211 */     if (billLst.size() > 0) {
/* 212 */       Billmaintenance bill = billLst.get(0);
/* 213 */       return Long.valueOf(bill.getBillxh().longValue()).longValue() + 1L;
/*     */     } 
/* 215 */     return String.valueOf(syscal.getOpym().toString()) + "0001";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\systembillmgmt\bs\BillReferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
