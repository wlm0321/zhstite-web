/*     */ package WEB.com.insigma.siis.local.business.suburbiamgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.zerobalance.RequestMessage;
/*     */ import com.insigma.siis.local.business.zerobalance.ResponseMessage;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurBS;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinanceBatchCancelBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PageQueryData querySendInfo(Long aaz001, Long begin, Long end, int start, int limit) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     String sql = 
/*  33 */       "select a.* from Adf2 a  where a.ezd404 like 'TNO%' and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/*  34 */       begin + "' and '" + end + "' and a.ezd006='0'  and a.ezd007='0'" + 
/*  35 */       " and  a.aaz001='" + aaz001 + "' ";
/*  36 */     SearchDTO searchDTO = new SearchDTO();
/*  37 */     searchDTO.setSearchText(sql);
/*  38 */     searchDTO.setStart(start);
/*  39 */     searchDTO.setLimit(limit);
/*  40 */     PageQueryData data = (new FinanceSendForResidentInsurBS()).searchPersonInfo(searchDTO);
/*  41 */     return data;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(Long aaz001, Long begin, Long end) throws AppException {
/*  46 */     String sql = 
/*  47 */       "select a.* from Adf2 a  where a.ezd404 like 'TNO%' and a.ezd003>0           and to_char(a.aae036,'yyyymmdd') between '" + 
/*  48 */       begin + "' and '" + end + "' and a.ezd006='0'  and a.ezd007='0'" + 
/*  49 */       " and  a.aaz001='" + aaz001 + "' ";
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     CommonQueryBS query = new CommonQueryBS();
/*  52 */     query.setConnection(sess.connection());
/*  53 */     query.setQuerySQL(sql.toString());
/*     */     
/*  55 */     Vector<?> vector = query.query();
/*     */ 
/*     */     
/*  58 */     String CZ615CTRL = HBUtil.getValueFromTab("aaa005", "aa01", "aaa001='CZ615CTRL'");
/*     */     
/*  60 */     for (int i = 0; vector.size() > i; i++) {
/*     */       
/*  62 */       HashMap<Object, Object> hashTemp = new HashMap<Object, Object>();
/*  63 */       hashTemp = (HashMap<Object, Object>)vector.get(i);
/*  64 */       Long ezd001 = Long.valueOf(Long.parseLong(hashTemp.get("ezd001").toString()));
/*     */       
/*  66 */       if (CZ615CTRL.equals("1")) {
/*  67 */         String xml = (new RequestMessage()).BackCZ615(ezd001);
/*  68 */         ResponseMessage rms = new ResponseMessage();
/*  69 */         rms.setXml(xml);
/*  70 */         String ezd404 = rms.fromXmlByPayr();
/*     */         
/*  72 */         if (ezd404 == null || ezd404 == "") {
/*  73 */           throw new AppException("鏁版嵁浼犺緭閿欒");
/*     */         }
/*  75 */         Adf2 adf2_update = (Adf2)sess.load(Adf2.class, ezd001);
/*  76 */         adf2_update.setEzd404(ezd404);
/*  77 */         adf2_update.setOpseno(new Long(OpLogManager.getOpseno()));
/*  78 */         adf2_update.setEae024("1");
/*  79 */         adf2_update.setEae124(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  80 */         adf2_update.setEae125(HBUtil.getSysdate());
/*  81 */         sess.update(adf2_update);
/*  82 */         CallableStatement proc = null;
/*     */         try {
/*  84 */           proc = sess
/*  85 */             .connection()
/*  86 */             .prepareCall(
/*  87 */               "{ call Sbp_Denizenoldmgmt.p_Jubaofundcollectcancle(?,?,?) }");
/*     */           
/*  89 */           proc.setLong(1, ezd001.longValue());
/*  90 */           proc.registerOutParameter(2, 4);
/*  91 */           proc.registerOutParameter(3, 12);
/*  92 */           proc.execute();
/*  93 */           Integer ret = Integer.valueOf(proc.getInt(2));
/*  94 */           String msg = proc.getString(3);
/*  95 */           if (ret.intValue() == -1) {
/*  96 */             throw new AppException(msg);
/*     */           }
/*  98 */           sess.flush();
/*  99 */         } catch (SQLException e) {
/* 100 */           throw new AppException("缂磋垂鏍搁攢澶辫触", e);
/*     */         } finally {
/*     */           try {
/* 103 */             if (proc != null)
/* 104 */               proc.close(); 
/* 105 */           } catch (SQLException ex) {
/* 106 */             throw new AppException("", ex);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\suburbiamgmt\bs\FinanceBatchCancelBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
