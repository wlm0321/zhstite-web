/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceSendDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class FinanceSendForResidentInsurBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PageQueryData querySendResideInfo(Long begin, Long end, String selectValue, int flag, int start, int limit) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     String sql = null;
/*  42 */     if (flag == 1) {
/*  43 */       sql = "select a.* from Adf2 a    where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/*  44 */         begin + "' and '" + end + "'   " + 
/*  45 */         " and a.EZD005 ='" + selectValue + "' ";
/*  46 */     } else if (flag == 2) {
/*  47 */       sql = "select a.* from Adf2 a  where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/*  48 */         begin + "' and '" + end + "'   " + 
/*  49 */         " and  a.AAZ001='" + selectValue + "' ";
/*  50 */     } else if (flag == 3) {
/*  51 */       sql = "select a.* from Adf2 a   where a.ezd404 is  null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/*  52 */         begin + "' and '" + end + "'  " + 
/*  53 */         " and  a.aac001='" + selectValue + "'  ";
/*     */     } 
/*     */ 
/*     */     
/*  57 */     SearchDTO searchDTO = new SearchDTO();
/*  58 */     searchDTO.setSearchText(sql);
/*  59 */     searchDTO.setStart(start);
/*  60 */     searchDTO.setLimit(limit);
/*  61 */     PageQueryData data = (new com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurBS()).searchPersonInfo(searchDTO);
/*  62 */     return data;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteSendData(long ezd001) throws AppException {
/*  69 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/*     */     
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     Adf2 adf2 = (Adf2)sess.load(Adf2.class, Long.valueOf(ezd001));
/*  73 */     if (CZ615CTRL.equals("1")) {
/*     */       
/*  75 */       ResponseMessage rms = new ResponseMessage();
/*     */       
/*  77 */       String ezd404 = "1";
/*     */       
/*  79 */       if (ezd404 == null || ezd404 == "") {
/*  80 */         throw new AppException("鏁版嵁浼犺緭閿欒");
/*     */       }
/*  82 */       Adf2 adf2_update = (Adf2)sess.load(Adf2.class, Long.valueOf(ezd001));
/*     */       
/*  84 */       adf2_update.setOpseno(new Long(OpLogManager.getOpseno()));
/*  85 */       adf2_update.setEae024("1");
/*  86 */       adf2_update.setEae124(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  87 */       adf2_update.setEae125(HBUtil.getSysdate());
/*  88 */       sess.update(adf2_update);
/*  89 */       CallableStatement proc = null;
/*     */       try {
/*  91 */         proc = sess
/*  92 */           .connection()
/*  93 */           .prepareCall(
/*  94 */             "{ call Sbp_Denizenoldmgmt.p_Jubaofundcollectcancle(?,?,?) }");
/*     */         
/*  96 */         proc.setLong(1, ezd001);
/*  97 */         proc.registerOutParameter(2, 4);
/*  98 */         proc.registerOutParameter(3, 12);
/*  99 */         proc.execute();
/* 100 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 101 */         String msg = proc.getString(3);
/* 102 */         if (ret.intValue() == -1) {
/* 103 */           throw new AppException(msg);
/*     */         }
/* 105 */         sess.flush();
/* 106 */       } catch (SQLException e) {
/* 107 */         throw new AppException("缂磋垂鏍搁攢澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 110 */           if (proc != null)
/* 111 */             proc.close(); 
/* 112 */         } catch (SQLException ex) {
/* 113 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List getSendResideInfo(Long begin, Long end, String selectValue, int flag) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     String sql = null;
/* 125 */     if (flag == 1) {
/* 126 */       sql = "select a.* from Adf2 a    where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 127 */         begin + "' and '" + end + "'  and ezd007='0' and nvl(a.eae024,'0')='0' " + 
/* 128 */         " and a.EZD005 ='" + selectValue + "' ";
/* 129 */     } else if (flag == 2) {
/* 130 */       sql = "select a.* from Adf2 a  where a.ezd404 is null and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 131 */         begin + "' and '" + end + "'    and ezd007='0' and nvl(a.eae024,'0')='0' " + 
/* 132 */         " and  a.AAZ001='" + selectValue + "' ";
/* 133 */     } else if (flag == 3) {
/* 134 */       sql = "select a.* from Adf2 a   where /*a.ezd404 is not null and*/ a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/* 135 */         begin + "' and '" + end + "'  and ezd007='0' and nvl(a.eae024,'0')='0' " + 
/* 136 */         " and  a.aac001='" + selectValue + "'  ";
/*     */     } 
/*     */ 
/*     */     
/* 140 */     List<FinanceSendDTO> list = null;
/*     */     try {
/* 142 */       CommonQueryBS query = new CommonQueryBS();
/* 143 */       query.setConnection(sess.connection());
/* 144 */       query.setQuerySQL(sql.toString());
/*     */       
/* 146 */       Vector<?> vector = query.query();
/*     */ 
/*     */       
/* 149 */       list = new ArrayList<FinanceSendDTO>();
/*     */       
/* 151 */       Iterator<?> iterator = vector.iterator();
/* 152 */       if (iterator.hasNext()) {
/* 153 */         while (iterator.hasNext()) {
/* 154 */           HashMap<?, ?> tmp = (HashMap<?, ?>)iterator.next();
/* 155 */           FinanceSendDTO dto = new FinanceSendDTO();
/* 156 */           CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 157 */           list.add(dto);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */     }
/* 164 */     catch (Exception ex) {
/* 165 */       System.out.println(ex.getCause());
/* 166 */       System.out.println(ex.getMessage());
/*     */     } 
/* 168 */     return list;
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
/*     */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/* 180 */     String sql = searchDTO.getSearchText();
/*     */     
/* 182 */     CommQueryBS bs = new CommQueryBS();
/* 183 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\financesendforresidentinsur\FinanceSendForResidentInsurBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
