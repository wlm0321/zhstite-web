/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*    */ import com.insigma.siis.local.module.medicalmgmt.outexamgene.OutExamGeneDTO;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OutExamGeneBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(OutExamGeneDTO dto) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 24 */     for (int i = 0; i < jList.size(); i++) {
/* 25 */       JSONObject jObj = jList.getJSONObject(i);
/*    */       
/* 27 */       Kcid kcid = new Kcid();
/*    */       
/* 29 */       kcid.setAaz002(Long.valueOf(dto.getAaz002()));
/* 30 */       kcid.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 31 */       kcid.setEkz031(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ031"))));
/*    */       
/* 33 */       Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 34 */       String aae140 = jObj.getString("aae140");
/* 35 */       String akc021 = aae140.equals("20") ? "20" : "99";
/*    */       
/* 37 */       String sql = new String();
/* 38 */       sql = "select aaz001,aaz159 from ac20 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/* 39 */       List<?> aaz001List = sess.createSQLQuery(sql).list();
/* 40 */       if (aaz001List.isEmpty()) {
/* 41 */         sql = "select aaz001,aaz159 from ac25 where aac001=" + aac001 + " and aae140='" + aae140 + "'";
/* 42 */         aaz001List = sess.createSQLQuery(sql).list();
/*    */       } 
/* 44 */       Long aaz001 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[0].toString()));
/* 45 */       Long aaz159 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[1].toString()));
/*    */       
/* 47 */       kcid.setAaz159(aaz159);
/* 48 */       kcid.setAaa027("0");
/* 49 */       kcid.setEke054(Long.valueOf(jObj.getLong("aae001")));
/* 50 */       kcid.setAaz001(aaz001);
/* 51 */       kcid.setAac001(aac001);
/* 52 */       kcid.setAkc021(akc021);
/* 53 */       kcid.setEke083(Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("130", Long.valueOf(Long.parseLong(DateUtil.sysDateToNum().toString().substring(0, 6))))));
/* 54 */       kcid.setEke084("1");
/* 55 */       kcid.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 56 */       kcid.setAae036(HBUtil.getSysdate());
/* 57 */       kcid.setEaz002("1");
/* 58 */       kcid.setEaz003(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 59 */       kcid.setEaz004(HBUtil.getSysdate());
/* 60 */       kcid.setAae016("0");
/* 61 */       sess.save(kcid);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\OutExamGeneBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
