/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.banksuccimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.banksuccimport.BankQueryDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class BankSuccImportBS
/*    */   extends BSSupport {
/*    */   public List<BankQueryDTO> queryPayInfo(Long begin, Long end, String recaccountname, String recaccount) throws AppException {
/* 18 */     List<BankQueryDTO> list = new ArrayList<BankQueryDTO>();
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     StringBuffer sqlbuffer = new StringBuffer();
/* 21 */     sqlbuffer.append(" Select a.* from transfer_details a,ad11 b where a.ead001=b.ead001 and (b.ead028 is null or b.ead028='0') and a.stateofpayment = '0'");
/* 22 */     if (begin != null && !"".equals(begin)) {
/* 23 */       sqlbuffer.append(" and to_char(a.transfertime,'yyyymmdd')>='" + begin + "' ");
/*    */     }
/* 25 */     if (end != null && !"".equals(end)) {
/* 26 */       sqlbuffer.append(" and to_char(a.transfertime,'yyyymmdd')<='" + end + "' ");
/*    */     }
/* 28 */     if (recaccountname != null && !"".equals(recaccountname)) {
/* 29 */       sqlbuffer.append(" and  recaccountname like '%" + recaccountname + "%' ");
/*    */     }
/* 31 */     if (recaccount != null && !"".equals(recaccount)) {
/* 32 */       sqlbuffer.append(" and  recaccount like '%" + recaccount + "%' ");
/*    */     }
/* 34 */     sqlbuffer.append(" order by a.id ");
/*    */     
/* 36 */     CommonQueryBS query = new CommonQueryBS();
/* 37 */     query.setConnection(sess.connection());
/*    */     
/* 39 */     query.setQuerySQL(sqlbuffer.toString());
/* 40 */     Vector<?> vector = query.query();
/* 41 */     Iterator<?> iterator = vector.iterator();
/* 42 */     if (iterator.hasNext()) {
/* 43 */       while (iterator.hasNext()) {
/* 44 */         BankQueryDTO dto = new BankQueryDTO();
/* 45 */         HashMap tmp = (HashMap)iterator.next();
/* 46 */         if (tmp.get("orderno") != null)
/* 47 */           dto.setOrderNo(tmp.get("orderno").toString()); 
/* 48 */         if (tmp.get("payaccount") != null)
/* 49 */           dto.setPayAccount(tmp.get("payaccount").toString()); 
/* 50 */         if (tmp.get("payaccountname") != null)
/* 51 */           dto.setPayAccountName(tmp.get("payaccountname").toString()); 
/* 52 */         if (tmp.get("recaccount") != null)
/* 53 */           dto.setRecAccount(tmp.get("recaccount").toString()); 
/* 54 */         if (tmp.get("recaccountname") != null)
/* 55 */           dto.setRecAccountName(tmp.get("recaccountname").toString()); 
/* 56 */         if (tmp.get("recaccountopenbank") != null)
/* 57 */           dto.setRecAccountOpenBank(tmp.get("recaccountopenbank").toString()); 
/* 58 */         if (tmp.get("recbanktype") != null)
/* 59 */           dto.setRecBankType(tmp.get("recbanktype").toString()); 
/* 60 */         if (tmp.get("payamount") != null)
/* 61 */           dto.setPayAmount(Double.valueOf(tmp.get("payamount").toString())); 
/* 62 */         if (tmp.get("payuse") != null)
/* 63 */           dto.setPayUse(tmp.get("payuse").toString()); 
/* 64 */         if (tmp.get("payrem") != null)
/* 65 */           dto.setPayRem(tmp.get("payrem").toString()); 
/* 66 */         if (tmp.get("unionbankno") != null)
/* 67 */           dto.setUnionBankNo(tmp.get("unionbankno").toString()); 
/* 68 */         if (tmp.get("tranmate") != null)
/* 69 */           dto.setTranMate(tmp.get("tranmate").toString()); 
/* 70 */         if (tmp.get("stateofpayment") != null)
/* 71 */           dto.setStateOfPayment(tmp.get("stateofpayment").toString()); 
/* 72 */         if (tmp.get("batchno") != null)
/* 73 */           dto.setBatchNo(tmp.get("batchno").toString()); 
/* 74 */         if (tmp.get("ead001") != null)
/* 75 */           dto.setEad001(Long.valueOf(tmp.get("ead001").toString())); 
/* 76 */         if (tmp.get("id") != null)
/* 77 */           dto.setId(Long.valueOf(tmp.get("id").toString())); 
/* 78 */         if (tmp.get("transfertime") != null)
/* 79 */           dto.setTransferTime(tmp.get("transfertime").toString()); 
/* 80 */         list.add(dto);
/*    */       } 
/*    */     }
/* 83 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\banksuccimport\BankSuccImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
