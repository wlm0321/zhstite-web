/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitonlinepayback.BenefitOncePayBackFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOnlinePayBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   private BenefitOncePayBackFormDTO benefitOncePayBackFormDTO;
/*     */   private Long aaz308;
/*     */   
/*     */   public BenefitOncePayBackFormDTO getBenefitOncePayBackFormDTO() {
/*  48 */     return this.benefitOncePayBackFormDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitOncePayBackFormDTO(BenefitOncePayBackFormDTO benefitOncePayBackFormDTO) {
/*  53 */     this.benefitOncePayBackFormDTO = benefitOncePayBackFormDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001) throws AppException {
/*  59 */     BenefitOtherOncePayDTO dto = new BenefitOtherOncePayDTO();
/*  60 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  62 */     String hql1 = "from Ac02 a where a.aac001=:aac001 and a.aae140='10'";
/*  63 */     Query query1 = session.createQuery(hql1);
/*  64 */     query1.setLong("aac001", aac001.longValue());
/*     */     
/*  66 */     List<Ac02> list_ac02 = query1.list();
/*     */     
/*  68 */     if (list_ac02.isEmpty()) {
/*  69 */       throw new AppException("鏈壘鍒拌浜哄憳鍏昏€佸弬淇濊褰曪紒");
/*     */     }
/*     */     
/*  72 */     Ac02 ac02 = list_ac02.get(0);
/*     */     
/*  74 */     dto.setAae140(ac02.getAae140());
/*  75 */     dto.setAaz159(ac02.getAaz159());
/*  76 */     String hql = "from Ac20 a where a.aac001=:aac001 and a.aae140='10'";
/*  77 */     Query query = session.createQuery(hql);
/*  78 */     query.setLong("aac001", aac001.longValue());
/*     */     
/*  80 */     List<Ac20> list_ac20 = query.list();
/*     */     
/*  82 */     if (list_ac20.isEmpty()) {
/*  83 */       throw new AppException("鏈壘鍒拌浜哄憳鍏昏€佸弬淇濆鎵樿褰曪紒");
/*     */     }
/*     */     
/*  86 */     dto.setAaz001(((Ac20)list_ac20.get(0)).getAaz001());
/*     */     
/*  88 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/*  89 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  91 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  96 */     HBSession session = HBUtil.getHBSession();
/*  97 */     Long aae002 = (new SysCal()).getPyym();
/*  98 */     Ic05 ic05 = new Ic05();
/*  99 */     CopyEventBeanExtends.copy(this.benefitOncePayBackFormDTO, ic05);
/* 100 */     ic05.setAae002(aae002);
/* 101 */     ic05.setAae140("10");
/* 102 */     ic05.setEae009(Long.valueOf(0L));
/* 103 */     ic05.setEac044(this.benefitOncePayBackFormDTO.getEic023());
/* 104 */     ic05.setAae042(aae002);
/* 105 */     ic05.setAae200(Long.valueOf(0L));
/* 106 */     ic05.setAae201(Long.valueOf(0L));
/* 107 */     ic05.setEic014(Double.valueOf(0.0D));
/* 108 */     ic05.setEic005(Double.valueOf(0.0D));
/* 109 */     ic05.setEic006(Double.valueOf(0.0D));
/* 110 */     ic05.setEic007(Double.valueOf(0.0D));
/* 111 */     ic05.setEic008(Double.valueOf(0.0D));
/* 112 */     ic05.setAic249(Double.valueOf(0.0D));
/* 113 */     ic05.setAic250(Double.valueOf(0.0D));
/* 114 */     ic05.setAic281(Long.valueOf(0L));
/* 115 */     ic05.setAic282(Double.valueOf(0.0D));
/* 116 */     ic05.setEic015(Double.valueOf(0.0D));
/* 117 */     ic05.setEac046(Double.valueOf(-this.benefitOncePayBackFormDTO.getEac046().doubleValue()));
/* 118 */     ic05.setAae013(this.benefitOncePayBackFormDTO.getAae013());
/* 119 */     session.save(ic05);
/*     */     
/* 121 */     return null;
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 125 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 130 */     HBSession session = HBUtil.getHBSession();
/* 131 */     SQLQuery query = session.createSQLQuery("Select e.aaa121,a.aaz002,a.aae002, a.eac046,a.aac001,b.eac001,b.aac003,a.aaz001,c.aab001,f.aab004, c.aab019,c.aab020,a.aae140, a.eic014,a.eic007,a.eic008,a.aic249,a.aic250 From ic05 a,ac01 b,ab01 c,aa50 d, ae02 e,ae10 f Where a.aac001 = b.aac001 And a.aaz001 = c.aaz001  And c.aaz001 = f.aaz001 And a.aaz308 = d.aaz308 And  d.aaz002 = e.aaz002 And a.aaz308 = :aaz308");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 139 */     query.setLong("aaz308", this.aaz308.longValue());
/* 140 */     Iterator<Object[]> ite = query.list().iterator();
/* 141 */     if (!ite.hasNext()) {
/* 142 */       throw new AppException("鏈壘鍒板吇鑰佺粓姝竴娆℃€ф敮浠橀€€鍥炰簨浠?);
/*     */     }
/* 144 */     FinancePayDTO ft = new FinancePayDTO();
/*     */     
/* 146 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */     
/* 148 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 149 */     while (ite.hasNext()) {
/* 150 */       Object[] obj = ite.next();
/* 151 */       String aaa121 = obj[0].toString();
/* 152 */       Long aaz002 = Long.valueOf(obj[1].toString());
/* 153 */       Long aae002 = Long.valueOf(obj[2].toString());
/* 154 */       Double eac046 = Double.valueOf(obj[3].toString());
/* 155 */       Long aac001 = Long.valueOf(obj[4].toString());
/* 156 */       String eac001 = obj[5].toString();
/* 157 */       String aac003 = obj[6].toString();
/* 158 */       Long aaz001 = Long.valueOf(obj[7].toString());
/* 159 */       String aab001 = obj[8].toString();
/* 160 */       String aab004 = obj[9].toString();
/* 161 */       String aab019 = obj[10].toString();
/* 162 */       String aab020 = obj[11].toString();
/* 163 */       String aae140 = obj[12].toString();
/* 164 */       Double eic014 = Double.valueOf(obj[13].toString());
/* 165 */       Double eic007 = Double.valueOf(obj[14].toString());
/* 166 */       Double eic008 = Double.valueOf(obj[15].toString());
/* 167 */       Double aic249 = Double.valueOf(obj[16].toString());
/* 168 */       Double aic250 = Double.valueOf(obj[17].toString());
/*     */ 
/*     */       
/* 171 */       ft.setAaa121(aaa121);
/* 172 */       ft.setAaz002(aaz002);
/* 173 */       ft.setAae002(aae002);
/* 174 */       ft.setEad031(Double.valueOf(Arith.add(eac046.doubleValue(), ft.getEad031().doubleValue())));
/* 175 */       ft.setAac001(aac001);
/* 176 */       ft.setAaz001(aaz001);
/*     */ 
/*     */       
/* 179 */       List<ItemDTO> list = new ArrayList<ItemDTO>();
/* 180 */       ItemDTO dto = new ItemDTO();
/* 181 */       dto.setAaa157("100001");
/* 182 */       dto.setEad018(Double.valueOf(eac046.doubleValue()));
/* 183 */       list.add(dto);
/* 184 */       fundList.addAll(list);
/*     */ 
/*     */ 
/*     */       
/* 188 */       fpa.setAab004(aab004);
/* 189 */       fpa.setAab001(aab001);
/* 190 */       fpa.setEac001(eac001);
/* 191 */       fpa.setAac003(aac003);
/* 192 */       fpa.setAab019(aab019);
/* 193 */       fpa.setAab020(aab020);
/*     */     } 
/*     */     
/* 196 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 197 */     StringBuffer sb = new StringBuffer();
/* 198 */     JSONObject jsonin = JSONObject.fromObject(ft);
/* 199 */     sb.append(jsonin.toString());
/* 200 */     sb.append(";");
/* 201 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 202 */     sb.append(jsonarr.toString());
/* 203 */     sb.append(";");
/* 204 */     jsonin = JSONObject.fromObject(fpa);
/* 205 */     sb.append(jsonin.toString());
/*     */     
/* 207 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 208 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 209 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 210 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendFinance(Long aaz308) throws AppException {
/* 216 */     HBSession sess = HBUtil.getHBSession();
/* 217 */     sess.flush();
/* 218 */     Query query = sess.createQuery("select a from Ad11 a,Ic05 b where a.aac001=b.aac001 and a.aae002=b.aae002 and a.aaa121='I10046' and b.aaz308=:aaz308").setLong("aaz308", aaz308.longValue());
/* 219 */     List<Ad11> list_ad11 = query.list();
/* 220 */     if (list_ad11.size() != 1) {
/* 221 */       throw new AppException("鑾峰彇浜哄憳鏀跺洖鏈夎锛?);
/*     */     }
/* 223 */     Ad11 ad11 = list_ad11.get(0);
/* 224 */     if (ad11.getEad031().doubleValue() < 0.0D) {
/* 225 */       FinanceTradeInterface trade = new FinanceTradeInterface();
/* 226 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 227 */       FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 228 */       dto.setEad001(ad11.getEad001());
/* 229 */       dto.setFlag("1");
/* 230 */       list.add(dto);
/* 231 */       trade.FinanceCZ615Trade(ad11.getAac001(), Long.valueOf(0L), list, "");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOnlinePayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
