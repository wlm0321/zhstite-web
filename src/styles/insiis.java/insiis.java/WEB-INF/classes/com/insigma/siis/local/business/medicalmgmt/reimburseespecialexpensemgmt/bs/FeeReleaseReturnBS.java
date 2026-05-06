/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.FeeReleaseReturnDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcie;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FeeReleaseReturnBS
/*     */   extends BSSupport
/*     */ {
/*     */   private FeeReleaseReturnDTO returndto;
/*     */   private Kcie kcie;
/*     */   
/*     */   public FeeReleaseReturnDTO getInfo(Long aac001) throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     Query query = sess.createQuery("from Ad11 a where a.aac001=:aac001 and a.aaa121='K10003' and substr(a.aae002,0,4)=:nd ");
/*  53 */     query.setLong("aac001", aac001.longValue());
/*  54 */     query.setLong("nd", DateUtil.sysDateToNum().longValue() / 10000L);
/*  55 */     List<Ad11> list = query.list();
/*  56 */     if (list.size() > 1) {
/*  57 */       throw new AppException("璇ヤ汉鍛樼殑鍖呭共璐瑰彂鏀捐褰曞瓨鍦ㄥ鏉★紒");
/*     */     }
/*  59 */     FeeReleaseReturnDTO dto = new FeeReleaseReturnDTO();
/*  60 */     if (list.size() == 1) {
/*  61 */       BeanUtil.propertyCopy(list.get(0), dto);
/*  62 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/*  63 */       dto.setAab001(ab01.getAab001());
/*  64 */       Ae10 ae10 = (Ae10)sess.load(Ae10.class, dto.getAaz001());
/*  65 */       dto.setAab004(ae10.getAab004());
/*     */     } 
/*  67 */     if (list.size() < 1) {
/*  68 */       Query query_ac82 = sess.createQuery("select a from Ac82 a,Ac83 b where  a.eaz047=b.eaz047 And a.eae014='1' and b.aaa036='101346' and a.aac001=:aac001 and substr(a.aae002,0,4)=:nd");
/*  69 */       query_ac82.setLong("aac001", aac001.longValue());
/*  70 */       query_ac82.setLong("nd", DateUtil.sysDateToNum().longValue() / 10000L);
/*  71 */       List<Ac82> list_ac82 = query_ac82.list();
/*  72 */       if (list_ac82.size() == 1) {
/*  73 */         Ac82 ac82 = list_ac82.get(0);
/*  74 */         BeanUtil.propertyCopy(ac82, dto);
/*  75 */         dto.setEad031(ac82.getEac046());
/*  76 */         Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/*  77 */         dto.setAab001(ab01.getAab001());
/*  78 */         Ae10 ae10 = (Ae10)sess.load(Ae10.class, dto.getAaz001());
/*  79 */         dto.setAab004(ae10.getAab004());
/*     */       } 
/*     */     } 
/*  82 */     return dto;
/*     */   }
/*     */   
/*     */   public void save() throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     Kcie kcie = new Kcie();
/*  88 */     BeanUtil.propertyCopy(this.returndto, kcie);
/*  89 */     kcie.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  90 */     kcie.setAae036(HBUtil.getSysdate());
/*  91 */     kcie.setAae016("0");
/*  92 */     sess.save(kcie);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  97 */     this.kcie = new Kcie();
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*  99 */     this.kcie = (Kcie)sess.load(Kcie.class, aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.kcie.getAaz002());
/* 107 */     OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 108 */     FinancePayDTO fp = new FinancePayDTO();
/* 109 */     fp.setAaa121(ae02.getAaa121());
/* 110 */     fp.setAae002(ae02.getAae002());
/*     */     
/* 112 */     fp.setEad031(Double.valueOf(-this.kcie.getEad031().doubleValue()));
/* 113 */     fp.setAaz001(this.kcie.getAaz001());
/* 114 */     fp.setAac001(this.kcie.getAac001());
/* 115 */     fp.setAae011(this.kcie.getAae011());
/*     */     
/* 117 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 118 */     PersonPublicBS ppbs = new PersonPublicBS();
/*     */     
/* 120 */     fpa.setAab019(oipbs.getInfoByAaz001(this.kcie.getAaz001()).getAab019());
/* 121 */     if (oipbs.getInfoByAaz001(this.kcie.getAaz001()).getAab019().equals("00")) {
/* 122 */       fpa.setAab019("10");
/*     */     }
/* 124 */     fpa.setAaa121(ae02.getAaa121());
/* 125 */     fpa.setAab004(oipbs.getInfoByAaz001(this.kcie.getAaz001()).getAab004());
/* 126 */     fpa.setAab001(oipbs.getInfoByAaz001(this.kcie.getAaz001()).getAab001());
/* 127 */     fpa.setEac001(ppbs.findPersonInfo(this.kcie.getAac001()).getEac001());
/* 128 */     fpa.setAac003(ppbs.findPersonInfo(this.kcie.getAac001()).getAac003());
/*     */     
/* 130 */     FinancePayItemDTO fpidto = new FinancePayItemDTO();
/*     */     
/* 132 */     fpidto.setEad018(Double.valueOf(-this.kcie.getEad031().doubleValue()));
/* 133 */     fpidto.setAaa157("100021");
/*     */     
/* 135 */     StringBuffer sb = new StringBuffer();
/* 136 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 137 */     sb.append(jsonin.toString());
/* 138 */     sb.append(";");
/* 139 */     JSONArray jsonarr = JSONArray.fromObject(fpidto);
/* 140 */     sb.append(jsonarr.toString());
/* 141 */     sb.append(";");
/* 142 */     jsonin = JSONObject.fromObject(fpa);
/* 143 */     sb.append(jsonin.toString());
/* 144 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 145 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 146 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 147 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/* 149 */     Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/* 150 */     FinanceTradeInterface trade = new FinanceTradeInterface();
/* 151 */     List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 152 */     FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 153 */     dto.setEad001(ead001);
/* 154 */     dto.setFlag("1");
/* 155 */     list.add(dto);
/* 156 */     trade.FinanceCZ615Trade(this.kcie.getAac001(), Long.valueOf(0L), list, "090001");
/* 157 */     this.kcie.setAae016("1");
/* 158 */     this.kcie.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 159 */     this.kcie.setAae015(HBUtil.getSysdate());
/* 160 */     sess.update(this.kcie);
/*     */   }
/*     */   
/*     */   public FeeReleaseReturnDTO getReturndto() {
/* 164 */     return this.returndto;
/*     */   }
/*     */   public void setReturndto(FeeReleaseReturnDTO returndto) {
/* 167 */     this.returndto = returndto;
/*     */   }
/*     */   public Kcie getKcie() {
/* 170 */     return this.kcie;
/*     */   }
/*     */   
/*     */   public void setKcie(Kcie kcie) {
/* 174 */     this.kcie = kcie;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\FeeReleaseReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
