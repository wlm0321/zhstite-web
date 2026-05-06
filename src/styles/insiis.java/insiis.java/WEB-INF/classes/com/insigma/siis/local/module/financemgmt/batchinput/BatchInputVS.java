/*    */ package WEB.com.insigma.siis.local.module.financemgmt.batchinput;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*    */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*    */ import com.insigma.siis.local.module.financemgmt.batchinput.BatchInputDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BatchInputVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(BatchInputDTO dto) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     JSONArray adf7List = JSONArray.fromObject(dto.getAdf7Data());
/* 25 */     for (int i = 0; i < adf7List.size(); i++) {
/* 26 */       JSONObject jObj = adf7List.getJSONObject(i);
/* 27 */       boolean checked = jObj.getBoolean("check");
/* 28 */       if (checked) {
/* 29 */         Adf7 adf7 = new Adf7();
/* 30 */         adf7.setEzd001(Long.valueOf(HBUtil.getSequence("SQ_EZD001")));
/* 31 */         adf7.setTranscode("CZ614");
/* 32 */         Date transdate = HBUtil.getSysdate();
/* 33 */         String transno = "TNO" + DateUtil.dateToCompactString(transdate) + Long.parseLong(HBUtil.getSequence("CZ_ID_SEQ"));
/* 34 */         adf7.setTransno(transno);
/* 35 */         adf7.setTransdate(transdate);
/* 36 */         adf7.setProcdate(transdate);
/* 37 */         adf7.setRecebanknodename(jObj.getString("aae008"));
/* 38 */         adf7.setRecebankacc(jObj.getString("aae010"));
/* 39 */         adf7.setReceaccname(jObj.getString("aae009"));
/* 40 */         adf7.setRecebanknodecode("4");
/* 41 */         adf7.setMoney(Double.valueOf(jObj.getDouble("money")));
/* 42 */         adf7.setRemark("ff808081697b774901698fe5ec0104d6 " + jObj.getString("remark"));
/* 43 */         adf7.setBalanceproject(dto.getBalanceproject());
/* 44 */         adf7.setPaymenttype(dto.getPaymenttype());
/* 45 */         adf7.setIsend("0");
/* 46 */         adf7.setResultcode("0");
/* 47 */         adf7.setEae024("0");
/* 48 */         adf7.setOpseno(Long.valueOf(0L));
/* 49 */         sess.save(adf7);
/*    */         
/* 51 */         Ad11 ad11 = new Ad11();
/* 52 */         ad11.setEad001(Long.valueOf(HBUtil.getSequence("SQ_EAD001")));
/* 53 */         ad11.setAaa121(dto.getAaa121());
/* 54 */         ad11.setAae002((new SysCal()).getOpym());
/* 55 */         ad11.setAaz001(Long.valueOf(0L));
/* 56 */         ad11.setAac001(Long.valueOf(0L));
/* 57 */         ad11.setAae145("11");
/* 58 */         ad11.setEad031(adf7.getMoney());
/* 59 */         ad11.setAae008(adf7.getRecebanknodename());
/* 60 */         ad11.setAae009(adf7.getReceaccname());
/* 61 */         ad11.setAae010(adf7.getRecebankacc());
/* 62 */         ad11.setAae117("0");
/* 63 */         ad11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 64 */         ad11.setAae036(HBUtil.getSysdate());
/* 65 */         sess.save(ad11);
/*    */         
/* 67 */         String sql = "insert into adf8(ead001,ezd001,ead031) values(" + ad11.getEad001().toString() + "," + adf7.getEzd001().toString() + "," + ad11.getEad031().toString() + ")";
/* 68 */         System.out.println(sql);
/* 69 */         HBUtil.executeUpdate(sql);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\batchinput\BatchInputVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
