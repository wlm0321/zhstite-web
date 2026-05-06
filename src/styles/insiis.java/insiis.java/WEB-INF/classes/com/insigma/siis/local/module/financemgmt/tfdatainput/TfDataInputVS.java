/*     */ package WEB.com.insigma.siis.local.module.financemgmt.tfdatainput;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.business.finance.entity.Tf01;
/*     */ import com.insigma.siis.local.business.zerobalance.CZ614DTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.tfdatainput.TfDataInputDto;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class TfDataInputVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getBusLogName(Long aaz002) throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Ae02 ae02 = (Ae02)sess.load(Ae02.class, aaz002);
/*  44 */     return ae02.getAaa121();
/*     */   }
/*     */   
/*     */   public void save(TfDataInputDto tfdto) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  50 */     Long aaz002 = BusinessLogBS.initializeBusLog("A20136", "2");
/*     */ 
/*     */     
/*  53 */     Tf01 tf01 = new Tf01();
/*  54 */     tf01.setAaz002(aaz002);
/*  55 */     tf01.setAac003(tfdto.getAac003());
/*  56 */     tf01.setAae135(tfdto.getAae135());
/*  57 */     tf01.setAac001(Long.valueOf(0L));
/*  58 */     tf01.setAae008(tfdto.getAae008());
/*  59 */     tf01.setAae009(tfdto.getAae009());
/*  60 */     tf01.setAae010(tfdto.getAae010());
/*  61 */     tf01.setAae022(Double.valueOf(tfdto.getAae022()));
/*  62 */     tf01.setAae020(Double.valueOf(tfdto.getAae020()));
/*  63 */     tf01.setAae058(Double.valueOf(tfdto.getAae058()));
/*  64 */     tf01.setEad001(Long.valueOf(0L));
/*  65 */     tf01.setAab301(tfdto.getAab301());
/*     */     
/*  67 */     sess.save(tf01);
/*     */ 
/*     */     
/*  70 */     SysCal sysCal = new SysCal();
/*  71 */     AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  72 */     dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  73 */     String aaa121 = getBusLogName(aaz002);
/*     */     
/*  75 */     mp.setAaa121(aaa121);
/*  76 */     mp.setAac001(tf01.getAac001());
/*  77 */     mp.setAae002(sysCal.getOpym());
/*  78 */     mp.setAae008(tf01.getAae008());
/*  79 */     mp.setAae009(tf01.getAae009());
/*  80 */     mp.setAae010(tf01.getAae010());
/*  81 */     mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  82 */     mp.setAae145("11");
/*     */     
/*  84 */     mp.setAaz002(tf01.getAaz002());
/*  85 */     mp.setEad031(tf01.getAae058());
/*  86 */     List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/*  87 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/*  88 */     fp_bj.setAaa157("2E0002");
/*  89 */     fp_bj.setEad018(tf01.getAae022());
/*  90 */     fpLst.add(fp_bj);
/*     */     
/*  92 */     dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj1 = new AccountJsonObjectDTO.FinancePara(dto);
/*  93 */     fp_bj1.setAaa157("2E0001");
/*  94 */     fp_bj1.setEad018(tf01.getAae020());
/*  95 */     fpLst.add(fp_bj1);
/*     */     
/*  97 */     dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/*  98 */     bp.setAac003(tf01.getAac003());
/*  99 */     bp.setAae133(tf01.getAae009());
/* 100 */     bp.setAae136(tf01.getAae135());
/* 101 */     bp.setAaa121(aaa121);
/*     */     
/* 103 */     dto.setBillOfDocumentPara(bp);
/* 104 */     dto.setFinanceParaLst(fpLst);
/* 105 */     dto.setMainInfoPara(mp);
/* 106 */     String backMsg = MedicalAccountInterfaceBS.medicalAccountCollectApply(dto);
/*     */     
/* 108 */     JSONObject jObj = JSONObject.fromObject(backMsg);
/* 109 */     if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 110 */       Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 111 */       tf01.setEad001(ead001);
/* 112 */       sess.update(tf01);
/*     */     } else {
/* 114 */       throw new AppException(jObj.getString("rv_msg"));
/*     */     } 
/*     */ 
/*     */     
/* 118 */     Ad52 ad52 = new Ad52();
/* 119 */     Long aaz308 = Long.valueOf(0L);
/*     */     try {
/* 121 */       aaz308 = BusinessLogBS.initializeBusEvent(tf01.getAaz002(), "AD52");
/* 122 */     } catch (Exception exception) {}
/*     */     
/* 124 */     ad52.setAaz308(aaz308);
/* 125 */     ad52.setAaa121("A20136");
/* 126 */     ad52.setEad050(null);
/* 127 */     ad52.setEad041(tf01.getAae058());
/* 128 */     ad52.setEad014(Long.valueOf(742L));
/* 129 */     ad52.setEad131(DateUtil.stringToDate(DateUtil.dateToNormalString(HBUtil.getSysdate()), "yyyy-MM-dd"));
/* 130 */     ad52.setEad040("108");
/* 131 */     ad52.setAae008(tf01.getAae008());
/* 132 */     ad52.setAae009(tf01.getAae009());
/* 133 */     ad52.setAae010(tf01.getAae010());
/* 134 */     ad52.setEaz052(null);
/* 135 */     ad52.setEad165("0");
/* 136 */     ad52.setAae013("");
/*     */ 
/*     */     
/* 139 */     sess.save(ad52);
/*     */     
/* 141 */     Ad53 ad53 = new Ad53();
/* 142 */     ad53.setEad135(Long.valueOf(HBUtil.getSequence("SQ_EAD135")));
/* 143 */     ad53.setAaz308(aaz308);
/* 144 */     ad53.setEad001(tf01.getEad001());
/* 145 */     sess.save(ad53);
/*     */     
/* 147 */     sess.flush();
/*     */     
/* 149 */     System.out.println(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     CZ614DTO cz614DTO = new CZ614DTO();
/* 157 */     List<Ad11DTO> list2 = new ArrayList<Ad11DTO>();
/*     */     
/* 159 */     Ad11DTO dto2 = new Ad11DTO();
/* 160 */     dto2.setEad001(Long.valueOf(tf01.getEad001().longValue()));
/* 161 */     dto2.setEad031(tf01.getAae058());
/* 162 */     list2.add(dto2);
/*     */ 
/*     */     
/* 165 */     cz614DTO.setList(list2);
/* 166 */     cz614DTO.setMoney(tf01.getAae058());
/*     */     
/* 168 */     cz614DTO.setEae024("0");
/* 169 */     cz614DTO.setEae124(null);
/* 170 */     cz614DTO.setEae125(null);
/*     */ 
/*     */     
/* 173 */     cz614DTO.setRecebanknodename(tf01.getAae008());
/* 174 */     cz614DTO.setReceaccname(tf01.getAae009());
/* 175 */     cz614DTO.setRecebankacc(tf01.getAae010());
/* 176 */     cz614DTO.setResultcode("0");
/* 177 */     cz614DTO.setRecebanknodecode("4");
/*     */     
/* 179 */     StringBuffer remark = new StringBuffer(SysUtil.getCacheCurrentUser().getUser().getUserid());
/*     */     
/* 181 */     remark.append(" 閫€璐?" + tf01.getAae009());
/*     */     
/* 183 */     cz614DTO.setRemark(remark.toString());
/*     */     
/* 185 */     cz614DTO.setBalanceproject("090002##415030101##1");
/*     */     
/* 187 */     cz614DTO.setPaymenttype("0202");
/* 188 */     cz614DTO.setIsend("0");
/* 189 */     FinanceTradeInterface financeTradeInterface = new FinanceTradeInterface();
/* 190 */     Long ezd001 = financeTradeInterface.FinanceCZ614Trade(cz614DTO);
/*     */     
/* 192 */     String sql = "update adf7 set resultcode = '1' where ezd001='" + ezd001 + "'";
/* 193 */     HBUtil.executeUpdate(sql);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 198 */     CallableStatement proc = null;
/*     */     try {
/* 200 */       proc = sess.connection().prepareCall("{ call SBP_FINANCE.p_Financepay(?,?,?,?) }");
/* 201 */       proc.setLong(1, aaz308.longValue());
/* 202 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 203 */       proc.registerOutParameter(3, 4);
/* 204 */       proc.registerOutParameter(4, 12);
/* 205 */       proc.execute();
/* 206 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 207 */       String msg = proc.getString(4);
/* 208 */       if (ret.intValue() == -1) {
/* 209 */         throw new AppException(msg);
/*     */       }
/* 211 */       sess.flush();
/* 212 */     } catch (SQLException e) {
/* 213 */       throw new AppException("璐㈠姟鏀粯寮傚父", e);
/*     */     } finally {
/*     */       try {
/* 216 */         if (proc != null)
/* 217 */           proc.close(); 
/* 218 */       } catch (SQLException ex) {
/* 219 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */     
/* 223 */     Ad11 ad11 = (Ad11)sess.load(Ad11.class, tf01.getEad001());
/* 224 */     ad11.setAae117("9");
/* 225 */     ad11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 226 */     ad11.setAae036(HBUtil.getSysdate());
/* 227 */     sess.update(ad11);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\tfdatainput\TfDataInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
