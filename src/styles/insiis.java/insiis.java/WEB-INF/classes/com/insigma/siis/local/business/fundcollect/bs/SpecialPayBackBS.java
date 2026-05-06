/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ea10;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SpecialPayBackBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void sendFinance(Long aaz308) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     sess.flush();
/*     */     
/*  40 */     HBSession session = HBUtil.getHBSession();
/*  41 */     Acd1 acd1 = (Acd1)session.load(Acd1.class, aaz308);
/*  42 */     Ae02 ae02 = (Ae02)session.load(Ae02.class, acd1.getAaz002());
/*  43 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, acd1.getAaz001());
/*  44 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, acd1.getAaz001());
/*  45 */     Ac01 ac01 = (Ac01)session.load(Ac01.class, acd1.getAac001());
/*  46 */     Query query = session.createQuery("from Acd2 a where  a.id.aaz308=:aaz308").setLong("aaz308", aaz308.longValue());
/*  47 */     List<Acd2> list = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     FinancePayDTO ft = new FinancePayDTO();
/*     */     
/*  68 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */     
/*  70 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */ 
/*     */     
/*  73 */     ft.setAaa121(ae02.getAaa121());
/*  74 */     ft.setAaz002(ae02.getAaz002());
/*  75 */     ft.setAae002(ae02.getAae002());
/*  76 */     ft.setEad031(acd1.getEac046());
/*  77 */     ft.setAac001(acd1.getAac001());
/*  78 */     ft.setAaz001(acd1.getAaz001());
/*     */     
/*  80 */     fpa.setAab004(ae10.getAab004());
/*  81 */     fpa.setAab001(ab01.getAab001());
/*  82 */     fpa.setEac001(ac01.getEac001());
/*  83 */     fpa.setAac003(ac01.getAac003());
/*  84 */     fpa.setAab019(ab01.getAab019());
/*  85 */     fpa.setAab020(ab01.getAab020());
/*     */     
/*  87 */     for (Acd2 acd2 : list) {
/*     */       
/*  89 */       Ea10 ea10 = (Ea10)session.load(Ea10.class, acd2.getId().getAaa036());
/*  90 */       ItemDTO item = new ItemDTO();
/*  91 */       item.setAaa157(ea10.getAaa157());
/*  92 */       item.setEad018(acd2.getAae019());
/*  93 */       fundList.add(item);
/*     */     } 
/*  95 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  96 */     StringBuffer sb = new StringBuffer();
/*  97 */     JSONObject jsonin = JSONObject.fromObject(ft);
/*  98 */     sb.append(jsonin.toString());
/*  99 */     sb.append(";");
/* 100 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 101 */     sb.append(jsonarr.toString());
/* 102 */     sb.append(";");
/* 103 */     jsonin = JSONObject.fromObject(fpa);
/* 104 */     sb.append(jsonin.toString());
/*     */     
/* 106 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 107 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 108 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 109 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/* 111 */     Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/* 112 */     FinanceTradeInterface trade = new FinanceTradeInterface();
/* 113 */     List<FinanceTradeInterfaceDTO> list_f = new ArrayList<FinanceTradeInterfaceDTO>();
/* 114 */     FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 115 */     dto.setEad001(ead001);
/* 116 */     dto.setFlag("1");
/* 117 */     list_f.add(dto);
/* 118 */     trade.FinanceCZ615Trade(acd1.getAac001(), Long.valueOf(0L), list_f, "");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\SpecialPayBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
