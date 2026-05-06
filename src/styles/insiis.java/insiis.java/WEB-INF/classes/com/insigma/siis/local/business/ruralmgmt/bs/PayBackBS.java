/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BackInputSaveDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Ac67;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface2;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  51 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  55 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  59 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  63 */     this.saveDTO = saveDTO;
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
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Ic06 ic06 = new Ic06();
/*  79 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  80 */     sess.save(ic06);
/*     */     
/*  82 */     Ac72 ac72 = new Ac72();
/*  83 */     BeanUtil.propertyCopy(this.item, ac72);
/*  84 */     sess.save(ac72);
/*     */ 
/*     */     
/*  87 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  88 */       Ac73 ac73 = new Ac73();
/*  89 */       Ac73Id ac73Id = new Ac73Id();
/*  90 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  91 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  92 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  93 */       ac73.setId(ac73Id);
/*  94 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     sess.flush();
/* 101 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 111 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/* 114 */       .setString("aae136", aae136).list();
/* 115 */     if (list_kc54.size() > 0) {
/*     */       
/* 117 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/* 118 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/* 119 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*     */     } 
/* 121 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 126 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 130 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003 ";
/* 138 */     Query query = sess.createQuery(hql);
/* 139 */     query.setLong("aac001", aac001.longValue());
/* 140 */     query.setString("eae003", "14");
/* 141 */     List<Ac60> list = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/* 153 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='14' ";
/* 154 */     Query query_1 = sess.createQuery(hql_1);
/* 155 */     query_1.setLong("aac001", aac001.longValue());
/* 156 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 157 */     if (ac20 != null) {
/* 158 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/* 159 */       benefitChangedDTO.setAac013(ac20.getAac013());
/*     */     } 
/* 161 */     if (!list.isEmpty()) {
/* 162 */       Ac60 ac60 = list.get(0);
/* 163 */       CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/* 164 */       String hql1 = null;
/* 165 */       hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 166 */       Query query1 = sess.createQuery(hql1);
/* 167 */       query1.setLong("aac001", aac001.longValue());
/* 168 */       Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */       
/* 170 */       CopyIgnoreProperty.copy(icn2, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */       
/* 174 */       String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='14' ";
/* 175 */       Query query3 = sess.createQuery(hql3);
/* 176 */       query3.setLong("aac001", aac001.longValue());
/* 177 */       Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 178 */       if (ac67 != null) {
/* 179 */         benefitChangedDTO.setCc(ac67.getAae019());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 185 */     return benefitChangedDTO;
/*     */   }
/*     */   
/*     */   public void sendFinance(Long aaz308) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/* 190 */     sess.flush();
/* 191 */     Query query = sess.createQuery("select b from Ac82 a,Acd8 b where a.eaz070=b.eaz070 and a.aaz308=:aaz308").setLong("aaz308", aaz308.longValue());
/* 192 */     Acd8 acd8 = query.list().get(0);
/* 193 */     if (acd8.getEac046().doubleValue() < 0.0D) {
/* 194 */       System.out.println("鏀跺洖锛? + aaz308.toString() + "---" + acd8.getEac046());
/* 195 */       FinanceTradeInterface2 trade = new FinanceTradeInterface2();
/* 196 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 197 */       FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 198 */       dto.setEad001(acd8.getEad001());
/* 199 */       dto.setFlag("1");
/* 200 */       list.add(dto);
/* 201 */       trade.FinanceCZ615Trade(acd8.getAac001(), Long.valueOf(0L), list, "");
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
/*     */   
/*     */   public void audit2(String aaa1212, Long aaz308) throws AppException {
/* 214 */     HBSession sess = HBUtil.getHBSession();
/* 215 */     Acd1 acd1 = (Acd1)sess.load(Acd1.class, aaz308);
/* 216 */     String aaa121 = aaa1212;
/* 217 */     if (acd1 != null)
/*     */     {
/*     */       
/* 220 */       if (acd1.getAae145().equals("21") && !acd1.getEae003().equals("50")) {
/*     */ 
/*     */         
/* 223 */         FinancePayDTO fp = new FinancePayDTO();
/* 224 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, acd1.getAaz001());
/* 225 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, acd1.getAaz001());
/*     */         
/* 227 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, acd1.getAac001());
/*     */ 
/*     */         
/* 230 */         fp.setAaa121(aaa1212);
/*     */ 
/*     */         
/* 233 */         fp.setAae002(acd1.getAae002());
/* 234 */         fp.setAae145(acd1.getAae145());
/* 235 */         fp.setEad031(acd1.getEac046());
/* 236 */         fp.setAaz001(acd1.getAaz001());
/*     */         
/* 238 */         fp.setAab033("3");
/* 239 */         fp.setAab084("0");
/* 240 */         fp.setAae020("0");
/* 241 */         fp.setAae024("0");
/* 242 */         fp.setEab024("0");
/* 243 */         fp.setEzd001("00");
/* 244 */         fp.setAae140(acd1.getEae003());
/* 245 */         fp.setAae026("0");
/* 246 */         fp.setAae028("0");
/* 247 */         fp.setAae022(acd1.getEac046());
/*     */ 
/*     */         
/* 250 */         fp.setAac001(acd1.getAac001());
/* 251 */         fp.setAae008(acd1.getEaz049());
/* 252 */         if ((acd1.getEaz049() == null || acd1.getEaz049().equals("")) && acd1.getAae008() != null && !acd1.getAae008().equals("")) {
/* 253 */           fp.setAae008(acd1.getAae008());
/*     */         }
/*     */         
/* 256 */         fp.setAae009(acd1.getAae009());
/* 257 */         fp.setAae010(acd1.getAae010());
/* 258 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 259 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 260 */         fpa.setAaz159(acd1.getAaz159());
/* 261 */         fpa.setAab001(ab01.getAab001());
/* 262 */         fpa.setAab004(ae10.getAab004());
/* 263 */         fpa.setEac001(ac01.getEac001());
/* 264 */         fpa.setAac003(ac01.getAac003());
/*     */ 
/*     */ 
/*     */         
/* 268 */         fpa.setAab019(ab01.getAab019());
/* 269 */         fpa.setAab020(ab01.getAab020());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 283 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 284 */         FinancePayItemDTO item = new FinancePayItemDTO();
/* 285 */         item.setAaa157("100006");
/* 286 */         item.setEad018(acd1.getEac046());
/* 287 */         fundList.add(item);
/*     */         
/* 289 */         StringBuffer sb = new StringBuffer();
/* 290 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 291 */         sb.append(jsonin.toString());
/* 292 */         sb.append(";");
/* 293 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 294 */         sb.append(jsonarr.toString());
/* 295 */         sb.append(";");
/* 296 */         jsonin = JSONObject.fromObject(fpa);
/* 297 */         sb.append(jsonin.toString());
/*     */         
/* 299 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 300 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 301 */         if (jsonobj.getInt("ri_ret") != 0)
/* 302 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\PayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
