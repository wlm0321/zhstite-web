/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BackEventDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BackEventDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonCollectListBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FundBackEventBS
/*     */   extends PersonCollectListBS
/*     */ {
/*     */   private Long aaz308;
/*     */   private BackEventDTO backeventDTO;
/*     */   private List<BackEventDetailsDTO> backeventdetailsDTOList;
/*     */   private Ac13 ac13;
/*     */   private Ac14 ac14;
/*     */   
/*     */   public void audit() throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  77 */     Long aae002 = Long.valueOf(0L);
/*  78 */     String aaa121 = "A20022";
/*  79 */     SysCal syscal = new SysCal();
/*     */     
/*  81 */     aae002 = syscal.getOpym();
/*     */     try {
/*  83 */       CallableStatement proc = sess.connection().prepareCall(
/*  84 */           "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/*  85 */       proc.setLong(1, this.aaz308.longValue());
/*  86 */       proc.setLong(2, aae002.longValue());
/*  87 */       proc.setString(3, aaa121);
/*  88 */       proc.setString(4, aae011);
/*  89 */       proc.registerOutParameter(5, 4);
/*  90 */       proc.registerOutParameter(6, 12);
/*  91 */       proc.execute();
/*  92 */       int return_ret = proc.getInt(5);
/*  93 */       String return_msg = proc.getString(6);
/*  94 */       proc.close();
/*  95 */       if (return_ret == -1) {
/*  96 */         throw new AppException(return_msg);
/*     */       }
/*  98 */     } catch (Exception e) {
/*  99 */       throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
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
/*     */   public void load(Long aaz308) throws AppException {
/* 131 */     this.aaz308 = aaz308;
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
/*     */   public Object save() throws AppException {
/* 153 */     if (this.backeventdetailsDTOList.size() <= 0 || this.backeventDTO == null) {
/* 154 */       throw new AppException("娌℃湁閫€璐逛俊鎭?);
/*     */     }
/* 156 */     this.ac13 = new Ac13();
/* 157 */     BeanUtil.propertyCopy(this.backeventDTO, this.ac13);
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     sess.save(this.ac13);
/* 160 */     for (int i = 0; i < this.backeventdetailsDTOList.size(); i++) {
/* 161 */       this.ac14 = new Ac14();
/* 162 */       BeanUtil.propertyCopy(this.backeventdetailsDTOList.get(i), this.ac14);
/* 163 */       String eaz039 = HBUtil.getSequence("SQ_EAZ039");
/* 164 */       this.ac14.setEaz039(Long.valueOf(Long.parseLong(eaz039)));
/* 165 */       sess.save(this.ac14);
/*     */     } 
/* 167 */     sess.flush();
/* 168 */     return null;
/*     */   }
/*     */   
/*     */   public BackEventDTO getBackeventDTO() {
/* 172 */     return this.backeventDTO;
/*     */   }
/*     */   
/*     */   public void setBackeventDTO(BackEventDTO backeventDTO) {
/* 176 */     this.backeventDTO = backeventDTO;
/*     */   }
/*     */   
/*     */   public List<BackEventDetailsDTO> getBackeventdetailsDTOList() {
/* 180 */     return this.backeventdetailsDTOList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBackeventdetailsDTOList(List<BackEventDetailsDTO> backeventdetailsDTOList) {
/* 185 */     this.backeventdetailsDTOList = backeventdetailsDTOList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void senfFinance() throws AppException {
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     Ac13 ac13 = (Ac13)sess.load(Ac13.class, this.aaz308);
/* 195 */     if (ac13.getAab033().equals("3")) {
/* 196 */       Query query = sess.createQuery("select distinct c from Ac43 a, Ab10 b, Ad10 c  where (a.aac001, a.aae003, a.aaz001, a.aae140) in (select a.aac001, a.aae003, a.aaz001, a.aae140 from Ac43 a, Ac14 b  where a.aaz223 = b.aaz223  and b.aaz308 =:aaz308) and a.aaz308 =:aaz308 And a.eaz058 = b.eaz058 And b.ead001 = c.ead001 And b.ead001 <> 0")
/*     */         
/* 198 */         .setLong("aaz308", this.aaz308.longValue());
/* 199 */       List<Ad10> list_Ad10 = query.list();
/* 200 */       if (list_Ad10.size() < 1) {
/* 201 */         throw new AppException("鏈壘鍒扮浉鍏抽€€璐规暟鎹紒");
/*     */       }
/* 203 */       List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 204 */       for (Ad10 i : list_Ad10) {
/* 205 */         FinanceTradeInterfaceDTO financeDTO = new FinanceTradeInterfaceDTO();
/* 206 */         financeDTO.setEad001(i.getEad001());
/* 207 */         financeDTO.setFlag("0");
/* 208 */         list.add(financeDTO);
/*     */       } 
/*     */       
/* 211 */       FinanceTradeInterface trade = new FinanceTradeInterface();
/* 212 */       Long ezd001 = trade.FinanceCZ615Trade(((Ad10)list_Ad10.get(0)).getAac001(), Long.valueOf(0L), list, "090001");
/*     */       
/* 214 */       Adf2 adf2 = (Adf2)sess.load(Adf2.class, ezd001);
/* 215 */       adf2.setEaz106(ac13.getAae010());
/* 216 */       adf2.setEaz105(ac13.getAae009());
/* 217 */       adf2.setEaz104(ac13.getAae008());
/* 218 */       sess.update(adf2);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FundBackEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
