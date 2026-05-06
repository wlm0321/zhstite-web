/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireactivefeeSaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca6;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class RetireactivefeeBS
/*     */   extends BSSupport implements IEvent {
/*     */   private RetireactivefeeSaveDTO retireactivefeeSaveDTO;
/*     */   
/*     */   public RetireactivefeeSaveDTO getRetireactivefeeSaveDTO() {
/*  34 */     return this.retireactivefeeSaveDTO;
/*     */   }
/*     */   private List<RetireactivefeeItemDTO> items; private Long aaz308;
/*     */   
/*     */   public void setRetireactivefeeSaveDTO(RetireactivefeeSaveDTO retireactivefeeSaveDTO) {
/*  39 */     this.retireactivefeeSaveDTO = retireactivefeeSaveDTO;
/*     */   }
/*     */   
/*     */   public List<RetireactivefeeItemDTO> getItems() {
/*  43 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RetireactivefeeItemDTO> items) {
/*  47 */     this.items = items;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/*  51 */     HBSession session = HBUtil.getHBSession();
/*  52 */     Lca6 lca6 = (Lca6)session.load(Lca6.class, this.aaz308);
/*     */ 
/*     */     
/*  55 */     FinancePayDTO ft = new FinancePayDTO();
/*     */     
/*  57 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/*     */     
/*  59 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */ 
/*     */ 
/*     */     
/*  63 */     ft.setAaa121("I10018");
/*  64 */     ft.setAaz002(lca6.getAaz002());
/*  65 */     ft.setAae002(lca6.getAae002());
/*  66 */     ft.setAae145("21");
/*  67 */     ft.setEad031(lca6.getEac046());
/*  68 */     ft.setAac001(Long.valueOf(0L));
/*  69 */     ft.setAaz001(lca6.getAaz001());
/*  70 */     ft.setAae008(lca6.getAae008());
/*  71 */     ft.setAae010(lca6.getAae010());
/*  72 */     ft.setAae009(lca6.getAae009());
/*     */     
/*  74 */     List<ItemDTO> list = new ArrayList<ItemDTO>();
/*  75 */     ItemDTO dto = new ItemDTO();
/*  76 */     dto.setAaa157("100515");
/*  77 */     dto.setEad018(lca6.getEac046());
/*  78 */     list.add(dto);
/*  79 */     fundList.addAll(list);
/*     */     
/*  81 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, lca6.getAaz001());
/*     */     
/*  83 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, lca6.getAaz001());
/*  84 */     fpa.setAab001(ab01.getAab001());
/*  85 */     fpa.setAab004(ae10.getAab004());
/*  86 */     fpa.setAae133(lca6.getAae133());
/*  87 */     fpa.setAae136(lca6.getAae136());
/*  88 */     fpa.setAab019(ab01.getAab019());
/*  89 */     fpa.setAab020(ab01.getAab020());
/*     */     
/*  91 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  92 */     StringBuffer sb = new StringBuffer();
/*  93 */     JSONObject jsonin = JSONObject.fromObject(ft);
/*  94 */     sb.append(jsonin.toString());
/*  95 */     sb.append(";");
/*  96 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/*  97 */     sb.append(jsonarr.toString());
/*  98 */     sb.append(";");
/*  99 */     jsonin = JSONObject.fromObject(fpa);
/* 100 */     sb.append(jsonin.toString());
/*     */     
/* 102 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 103 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 104 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 105 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 112 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 117 */     HBSession sess = HBUtil.getHBSession();
/* 118 */     Lca6 lca6 = new Lca6();
/* 119 */     CopyIgnoreProperty.copy(this.retireactivefeeSaveDTO, lca6);
/* 120 */     sess.save(lca6);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 143 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RetireactivefeeDTO> findOldageInfo(Long aaz001, String aae001) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     CommonQueryBS query = new CommonQueryBS();
/* 152 */     query.setConnection(sess.connection());
/* 153 */     StringBuffer sql = new StringBuffer();
/*     */     
/* 155 */     sql.append("select ac01.aac001,ac60.eab009,ac60.aaz159,nvl(ac60.eaz049,'') eaz049,ac01.aae135,ac01.eac001,ac01.aac003,ac60.aaz001,ac01.aac004,ic10.aic161,to_char(ic10.aic162,'yyyy-MM-dd') aic162,ac60.eae007,ab01.aab001,ae10.aab004 from Ac01 ac01,Ac60 ac60,Ic10 ic10,Ab01 ab01,Ae10 ae10 where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10') and ac60.eae003=ic10.aae140 and ac60.aaz001=" + 
/*     */         
/* 157 */         aaz001 + 
/* 158 */         " and ic10.aic161 in ('10','11','12','13') and ac60.aaz001=ab01.aaz001 and ac60.aaz001=ae10.aaz001 and (ac60.aae116='0' or (ac60.aae116='2'" + 
/* 159 */         " and ac01.aac001 in (select ic05.aac001 from Ic05 ic05 where ic05.aae140='10' and (ic05.aae002/100)=" + aae001 + ")))" + 
/* 160 */         " and ac01.aac001 not in (select lca7.aac001 from Lca6 lca6,Lca7 lca7 where lca6.aaz308=lca7.aaz308 and lca6.aae001=" + aae001 + 
/* 161 */         " and lca7.aic161 in ('10','11','12','13')) order by ac01.eac001");
/* 162 */     query.setQuerySQL(sql.toString());
/* 163 */     Vector<?> vector = query.query();
/* 164 */     Iterator<?> iterator = vector.iterator();
/* 165 */     List<RetireactivefeeDTO> list1 = new ArrayList<RetireactivefeeDTO>();
/* 166 */     while (iterator.hasNext()) {
/* 167 */       HashMap tmp = (HashMap)iterator.next();
/* 168 */       RetireactivefeeDTO dto = new RetireactivefeeDTO();
/* 169 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 170 */       list1.add(dto);
/*     */     } 
/*     */     
/* 173 */     return list1;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RetireactivefeeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
