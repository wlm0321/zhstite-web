/*    */ package WEB.com.insigma.siis.local.module.financemgmt.Institupaymentchx;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf8;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf8Id;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InstituPayMentChxVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void snedfinance(Long aaz107, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 30 */     List<Ad11DTO> list = (new PublicDefrayal()).getFinanceanteDefray(aaz107, aaa121, aae117, begin_date, end_date);
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     for (int i = 0; i < list.size(); i++) {
/*    */       
/* 34 */       Adf7 adf7 = new Adf7();
/* 35 */       adf7.setEzd001(Long.valueOf(HBUtil.getSequence("SQ_EZD001")));
/* 36 */       adf7.setTranscode("CZ614");
/* 37 */       adf7.setTransno("TNO" + DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd") + HBUtil.getSequence("CZ_ID_SEQ"));
/* 38 */       adf7.setTransdate(HBUtil.getSysdate());
/* 39 */       adf7.setProcdate(HBUtil.getSysdate());
/* 40 */       adf7.setReceaccname(((Ad11DTO)list.get(i)).getAae009());
/* 41 */       adf7.setRecebankacc(((Ad11DTO)list.get(i)).getAae010());
/* 42 */       adf7.setRecebanknodename(((Ad11DTO)list.get(i)).getAae008());
/* 43 */       adf7.setRecebanknodecode("4");
/* 44 */       adf7.setMoney(((Ad11DTO)list.get(i)).getEad031());
/* 45 */       adf7.setRemark("8ad2826228c5eae30128c82a0c5a0100 闀挎姢瀹氱偣鏈烘瀯璐圭敤");
/* 46 */       adf7.setBalanceproject("2011-090001-000009-007");
/* 47 */       adf7.setPaymenttype("0201");
/* 48 */       adf7.setIsend("1");
/* 49 */       adf7.setResultcode("0");
/* 50 */       adf7.setEae024("0");
/* 51 */       adf7.setOpseno(Long.valueOf(OpLogManager.getOpseno()));
/* 52 */       sess.save(adf7);
/*    */       
/* 54 */       Adf8 adf8 = new Adf8();
/* 55 */       Adf8Id adf8id = new Adf8Id();
/* 56 */       adf8id.setEzd001(adf7.getEzd001());
/* 57 */       adf8id.setEad001(((Ad11DTO)list.get(i)).getEad001());
/* 58 */       adf8.setId(adf8id);
/* 59 */       adf8.setEad031(adf7.getMoney());
/* 60 */       sess.save(adf8);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\Institupaymentchx\InstituPayMentChxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
