/*    */ package WEB.com.insigma.siis.local.business.common.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*    */ import com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecal.BloodFeeReleasecalDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BloodFeeReleasecalBS
/*    */   extends BSSupport
/*    */ {
/*    */   public BloodFeeReleasecalDTO getCardInfo(Long aac001) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     BloodFeeReleasecalDTO dto = null;
/* 22 */     if (aac001 != null && !"".equals(aac001)) {
/* 23 */       String sql = "from Kc54 where aae100='1' and aac001= " + aac001 + 
/* 24 */         " order by eaz050 asc,eke100 desc";
/* 25 */       List<?> kc54 = sess.createQuery(sql).list();
/* 26 */       dto = new BloodFeeReleasecalDTO();
/* 27 */       dto.setKc54(kc54);
/*    */     } 
/* 29 */     return dto;
/*    */   }
/*    */   
/*    */   public void save(BloodFeeReleasecalDTO bfrDTO) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     Long aac001 = bfrDTO.getAac001();
/* 35 */     long eke054 = bfrDTO.getEke054().longValue();
/* 36 */     Double eke083 = bfrDTO.getEke083();
/* 37 */     String sql = new String();
/* 38 */     sql = "select min(aae140) aae140,akc021 from kc51 where aac001=" + 
/* 39 */       aac001 + " and aae030 <= " + eke054 + "0401 and (aae031 >= " + 
/* 40 */       eke054 + "0401 or aae031 is null) group by akc021";
/* 41 */     List<?> queryList = sess.createSQLQuery(sql).list();
/* 42 */     if (queryList.isEmpty()) {
/* 43 */       throw new AppException("璇ュ勾搴?鏈堟湭浜彈鍖荤枟寰呴亣!");
/*    */     }
/*    */     
/* 46 */     Kcic kcic = new Kcic();
/* 47 */     String sql1 = new String();
/* 48 */     sql1 = "select aaz001,aaz159 from ac20 where aac001=" + aac001 + 
/* 49 */       " and aae140='" + ((Object[])queryList.get(0))[0].toString() + 
/* 50 */       "'";
/* 51 */     List<?> aaz001List = sess.createSQLQuery(sql1).list();
/* 52 */     if (aaz001List.isEmpty()) {
/* 53 */       sql1 = "select aaz001,aaz159 from ac25 where aac001=" + aac001 + 
/* 54 */         " and aae140='" + (
/* 55 */         (Object[])queryList.get(0))[0].toString() + "'";
/* 56 */       aaz001List = sess.createSQLQuery(sql1).list();
/*    */     } 
/* 58 */     Long aaz001 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[0]
/* 59 */           .toString()));
/* 60 */     Long aaz159 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[1]
/* 61 */           .toString()));
/* 62 */     Long aaz002 = null;
/* 63 */     if (((Object[])queryList.get(0))[0].toString().equals("20")) {
/* 64 */       aaz002 = BusinessLogBS.initializeBusLog("K10016", "2");
/*    */     } else {
/* 66 */       aaz002 = BusinessLogBS.initializeBusLog("K10017", "2");
/*    */     } 
/* 68 */     kcic.setAaz002(aaz002);
/* 69 */     kcic.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/* 70 */     kcic.setEkz031(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ031"))));
/* 71 */     kcic.setAaz159(aaz159);
/* 72 */     kcic.setAaa027("0");
/* 73 */     kcic.setEke054(Long.valueOf(eke054));
/* 74 */     kcic.setAaz001(aaz001);
/* 75 */     kcic.setAac001(aac001);
/* 76 */     kcic.setAkc021(((Object[])queryList.get(0))[1].toString());
/* 77 */     kcic.setEke083(eke083);
/* 78 */     kcic.setEke084("1");
/* 79 */     kcic.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 80 */     kcic.setAae036(HBUtil.getSysdate());
/* 81 */     kcic.setEaz002("1");
/* 82 */     kcic.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 83 */     kcic.setEaz004(HBUtil.getSysdate());
/* 84 */     kcic.setAae016("0");
/* 85 */     kcic.setAae013(bfrDTO.getAae013());
/* 86 */     sess.save(kcic);
/* 87 */     sess.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\BloodFeeReleasecalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
