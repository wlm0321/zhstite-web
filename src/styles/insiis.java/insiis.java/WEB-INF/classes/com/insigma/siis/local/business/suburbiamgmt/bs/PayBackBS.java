/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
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
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PayBackBS extends BSSupport implements IEvent {
/*     */   private BackInputSaveDTO saveDTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  48 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  52 */     this.item = item;
/*     */   }
/*     */   
/*     */   public BackInputSaveDTO getSaveDTO() {
/*  56 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BackInputSaveDTO saveDTO) {
/*  60 */     this.saveDTO = saveDTO;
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
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Ic06 ic06 = new Ic06();
/*  76 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/*  77 */     sess.save(ic06);
/*     */     
/*  79 */     Ac72 ac72 = new Ac72();
/*  80 */     BeanUtil.propertyCopy(this.item, ac72);
/*  81 */     sess.save(ac72);
/*     */ 
/*     */     
/*  84 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/*  85 */       Ac73 ac73 = new Ac73();
/*  86 */       Ac73Id ac73Id = new Ac73Id();
/*  87 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/*  88 */       ac73Id.setAaz308(this.saveDTO.getAaz308());
/*  89 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/*  90 */       ac73.setId(ac73Id);
/*  91 */       sess.save(ac73);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     sess.flush();
/*  98 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 108 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/* 111 */       .setString("aae136", aae136).list();
/* 112 */     if (list_kc54.size() > 0) {
/*     */       
/* 114 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/* 115 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/* 116 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*     */     } 
/* 118 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 123 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 127 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003 ";
/* 135 */     Query query = sess.createQuery(hql);
/* 136 */     query.setLong("aac001", aac001.longValue());
/* 137 */     query.setString("eae003", "12");
/* 138 */     List<Ac60> list = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */     
/* 150 */     String hql_1 = "from Ac20 a where a.aac001=:aac001 and a.aae140='12' ";
/* 151 */     Query query_1 = sess.createQuery(hql_1);
/* 152 */     query_1.setLong("aac001", aac001.longValue());
/* 153 */     Ac20 ac20 = (Ac20)query_1.uniqueResult();
/* 154 */     if (ac20 != null) {
/* 155 */       CopyIgnoreProperty.copy(ac20, benefitChangedDTO);
/* 156 */       benefitChangedDTO.setAac013(ac20.getAac013());
/*     */     } 
/* 158 */     if (!list.isEmpty()) {
/* 159 */       Ac60 ac60 = list.get(0);
/* 160 */       CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/* 161 */       String hql1 = null;
/* 162 */       hql1 = "from Icn2 ic where ic.id.aac001=:aac001 ";
/* 163 */       Query query1 = sess.createQuery(hql1);
/* 164 */       query1.setLong("aac001", aac001.longValue());
/* 165 */       Icn2 icn2 = (Icn2)query1.uniqueResult();
/*     */       
/* 167 */       CopyIgnoreProperty.copy(icn2, benefitChangedDTO);
/*     */ 
/*     */ 
/*     */       
/* 171 */       String hql3 = "from Ac67 a where a.aac001=:aac001 and a.eae003='12' ";
/* 172 */       Query query3 = sess.createQuery(hql3);
/* 173 */       query3.setLong("aac001", aac001.longValue());
/* 174 */       Ac67 ac67 = (Ac67)query3.uniqueResult();
/* 175 */       if (ac67 != null) {
/* 176 */         benefitChangedDTO.setCc(ac67.getAae019());
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 182 */     return benefitChangedDTO;
/*     */   }
/*     */   
/*     */   public void sendFinance(Long aaz308) throws AppException {
/* 186 */     HBSession sess = HBUtil.getHBSession();
/* 187 */     sess.flush();
/* 188 */     Query query = sess.createQuery("select b from Ac82 a,Acd8 b where a.eaz070=b.eaz070 and a.aaz308=:aaz308").setLong("aaz308", aaz308.longValue());
/* 189 */     Acd8 acd8 = query.list().get(0);
/* 190 */     if (acd8.getEac046().doubleValue() < 0.0D) {
/* 191 */       System.out.println("鏀跺洖锛? + aaz308.toString() + "---" + acd8.getEac046());
/* 192 */       FinanceTradeInterface trade = new FinanceTradeInterface();
/* 193 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 194 */       FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 195 */       dto.setEad001(acd8.getEad001());
/* 196 */       dto.setFlag("1");
/* 197 */       list.add(dto);
/* 198 */       trade.FinanceCZ615Trade(acd8.getAac001(), Long.valueOf(0L), list, "");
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
/* 211 */     HBSession sess = HBUtil.getHBSession();
/* 212 */     Acd1 acd1 = (Acd1)sess.load(Acd1.class, aaz308);
/* 213 */     String aaa121 = aaa1212;
/* 214 */     if (acd1 != null)
/*     */     {
/*     */       
/* 217 */       if (acd1.getAae145().equals("21") && !acd1.getEae003().equals("50")) {
/*     */ 
/*     */         
/* 220 */         FinancePayDTO fp = new FinancePayDTO();
/* 221 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, acd1.getAaz001());
/* 222 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, acd1.getAaz001());
/*     */         
/* 224 */         Ac01 ac01 = (Ac01)sess.load(Ac01.class, acd1.getAac001());
/*     */ 
/*     */         
/* 227 */         fp.setAaa121(aaa1212);
/*     */ 
/*     */         
/* 230 */         fp.setAae002(acd1.getAae002());
/* 231 */         fp.setAae145(acd1.getAae145());
/* 232 */         fp.setEad031(acd1.getEac046());
/* 233 */         fp.setAaz001(acd1.getAaz001());
/*     */         
/* 235 */         fp.setAab033("3");
/* 236 */         fp.setAab084("0");
/* 237 */         fp.setAae020("0");
/* 238 */         fp.setAae024("0");
/* 239 */         fp.setEab024("0");
/* 240 */         fp.setEzd001("00");
/* 241 */         fp.setAae140(acd1.getEae003());
/* 242 */         fp.setAae026("0");
/* 243 */         fp.setAae028("0");
/* 244 */         fp.setAae022(acd1.getEac046());
/*     */ 
/*     */         
/* 247 */         fp.setAac001(acd1.getAac001());
/* 248 */         fp.setAae008(acd1.getEaz049());
/* 249 */         if ((acd1.getEaz049() == null || acd1.getEaz049().equals("")) && acd1.getAae008() != null && !acd1.getAae008().equals("")) {
/* 250 */           fp.setAae008(acd1.getAae008());
/*     */         }
/*     */         
/* 253 */         fp.setAae009(acd1.getAae009());
/* 254 */         fp.setAae010(acd1.getAae010());
/* 255 */         fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 256 */         FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 257 */         fpa.setAaz159(acd1.getAaz159());
/* 258 */         fpa.setAab001(ab01.getAab001());
/* 259 */         fpa.setAab004(ae10.getAab004());
/* 260 */         fpa.setEac001(ac01.getEac001());
/* 261 */         fpa.setAac003(ac01.getAac003());
/*     */ 
/*     */ 
/*     */         
/* 265 */         fpa.setAab019(ab01.getAab019());
/* 266 */         fpa.setAab020(ab01.getAab020());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 280 */         ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 281 */         FinancePayItemDTO item = new FinancePayItemDTO();
/* 282 */         item.setAaa157("100006");
/* 283 */         item.setEad018(acd1.getEac046());
/* 284 */         fundList.add(item);
/*     */         
/* 286 */         StringBuffer sb = new StringBuffer();
/* 287 */         JSONObject jsonin = JSONObject.fromObject(fp);
/* 288 */         sb.append(jsonin.toString());
/* 289 */         sb.append(";");
/* 290 */         JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 291 */         sb.append(jsonarr.toString());
/* 292 */         sb.append(";");
/* 293 */         jsonin = JSONObject.fromObject(fpa);
/* 294 */         sb.append(jsonin.toString());
/*     */         
/* 296 */         String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 297 */         JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 298 */         if (jsonobj.getInt("ri_ret") != 0)
/* 299 */           throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg")); 
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\PayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
